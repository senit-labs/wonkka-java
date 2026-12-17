package app.wonkka;

/** A webhook that does not come from Wonkka, was altered on the way, or is too old. */
public class WebhookVerificationException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  public WebhookVerificationException(String message) {
    super(message);
  }
}
