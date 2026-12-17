// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param text What to tell the customer, as plain text.
 */
public record MessageSend(
    @SerializedName("text") String text) {
  /** A {@code MessageSend} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String text;

    private Builder() {}

    /** What to tell the customer, as plain text. */
    public Builder text(String text) {
      this.text = text;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MessageSend build() {
      return new MessageSend(
          Objects.requireNonNull(text, "text"));
    }
  }
}
