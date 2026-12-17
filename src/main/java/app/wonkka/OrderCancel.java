// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param reason Why it was cancelled. The customer is told this reason.
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are.
 */
public record OrderCancel(
    @SerializedName("reason") String reason,
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code OrderCancel} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String reason;
    private Boolean notifyCustomer;

    private Builder() {}

    /** Why it was cancelled. The customer is told this reason. */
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
    public OrderCancel build() {
      return new OrderCancel(
          Objects.requireNonNull(reason, "reason"),
          notifyCustomer);
    }
  }
}
