// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param mode How it reaches the customer. Left out, the way the business uses by default. One of
 *     {@code pickup}, {@code delivery}, {@code shipping}.
 * @param address Where it goes; required for a delivery or a shipment.
 * @param notes Floor, apartment and what the courier needs to know.
 * @param scheduledFor When the customer wants it, in UTC. Left out, as soon as possible.
 * @param deliveryZoneId The delivery zone the address is in, from {@code GET /delivery-options}. It
 *     can set the delivery fee. Only for a delivery.
 * @param deliverySlotId The delivery slot the customer picked, from {@code GET /delivery-options}.
 *     Required for a delivery when the business delivers at set times; it takes the place of {@code
 *     scheduled_for}.
 * @param deliveryDate The day the slot is taken on, as {@code YYYY-MM-DD} in the location's time
 *     zone. Left out, today when the business only takes orders for the same day.
 */
public record OrderCreateFulfillment(
    @SerializedName("mode") String mode,
    @SerializedName("address") String address,
    @SerializedName("notes") String notes,
    @SerializedName("scheduled_for") String scheduledFor,
    @SerializedName("delivery_zone_id") String deliveryZoneId,
    @SerializedName("delivery_slot_id") String deliverySlotId,
    @SerializedName("delivery_date") String deliveryDate) {
  /** A {@code OrderCreateFulfillment} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String mode;
    private String address;
    private String notes;
    private String scheduledFor;
    private String deliveryZoneId;
    private String deliverySlotId;
    private String deliveryDate;

    private Builder() {}

    /**
     * How it reaches the customer. Left out, the way the business uses by default. One of {@code
     * pickup}, {@code delivery}, {@code shipping}.
     */
    public Builder mode(String mode) {
      this.mode = mode;
      return this;
    }

    /** Where it goes; required for a delivery or a shipment. */
    public Builder address(String address) {
      this.address = address;
      return this;
    }

    /** Floor, apartment and what the courier needs to know. */
    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    /** When the customer wants it, in UTC. Left out, as soon as possible. */
    public Builder scheduledFor(String scheduledFor) {
      this.scheduledFor = scheduledFor;
      return this;
    }

    /**
     * The delivery zone the address is in, from {@code GET /delivery-options}. It can set the
     * delivery fee. Only for a delivery.
     */
    public Builder deliveryZoneId(String deliveryZoneId) {
      this.deliveryZoneId = deliveryZoneId;
      return this;
    }

    /**
     * The delivery slot the customer picked, from {@code GET /delivery-options}. Required for a
     * delivery when the business delivers at set times; it takes the place of {@code
     * scheduled_for}.
     */
    public Builder deliverySlotId(String deliverySlotId) {
      this.deliverySlotId = deliverySlotId;
      return this;
    }

    /**
     * The day the slot is taken on, as {@code YYYY-MM-DD} in the location's time zone. Left out,
     * today when the business only takes orders for the same day.
     */
    public Builder deliveryDate(String deliveryDate) {
      this.deliveryDate = deliveryDate;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public OrderCreateFulfillment build() {
      return new OrderCreateFulfillment(
          mode,
          address,
          notes,
          scheduledFor,
          deliveryZoneId,
          deliverySlotId,
          deliveryDate);
    }
  }
}
