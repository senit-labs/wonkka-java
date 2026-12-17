package app.wonkka;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/** The check of a webhook's signature (Standard Webhooks). */
public final class Webhooks {
  /** How far from now a webhook's timestamp may be before it is refused. */
  public static final Duration DEFAULT_TOLERANCE = Duration.ofSeconds(300);

  private static final String SECRET_PREFIX = "whsec_";

  private Webhooks() {}

  /**
   * The event of a webhook, once its signature is checked.
   *
   * @param body the raw request body, before any parsing
   * @param headers the request's headers; their names are matched in any case
   * @param secret the endpoint's signing secret ({@code whsec_...})
   * @throws WebhookVerificationException when the request does not come from Wonkka, was
   *     altered, or is older than five minutes
   */
  public static Event verify(String body, Map<String, String> headers, String secret) {
    return verify(body, headers, secret, DEFAULT_TOLERANCE);
  }

  /** As {@link #verify(String, Map, String)}, with another tolerance for the timestamp. */
  public static Event verify(
      String body, Map<String, String> headers, String secret, Duration tolerance) {
    Map<String, String> found = new HashMap<>();
    for (Map.Entry<String, String> header : headers.entrySet()) {
      if (header.getKey() != null) {
        found.put(header.getKey().toLowerCase(Locale.ROOT), header.getValue());
      }
    }
    String id = found.get("webhook-id");
    String timestamp = found.get("webhook-timestamp");
    String signatures = found.get("webhook-signature");
    if (isBlank(id) || isBlank(timestamp) || isBlank(signatures)) {
      throw new WebhookVerificationException("The webhook is missing its signature headers.");
    }
    long sentAt;
    try {
      sentAt = Long.parseLong(timestamp.trim());
    } catch (NumberFormatException invalid) {
      throw new WebhookVerificationException("The webhook is too old.");
    }
    long now = System.currentTimeMillis() / 1000;
    if (Math.abs(now - sentAt) > tolerance.getSeconds()) {
      throw new WebhookVerificationException("The webhook is too old.");
    }
    byte[] expected = sign(secret, id + "." + timestamp + "." + body);
    for (String signature : signatures.split(" ")) {
      int comma = signature.indexOf(',');
      if (comma < 0 || !signature.substring(0, comma).equals("v1")) {
        continue;
      }
      byte[] sent;
      try {
        sent = Base64.getDecoder().decode(signature.substring(comma + 1));
      } catch (IllegalArgumentException invalid) {
        continue;
      }
      // Constant time: how long the comparison takes says nothing about the signature.
      if (MessageDigest.isEqual(sent, expected)) {
        return Transport.GSON.fromJson(body, Event.class);
      }
    }
    throw new WebhookVerificationException("The webhook signature does not match.");
  }

  private static byte[] sign(String secret, String content) {
    if (secret == null) {
      throw new WebhookVerificationException("The webhook secret is missing.");
    }
    String encoded =
        secret.startsWith(SECRET_PREFIX) ? secret.substring(SECRET_PREFIX.length()) : secret;
    byte[] key;
    try {
      key = Base64.getDecoder().decode(encoded);
    } catch (IllegalArgumentException invalid) {
      throw new WebhookVerificationException("The webhook secret is not valid.");
    }
    // An empty key would accept a signature anyone can compute.
    if (key.length == 0) {
      throw new WebhookVerificationException("The webhook secret is empty.");
    }
    try {
      Mac mac = Mac.getInstance("HmacSHA256");
      mac.init(new SecretKeySpec(key, "HmacSHA256"));
      return mac.doFinal(content.getBytes(StandardCharsets.UTF_8));
    } catch (GeneralSecurityException impossible) {
      // Every JDK ships HmacSHA256.
      throw new WebhookVerificationException("The webhook secret is not valid.");
    }
  }

  private static boolean isBlank(String value) {
    return value == null || value.isBlank();
  }
}
