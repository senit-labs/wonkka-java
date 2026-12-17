// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * The whole line as it should be. Changing its name, quantity or price after its quote went out
 * makes it {@code pending} again.
 *
 * @param kind One of {@code part}, {@code labour}.
 * @param productId The product (a part) or service (labour) of the catalog. Left out or null: a
 *     line written freely.
 * @param unitPrice In the currency's minor unit.
 */
public record WorkOrderItemUpdate(
    @SerializedName("item_id") String itemId,
    @SerializedName("kind") String kind,
    @SerializedName("product_id") String productId,
    @SerializedName("name") String name,
    @SerializedName("quantity") long quantity,
    @SerializedName("unit_price") long unitPrice) {
  /** A {@code WorkOrderItemUpdate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String itemId;
    private String kind;
    private String productId;
    private String name;
    private Long quantity;
    private Long unitPrice;

    private Builder() {}

    public Builder itemId(String itemId) {
      this.itemId = itemId;
      return this;
    }

    /** One of {@code part}, {@code labour}. */
    public Builder kind(String kind) {
      this.kind = kind;
      return this;
    }

    /**
     * The product (a part) or service (labour) of the catalog. Left out or null: a line written
     * freely.
     */
    public Builder productId(String productId) {
      this.productId = productId;
      return this;
    }

    public Builder name(String name) {
      this.name = name;
      return this;
    }

    public Builder quantity(long quantity) {
      this.quantity = quantity;
      return this;
    }

    /** In the currency's minor unit. */
    public Builder unitPrice(long unitPrice) {
      this.unitPrice = unitPrice;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public WorkOrderItemUpdate build() {
      return new WorkOrderItemUpdate(
          Objects.requireNonNull(itemId, "itemId"),
          Objects.requireNonNull(kind, "kind"),
          productId,
          Objects.requireNonNull(name, "name"),
          Objects.requireNonNull(quantity, "quantity"),
          Objects.requireNonNull(unitPrice, "unitPrice"));
    }
  }
}
