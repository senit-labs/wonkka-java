// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/** What was collected. Left out, it is everything the enrollment still owes. */
public record EnrollmentPaymentAmount(
    @SerializedName("amount") long amount,
    @SerializedName("currency") String currency) {
  /** A {@code EnrollmentPaymentAmount} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private Long amount;
    private String currency;

    private Builder() {}

    public Builder amount(long amount) {
      this.amount = amount;
      return this;
    }

    public Builder currency(String currency) {
      this.currency = currency;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public EnrollmentPaymentAmount build() {
      return new EnrollmentPaymentAmount(
          Objects.requireNonNull(amount, "amount"),
          Objects.requireNonNull(currency, "currency"));
    }
  }
}
