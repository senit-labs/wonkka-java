// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param productId The product one bundle delivers: its {@code id}, or {@code ext:} followed by
 *     your {@code external_id}. It may come earlier in the same request.
 * @param quantity Units of it in one bundle.
 */
public record ProductWriteComponentsItem(
    @SerializedName("product_id") String productId,
    @SerializedName("quantity") long quantity) {
  /** A {@code ProductWriteComponentsItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String productId;
    private Long quantity;

    private Builder() {}

    /**
     * The product one bundle delivers: its {@code id}, or {@code ext:} followed by your {@code
     * external_id}. It may come earlier in the same request.
     */
    public Builder productId(String productId) {
      this.productId = productId;
      return this;
    }

    /** Units of it in one bundle. */
    public Builder quantity(long quantity) {
      this.quantity = quantity;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductWriteComponentsItem build() {
      return new ProductWriteComponentsItem(
          Objects.requireNonNull(productId, "productId"),
          Objects.requireNonNull(quantity, "quantity"));
    }
  }
}
