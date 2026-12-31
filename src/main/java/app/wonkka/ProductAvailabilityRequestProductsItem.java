// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param productId The product's {@code id}, or {@code ext:} followed by your {@code external_id}.
 * @param available {@code false} marks it sold out: nobody can order it, on WhatsApp, the digital
 *     menu, the counter or here. {@code true} puts it back.
 * @param until For one sold out: {@code today} puts it back by itself the next morning, at 6 on the
 *     location's clock; {@code back} waits until it is made available again. Left out, {@code
 *     today}. One of {@code today}, {@code back}.
 */
public record ProductAvailabilityRequestProductsItem(
    @SerializedName("product_id") String productId,
    @SerializedName("available") boolean available,
    @SerializedName("until") String until) {
  /** A {@code ProductAvailabilityRequestProductsItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String productId;
    private Boolean available;
    private String until;

    private Builder() {}

    /** The product's {@code id}, or {@code ext:} followed by your {@code external_id}. */
    public Builder productId(String productId) {
      this.productId = productId;
      return this;
    }

    /**
     * {@code false} marks it sold out: nobody can order it, on WhatsApp, the digital menu, the
     * counter or here. {@code true} puts it back.
     */
    public Builder available(boolean available) {
      this.available = available;
      return this;
    }

    /**
     * For one sold out: {@code today} puts it back by itself the next morning, at 6 on the
     * location's clock; {@code back} waits until it is made available again. Left out, {@code
     * today}. One of {@code today}, {@code back}.
     */
    public Builder until(String until) {
      this.until = until;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductAvailabilityRequestProductsItem build() {
      return new ProductAvailabilityRequestProductsItem(
          Objects.requireNonNull(productId, "productId"),
          Objects.requireNonNull(available, "available"),
          until);
    }
  }
}
