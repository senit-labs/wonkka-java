// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * The list price, in the minor unit. Required to create a service. With {@code rental_terms}, it is
 * the price of one period of its {@code unit}; the ones in {@code other_rates} have their own.
 *
 * @param currency Must be the workspace's currency.
 */
public record ServiceWritePrice(
    @SerializedName("amount") long amount,
    @SerializedName("currency") String currency) {
  /** A {@code ServiceWritePrice} to fill: set its fields, then call {@link Builder#build()}. */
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
    public ServiceWritePrice build() {
      return new ServiceWritePrice(
          Objects.requireNonNull(amount, "amount"),
          Objects.requireNonNull(currency, "currency"));
    }
  }
}
