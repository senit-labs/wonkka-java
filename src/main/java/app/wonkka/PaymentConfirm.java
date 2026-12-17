// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param method How the money arrived. Left out, {@code bank_transfer}. One of {@code cash}, {@code
 *     bank_transfer}, {@code card}, {@code other}.
 * @param externalId Your id for the payment, such as the bank's own.
 * @param notifyCustomer Whether the customer gets the receipt on WhatsApp. Left out, the business's
 *     own rule decides.
 */
public record PaymentConfirm(
    @SerializedName("method") String method,
    @SerializedName("external_id") String externalId,
    @SerializedName("note") String note,
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code PaymentConfirm} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String method;
    private String externalId;
    private String note;
    private Boolean notifyCustomer;

    private Builder() {}

    /**
     * How the money arrived. Left out, {@code bank_transfer}. One of {@code cash}, {@code
     * bank_transfer}, {@code card}, {@code other}.
     */
    public Builder method(String method) {
      this.method = method;
      return this;
    }

    /** Your id for the payment, such as the bank's own. */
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
    public PaymentConfirm build() {
      return new PaymentConfirm(
          method,
          externalId,
          note,
          notifyCustomer);
    }
  }
}
