// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param customerId Who would use it: the customer's {@code id}, or {@code ext:} followed by your
 *     {@code external_id}.
 * @param paymentMethod How the customer would pay; some codes are good for some ways only. One of
 *     {@code online}, {@code online_transfer}, {@code bank_transfer}, {@code cash}.
 */
public record DiscountCodeValidate(
    @SerializedName("code") String code,
    @SerializedName("customer_id") String customerId,
    @SerializedName("items") List<DiscountCodeValidateItemsItem> items,
    @SerializedName("payment_method") String paymentMethod) {
  /** A {@code DiscountCodeValidate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String code;
    private String customerId;
    private List<DiscountCodeValidateItemsItem> items;
    private String paymentMethod;

    private Builder() {}

    public Builder code(String code) {
      this.code = code;
      return this;
    }

    /**
     * Who would use it: the customer's {@code id}, or {@code ext:} followed by your {@code
     * external_id}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    public Builder items(List<DiscountCodeValidateItemsItem> items) {
      this.items = items;
      return this;
    }

    /**
     * How the customer would pay; some codes are good for some ways only. One of {@code online},
     * {@code online_transfer}, {@code bank_transfer}, {@code cash}.
     */
    public Builder paymentMethod(String paymentMethod) {
      this.paymentMethod = paymentMethod;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public DiscountCodeValidate build() {
      return new DiscountCodeValidate(
          Objects.requireNonNull(code, "code"),
          Objects.requireNonNull(customerId, "customerId"),
          Objects.requireNonNull(items, "items"),
          paymentMethod);
    }
  }
}
