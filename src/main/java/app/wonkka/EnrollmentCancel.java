// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param reason Why it is cancelled. The customer reads it.
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are.
 * @param makeup For a member's class from their fixed days: {@code true} leaves it to make up
 *     another day, {@code false} does not. Left out, the plan's rules decide.
 */
public record EnrollmentCancel(
    @SerializedName("reason") String reason,
    @SerializedName("notify_customer") Boolean notifyCustomer,
    @SerializedName("makeup") Boolean makeup) {
  /** A {@code EnrollmentCancel} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String reason;
    private Boolean notifyCustomer;
    private Boolean makeup;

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
     * For a member's class from their fixed days: {@code true} leaves it to make up another day,
     * {@code false} does not. Left out, the plan's rules decide.
     */
    public Builder makeup(boolean makeup) {
      this.makeup = makeup;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public EnrollmentCancel build() {
      return new EnrollmentCancel(
          Objects.requireNonNull(reason, "reason"),
          notifyCustomer,
          makeup);
    }
  }
}
