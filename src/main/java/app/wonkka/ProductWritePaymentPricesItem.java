// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param paymentMethod One of {@code online}, {@code online_transfer}, {@code bank_transfer},
 *     {@code cash}.
 */
public record ProductWritePaymentPricesItem(
    @SerializedName("payment_method") String paymentMethod,
    @SerializedName("price") ProductWritePaymentPricesItemPrice price) {
  /** A {@code ProductWritePaymentPricesItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String paymentMethod;
    private ProductWritePaymentPricesItemPrice price;

    private Builder() {}

    /** One of {@code online}, {@code online_transfer}, {@code bank_transfer}, {@code cash}. */
    public Builder paymentMethod(String paymentMethod) {
      this.paymentMethod = paymentMethod;
      return this;
    }

    public Builder price(ProductWritePaymentPricesItemPrice price) {
      this.price = price;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductWritePaymentPricesItem build() {
      return new ProductWritePaymentPricesItem(
          Objects.requireNonNull(paymentMethod, "paymentMethod"),
          Objects.requireNonNull(price, "price"));
    }
  }
}
