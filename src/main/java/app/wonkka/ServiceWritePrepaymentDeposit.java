// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * The deposit, when {@code requirement} is {@code deposit}.
 *
 * @param currency Must be the workspace's currency.
 */
public record ServiceWritePrepaymentDeposit(
    @SerializedName("amount") long amount,
    @SerializedName("currency") String currency) {
  /** A {@code ServiceWritePrepaymentDeposit} to fill: set its fields, then call {@link Builder#build()}. */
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

    /** Must be the workspace's currency. */
    public Builder currency(String currency) {
      this.currency = currency;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ServiceWritePrepaymentDeposit build() {
      return new ServiceWritePrepaymentDeposit(
          Objects.requireNonNull(amount, "amount"),
          Objects.requireNonNull(currency, "currency"));
    }
  }
}
