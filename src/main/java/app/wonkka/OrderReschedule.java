// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param scheduledFor The new moment the customer gets it, in UTC, inside the location's opening
 *     hours.
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are.
 */
public record OrderReschedule(
    @SerializedName("scheduled_for") String scheduledFor,
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code OrderReschedule} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String scheduledFor;
    private Boolean notifyCustomer;

    private Builder() {}

    /** The new moment the customer gets it, in UTC, inside the location's opening hours. */
    public Builder scheduledFor(String scheduledFor) {
      this.scheduledFor = scheduledFor;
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
    public OrderReschedule build() {
      return new OrderReschedule(
          Objects.requireNonNull(scheduledFor, "scheduledFor"),
          notifyCustomer);
    }
  }
}
