// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param customerId Who buys it, who pays and who gets it on WhatsApp once paid: the customer's
 *     {@code id}, or {@code ext:} followed by your {@code external_id}.
 * @param amount What it is worth, in the currency's minor unit.
 * @param message Shown on the card's page.
 * @param validityMonths Months it lasts, counted from its payment. Left out, it never expires.
 * @param paymentMethod How it is paid. A way your system already collected ({@code cash}, {@code
 *     bank_transfer}, {@code card}, {@code other}) is written down as paid and the card works at
 *     once; with {@code online} or {@code online_transfer} Wonkka sends the customer the link and
 *     the card works once it is paid. One of {@code cash}, {@code bank_transfer}, {@code card},
 *     {@code other}, {@code online}, {@code online_transfer}.
 */
public record GiftCardCreate(
    @SerializedName("customer_id") String customerId,
    @SerializedName("amount") long amount,
    @SerializedName("recipient_name") String recipientName,
    @SerializedName("message") String message,
    @SerializedName("validity_months") Long validityMonths,
    @SerializedName("payment_method") String paymentMethod) {
  /** A {@code GiftCardCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String customerId;
    private Long amount;
    private String recipientName;
    private String message;
    private Long validityMonths;
    private String paymentMethod;

    private Builder() {}

    /**
     * Who buys it, who pays and who gets it on WhatsApp once paid: the customer's {@code id}, or
     * {@code ext:} followed by your {@code external_id}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    /** What it is worth, in the currency's minor unit. */
    public Builder amount(long amount) {
      this.amount = amount;
      return this;
    }

    public Builder recipientName(String recipientName) {
      this.recipientName = recipientName;
      return this;
    }

    /** Shown on the card's page. */
    public Builder message(String message) {
      this.message = message;
      return this;
    }

    /** Months it lasts, counted from its payment. Left out, it never expires. */
    public Builder validityMonths(long validityMonths) {
      this.validityMonths = validityMonths;
      return this;
    }

    /**
     * How it is paid. A way your system already collected ({@code cash}, {@code bank_transfer},
     * {@code card}, {@code other}) is written down as paid and the card works at once; with {@code
     * online} or {@code online_transfer} Wonkka sends the customer the link and the card works once
     * it is paid. One of {@code cash}, {@code bank_transfer}, {@code card}, {@code other}, {@code
     * online}, {@code online_transfer}.
     */
    public Builder paymentMethod(String paymentMethod) {
      this.paymentMethod = paymentMethod;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public GiftCardCreate build() {
      return new GiftCardCreate(
          Objects.requireNonNull(customerId, "customerId"),
          Objects.requireNonNull(amount, "amount"),
          recipientName,
          message,
          validityMonths,
          Objects.requireNonNull(paymentMethod, "paymentMethod"));
    }
  }
}
