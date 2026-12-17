package app.wonkka;

import java.util.List;

/** A request the API refused. Branch on {@link #code()}, never on the message. */
public class WonkkaException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  /** One field of the request the API did not accept. */
  public record Issue(String path, String message) {}

  private final String code;
  private final int status;
  private final String requestId;
  private final transient List<Issue> issues;

  public WonkkaException(
      String code, String message, int status, String requestId, List<Issue> issues) {
    super(message);
    this.code = code;
    this.status = status;
    this.requestId = requestId;
    this.issues = issues == null ? List.of() : List.copyOf(issues);
  }

  /** The stable name of what went wrong: {@code "order.cannot_move"}. */
  public String code() {
    return code;
  }

  /** The HTTP status of the answer. */
  public int status() {
    return status;
  }

  /** What to quote when asking Wonkka about this request; null when the answer had none. */
  public String requestId() {
    return requestId;
  }

  /** The fields that were refused; empty unless the request itself was invalid. */
  public List<Issue> issues() {
    return issues == null ? List.of() : issues;
  }
}
