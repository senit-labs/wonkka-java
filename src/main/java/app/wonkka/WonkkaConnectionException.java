package app.wonkka;

/**
 * The request never got an answer: the network failed, or it took longer than the timeout. It is
 * thrown once the retries ran out; {@link #getCause()} is the last failure.
 */
public class WonkkaConnectionException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  public WonkkaConnectionException(String message, Throwable cause) {
    super(message, cause);
  }
}
