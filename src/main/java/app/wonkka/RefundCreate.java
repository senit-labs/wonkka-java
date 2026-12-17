// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param amount How much goes back, in the payment's currency: a part of it. Left out, everything
 *     of the payment not given back yet.
 * @param reason Why the money goes back. The team reads it in the payment.
 */
public record RefundCreate(
    @SerializedName("amount") RefundCreateAmount amount,
    @SerializedName("reason") String reason) {
  /** A {@code RefundCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private RefundCreateAmount amount;
    private String reason;

    private Builder() {}

    /**
     * How much goes back, in the payment's currency: a part of it. Left out, everything of the
     * payment not given back yet.
     */
    public Builder amount(RefundCreateAmount amount) {
      this.amount = amount;
      return this;
    }

    /** Why the money goes back. The team reads it in the payment. */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public RefundCreate build() {
      return new RefundCreate(
          amount,
          Objects.requireNonNull(reason, "reason"));
    }
  }
}
