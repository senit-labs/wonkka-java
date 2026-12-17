// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param reason Why it is cancelled. The customer reads it.
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are.
 */
public record BookingCancel(
    @SerializedName("reason") String reason,
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code BookingCancel} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String reason;
    private Boolean notifyCustomer;

    private Builder() {}

    /** Why it is cancelled. The customer reads it. */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /** Whether the customer is told on WhatsApp. Left out, they are. */
    public Builder notifyCustomer(boolean notifyCustomer) {
      this.notifyCustomer = notifyCustomer;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public BookingCancel build() {
      return new BookingCancel(
          Objects.requireNonNull(reason, "reason"),
          notifyCustomer);
    }
  }
}
