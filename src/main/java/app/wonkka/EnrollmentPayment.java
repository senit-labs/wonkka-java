// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param method How the customer paid. One of {@code cash}, {@code bank_transfer}, {@code card},
 *     {@code other}.
 * @param amount What was collected. Left out, it is everything the enrollment still owes.
 * @param externalId Your id for the payment. Sending the same one again records nothing new, so a
 *     retry is safe.
 * @param notifyCustomer Whether the customer gets the receipt on WhatsApp. Left out, the business's
 *     own rule decides.
 */
public record EnrollmentPayment(
    @SerializedName("method") String method,
    @SerializedName("amount") EnrollmentPaymentAmount amount,
    @SerializedName("external_id") String externalId,
    @SerializedName("note") String note,
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code EnrollmentPayment} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String method;
    private EnrollmentPaymentAmount amount;
    private String externalId;
    private String note;
    private Boolean notifyCustomer;

    private Builder() {}

    /**
     * How the customer paid. One of {@code cash}, {@code bank_transfer}, {@code card}, {@code
     * other}.
     */
    public Builder method(String method) {
      this.method = method;
      return this;
    }

    /** What was collected. Left out, it is everything the enrollment still owes. */
    public Builder amount(EnrollmentPaymentAmount amount) {
      this.amount = amount;
      return this;
    }

    /**
     * Your id for the payment. Sending the same one again records nothing new, so a retry is safe.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    public Builder note(String note) {
      this.note = note;
      return this;
    }

    /**
     * Whether the customer gets the receipt on WhatsApp. Left out, the business's own rule decides.
     */
    public Builder notifyCustomer(boolean notifyCustomer) {
      this.notifyCustomer = notifyCustomer;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public EnrollmentPayment build() {
      return new EnrollmentPayment(
          Objects.requireNonNull(method, "method"),
          amount,
          externalId,
          note,
          notifyCustomer);
    }
  }
}
