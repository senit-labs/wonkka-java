// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param productId The product's {@code id}, or {@code ext:} followed by your {@code external_id}.
 */
public record DiscountCodeValidateItemsItem(
    @SerializedName("product_id") String productId,
    @SerializedName("quantity") long quantity) {
  /** A {@code DiscountCodeValidateItemsItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String productId;
    private Long quantity;

    private Builder() {}

    /** The product's {@code id}, or {@code ext:} followed by your {@code external_id}. */
    public Builder productId(String productId) {
      this.productId = productId;
      return this;
    }

    public Builder quantity(long quantity) {
      this.quantity = quantity;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public DiscountCodeValidateItemsItem build() {
      return new DiscountCodeValidateItemsItem(
          Objects.requireNonNull(productId, "productId"),
          Objects.requireNonNull(quantity, "quantity"));
    }
  }
}
