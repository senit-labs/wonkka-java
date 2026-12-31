// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record ProductAvailabilityRequest(
    @SerializedName("products") List<ProductAvailabilityRequestProductsItem> products) {
  /** A {@code ProductAvailabilityRequest} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private List<ProductAvailabilityRequestProductsItem> products;

    private Builder() {}

    public Builder products(List<ProductAvailabilityRequestProductsItem> products) {
      this.products = products;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductAvailabilityRequest build() {
      return new ProductAvailabilityRequest(
          Objects.requireNonNull(products, "products"));
    }
  }
}
