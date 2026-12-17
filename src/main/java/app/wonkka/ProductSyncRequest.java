// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param products From 1 to 100 products.
 */
public record ProductSyncRequest(
    @SerializedName("products") List<ProductWrite> products) {
  /** A {@code ProductSyncRequest} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private List<ProductWrite> products;

    private Builder() {}

    /** From 1 to 100 products. */
    public Builder products(List<ProductWrite> products) {
      this.products = products;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductSyncRequest build() {
      return new ProductSyncRequest(
          Objects.requireNonNull(products, "products"));
    }
  }
}
