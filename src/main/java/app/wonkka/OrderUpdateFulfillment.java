// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param address Where it goes now, for a delivery or a shipment. On its own it changes no price.
 * @param notes Floor, apartment and what the courier needs to know, for a delivery. {@code null} or
 *     an empty text clears them.
 * @param deliveryZoneId The delivery zone it goes to now, from {@code GET /delivery-options}: the
 *     delivery fee is ruled again for it, free delivery included. Left out, the order keeps the fee
 *     it was taken with. Only for a delivery that is not in a delivery slot.
 */
public record OrderUpdateFulfillment(
    @SerializedName("address") String address,
    @SerializedName("notes") String notes,
    @SerializedName("delivery_zone_id") String deliveryZoneId) {
  /** A {@code OrderUpdateFulfillment} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String address;
    private String notes;
    private String deliveryZoneId;

    private Builder() {}

    /** Where it goes now, for a delivery or a shipment. On its own it changes no price. */
    public Builder address(String address) {
      this.address = address;
      return this;
    }

    /**
     * Floor, apartment and what the courier needs to know, for a delivery. {@code null} or an empty
     * text clears them.
     */
    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    /**
     * The delivery zone it goes to now, from {@code GET /delivery-options}: the delivery fee is
     * ruled again for it, free delivery included. Left out, the order keeps the fee it was taken
     * with. Only for a delivery that is not in a delivery slot.
     */
    public Builder deliveryZoneId(String deliveryZoneId) {
      this.deliveryZoneId = deliveryZoneId;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public OrderUpdateFulfillment build() {
      return new OrderUpdateFulfillment(
          address,
          notes,
          deliveryZoneId);
    }
  }
}
