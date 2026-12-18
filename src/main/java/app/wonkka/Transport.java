package app.wonkka;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.StringJoiner;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;

/**
 * What the generated client ({@link Wonkka}) is built on: one request, sent again when it failed
 * on the way, with the API's errors as an exception; and the walk over every page of a list.
 */
final class Transport {
  /** The SDK's version, equal to the one in {@code pom.xml}. */
  static final String VERSION = "1.2.1";

  /** The statuses that say "send it again": nothing was wrong with the request. */
  private static final Set<Integer> RETRYABLE = Set.of(408, 429, 500, 502, 503, 504);

  /** The longest the client waits because the API asked it to, in seconds. */
  private static final double LONGEST_WAIT = 60;

  /**
   * Leaves out what is null, so a field that was never set is not sent at all. A field the API
   * requires and that may be null is marked with {@link KeepNull}.
   */
  static final Gson GSON = new Gson();

  /** The hosts http is allowed towards: the machine itself. */
  private static final Set<String> LOCAL_HOSTS =
      Set.of("localhost", "127.0.0.1", "[::1]", "host.docker.internal");

  /** Writes a field's null as {@code null}, where {@link #GSON} alone would drop the field. */
  static final class KeepNull implements TypeAdapterFactory {
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
      TypeAdapter<T> delegate = gson.getAdapter(type);
      return new TypeAdapter<T>() {
        @Override
        public void write(JsonWriter out, T value) throws IOException {
          if (value != null) {
            delegate.write(out, value);
            return;
          }
          boolean before = out.getSerializeNulls();
          out.setSerializeNulls(true);
          out.nullValue();
          out.setSerializeNulls(before);
        }

        @Override
        public T read(JsonReader in) throws IOException {
          return delegate.read(in);
        }
      };
    }
  }

  /** For a body written by hand as a JSON tree, where a null is meant. */
  private static final Gson GSON_WITH_NULLS = new GsonBuilder().serializeNulls().create();

  private final String apiKey;
  private final String baseUrl;
  private final Duration timeout;
  private final int maxRetries;
  private final HttpClient http;

  Transport(String apiKey, String baseUrl, Duration timeout, int maxRetries) {
    if (apiKey == null || apiKey.isEmpty()) {
      throw new IllegalArgumentException("The API key is missing.");
    }
    if (baseUrl == null || timeout == null) {
      throw new IllegalArgumentException("The base URL and the timeout cannot be null.");
    }
    if (timeout.isZero() || timeout.isNegative()) {
      throw new IllegalArgumentException("The timeout must be positive.");
    }
    if (maxRetries < 0) {
      throw new IllegalArgumentException("The number of retries cannot be negative.");
    }
    URI address;
    try {
      address = URI.create(baseUrl);
    } catch (IllegalArgumentException invalid) {
      throw new IllegalArgumentException("The base URL is not a URL.");
    }
    String host = address.getHost() == null ? "" : address.getHost().toLowerCase(Locale.ROOT);
    boolean local = "http".equalsIgnoreCase(address.getScheme()) && LOCAL_HOSTS.contains(host);
    // Anything else would carry the key in the clear.
    if (!"https".equalsIgnoreCase(address.getScheme()) && !local) {
      throw new IllegalArgumentException(
          "The base URL must use https (http is only for a local address).");
    }
    this.apiKey = apiKey;
    this.baseUrl = baseUrl.replaceAll("/+$", "");
    this.timeout = timeout;
    this.maxRetries = maxRetries;
    this.http = HttpClient.newBuilder().connectTimeout(timeout).build();
  }

  /**
   * @param query null values are left out
   * @param body a generated type, or a {@link JsonElement} whose nulls are kept; null for none
   * @param answer the type the answer is read as
   * @throws WonkkaException when the API refused the request
   * @throws WonkkaConnectionException when the request never got an answer
   */
  <T> T request(
      String method, String path, Map<String, ?> query, Object body, Class<T> answer) {
    StringJoiner sent = new StringJoiner("&");
    if (query != null) {
      for (Map.Entry<String, ?> entry : query.entrySet()) {
        if (entry.getValue() != null) {
          // A Boolean prints as the API reads it: true or false.
          sent.add(encode(entry.getKey()) + "=" + encode(String.valueOf(entry.getValue())));
        }
      }
    }
    String url = baseUrl + path + (sent.length() > 0 ? "?" + sent : "");
    HttpRequest.Builder request =
        HttpRequest.newBuilder(URI.create(url))
            .timeout(timeout)
            .header("Authorization", "Bearer " + apiKey)
            .header("User-Agent", "wonkka-java/" + VERSION);
    // One key for every attempt of this call: a write that was applied but whose answer was
    // lost is answered again, never applied twice.
    if (!method.equalsIgnoreCase("GET")) {
      request.header("Idempotency-Key", UUID.randomUUID().toString());
    }
    if (body == null) {
      request.method(method, HttpRequest.BodyPublishers.noBody());
    } else {
      String json =
          body instanceof JsonElement ? GSON_WITH_NULLS.toJson(body) : GSON.toJson(body);
      request
          .header("Content-Type", "application/json")
          .method(method, HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8));
    }
    HttpRequest built = request.build();
    for (int attempt = 0; ; attempt++) {
      HttpResponse<String> response;
      try {
        response = http.send(built, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
      } catch (IOException failed) {
        if (attempt < maxRetries) {
          sleep(waitBefore(attempt + 1, null));
          continue;
        }
        throw new WonkkaConnectionException("The request to Wonkka got no answer.", failed);
      } catch (InterruptedException interrupted) {
        Thread.currentThread().interrupt();
        throw new WonkkaConnectionException("The request to Wonkka was interrupted.", interrupted);
      }
      String text = response.body() == null ? "" : response.body();
      int status = response.statusCode();
      if (status >= 200 && status < 300) {
        return text.isEmpty() ? null : GSON.fromJson(text, answer);
      }
      WonkkaException refused =
          refusal(status, text, response.headers().firstValue("x-request-id").orElse(null));
      boolean again =
          RETRYABLE.contains(status) || refused.code().equals("idempotency.in_progress");
      if (!again || attempt >= maxRetries) {
        throw refused;
      }
      sleep(waitBefore(attempt + 1, response.headers().firstValue("retry-after").orElse(null)));
    }
  }

  /** Seconds before retry number {@code attempt}: what the API asked, or a growing wait. */
  private static double waitBefore(int attempt, String retryAfter) {
    if (retryAfter != null) {
      try {
        double asked = Double.parseDouble(retryAfter.trim());
        if (Double.isFinite(asked) && asked >= 0) {
          return Math.min(asked, LONGEST_WAIT);
        }
      } catch (NumberFormatException notSeconds) {
        // Anything but a number of seconds falls back to the growing wait.
      }
    }
    double ceiling = Math.min(0.5 * Math.pow(2, attempt - 1), 8);
    return ceiling * ThreadLocalRandom.current().nextDouble(0.5, 1);
  }

  private static void sleep(double seconds) {
    try {
      Thread.sleep(Math.round(seconds * 1000));
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new WonkkaConnectionException("The request to Wonkka was interrupted.", interrupted);
    }
  }

  /** The API's error; an answer that is not its JSON (a proxy's page) is a server error. */
  private static WonkkaException refusal(int status, String text, String requestIdHeader) {
    JsonObject answer = new JsonObject();
    try {
      JsonElement parsed = JsonParser.parseString(text);
      if (parsed.isJsonObject()) {
        answer = parsed.getAsJsonObject();
      }
    } catch (JsonParseException notJson) {
      // Kept empty: the defaults below describe it.
    }
    String code = string(answer.get("code"));
    String message = string(answer.get("message"));
    String requestId = string(answer.get("request_id"));
    List<WonkkaException.Issue> issues = new ArrayList<>();
    if (answer.get("issues") instanceof JsonArray listed) {
      for (JsonElement issue : listed) {
        if (issue.isJsonObject()) {
          JsonObject fields = issue.getAsJsonObject();
          issues.add(
              new WonkkaException.Issue(
                  string(fields.get("path")), string(fields.get("message"))));
        }
      }
    }
    return new WonkkaException(
        code == null ? "server.error" : code,
        message == null ? "The request failed with status " + status + "." : message,
        status,
        requestId == null || requestId.isEmpty() ? requestIdHeader : requestId,
        issues);
  }

  private static String string(JsonElement value) {
    return value != null && value.isJsonPrimitive() ? value.getAsString() : null;
  }

  /** A value as one segment of a path or one side of a query pair. */
  static String encode(String value) {
    // The form encoding writes a space as "+", which a path reads as a plus.
    return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
  }

  /**
   * An id as one segment of a path. {@code .} and {@code ..} are refused: a URL reads them as
   * "this folder" and "the one above", however they are encoded, so the request would reach
   * another endpoint.
   */
  static String pathId(String id) {
    if (id.equals(".") || id.equals("..")) {
      throw new IllegalArgumentException("\"" + id + "\" is not an id.");
    }
    return encode(id);
  }

  static <P extends CursorParams<P>, T> Iterable<T> paginate(
      Function<? super P, ? extends Page<T>> list, P params) {
    // Read once, so walking the result a second time starts from the same page.
    String first = params.cursor();
    return () ->
        new Iterator<T>() {
          private String cursor = first;
          private Iterator<T> items = Collections.emptyIterator();
          private boolean last = false;

          @Override
          public boolean hasNext() {
            while (!items.hasNext()) {
              if (last) {
                return false;
              }
              Page<T> page = list.apply(params.cursor(cursor));
              List<T> data = page.data() == null ? List.of() : page.data();
              items = data.iterator();
              cursor = page.nextCursor();
              // The events feed keeps its cursor on an empty page: nothing is left.
              last = cursor == null || cursor.isEmpty() || data.isEmpty();
            }
            return true;
          }

          @Override
          public T next() {
            if (!hasNext()) {
              throw new NoSuchElementException();
            }
            return items.next();
          }
        };
  }
}
