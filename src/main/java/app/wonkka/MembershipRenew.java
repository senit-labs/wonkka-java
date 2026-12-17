// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param paymentMethod How the fee is paid. {@code cash}, {@code bank_transfer}, {@code card} and
 *     {@code other}: your system already collected it, and Wonkka writes the payment down and
 *     extends the membership. {@code online}: Wonkka sends the customer a payment link on WhatsApp,
 *     and the period is extended when they pay. {@code online_transfer} does the same with a
 *     transfer to the business's account at Cresium, which Wonkka confirms by itself. A membership
 *     on automatic debit is charged by Mercado Pago each period: renewing it here ends that debit,
 *     and an {@code online} fee paid on Mercado Pago starts a new one. One of {@code cash}, {@code
 *     bank_transfer}, {@code card}, {@code other}, {@code online}, {@code online_transfer}.
 * @param waiveLateFee Whether this fee is let off the plan's late fee. Left out, a fee paid late
 *     adds it.
 */
public record MembershipRenew(
    @SerializedName("payment_method") String paymentMethod,
    @SerializedName("waive_late_fee") Boolean waiveLateFee) {
  /** A {@code MembershipRenew} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String paymentMethod;
    private Boolean waiveLateFee;

    private Builder() {}

    /**
     * How the fee is paid. {@code cash}, {@code bank_transfer}, {@code card} and {@code other}:
     * your system already collected it, and Wonkka writes the payment down and extends the
     * membership. {@code online}: Wonkka sends the customer a payment link on WhatsApp, and the
     * period is extended when they pay. {@code online_transfer} does the same with a transfer to
     * the business's account at Cresium, which Wonkka confirms by itself. A membership on automatic
     * debit is charged by Mercado Pago each period: renewing it here ends that debit, and an {@code
     * online} fee paid on Mercado Pago starts a new one. One of {@code cash}, {@code
     * bank_transfer}, {@code card}, {@code other}, {@code online}, {@code online_transfer}.
     */
    public Builder paymentMethod(String paymentMethod) {
      this.paymentMethod = paymentMethod;
      return this;
    }

    /** Whether this fee is let off the plan's late fee. Left out, a fee paid late adds it. */
    public Builder waiveLateFee(boolean waiveLateFee) {
      this.waiveLateFee = waiveLateFee;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MembershipRenew build() {
      return new MembershipRenew(
          Objects.requireNonNull(paymentMethod, "paymentMethod"),
          waiveLateFee);
    }
  }
}
