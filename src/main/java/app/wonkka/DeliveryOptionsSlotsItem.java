// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param id Send it as {@code fulfillment.delivery_slot_id}.
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt A moment in UTC, in ISO 8601.
 * @param fee What a delivery in it costs, for the zone asked about. Null when the slot does not go
 *     to that zone.
 * @param capacity Deliveries it takes that day. Null is no limit.
 * @param booked Deliveries already in it.
 * @param status {@code open} takes the order. {@code full} reached its limit. {@code over} already
 *     ended. {@code closed}: the business is closed then. {@code not_here}: it does not go to that
 *     zone. {@code closed_for_orders}: too close to its start. One of {@code open}, {@code full},
 *     {@code over}, {@code closed}, {@code not_here}, {@code closed_for_orders}.
 */
public record DeliveryOptionsSlotsItem(
    @SerializedName("id") String id,
    @SerializedName("name") String name,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("fee") Money fee,
    @SerializedName("capacity") Long capacity,
    @SerializedName("booked") long booked,
    @SerializedName("status") String status) {}
