// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param slotId The delivery slot it was placed in.
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt A moment in UTC, in ISO 8601.
 */
public record OrderFulfillmentDeliveryWindow(
    @SerializedName("slot_id") String slotId,
    @SerializedName("name") String name,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt) {}
