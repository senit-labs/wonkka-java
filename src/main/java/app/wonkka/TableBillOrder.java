// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param externalId Your own id for the order. Sending the same one again places nothing new and
 *     answers with the order already placed, so a retry is safe.
 * @param customerId Who orders: the customer's {@code id}, or {@code ext:} followed by your {@code
 *     external_id}. Left out, nobody in particular.
 * @param notes For the kitchen, about the whole order.
 */
public record TableBillOrder(
    @SerializedName("external_id") String externalId,
    @SerializedName("customer_id") String customerId,
    @SerializedName("items") List<TableBillOrderItemsItem> items,
    @SerializedName("notes") String notes) {
  /** A {@code TableBillOrder} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String externalId;
    private String customerId;
    private List<TableBillOrderItemsItem> items;
    private String notes;

    private Builder() {}

    /**
     * Your own id for the order. Sending the same one again places nothing new and answers with the
     * order already placed, so a retry is safe.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /**
     * Who orders: the customer's {@code id}, or {@code ext:} followed by your {@code external_id}.
     * Left out, nobody in particular.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    public Builder items(List<TableBillOrderItemsItem> items) {
      this.items = items;
      return this;
    }

    /** For the kitchen, about the whole order. */
    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableBillOrder build() {
      return new TableBillOrder(
          externalId,
          customerId,
          Objects.requireNonNull(items, "items"),
          notes);
    }
  }
}
