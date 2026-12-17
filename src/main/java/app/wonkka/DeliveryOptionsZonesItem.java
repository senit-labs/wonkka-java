// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param id Send it as {@code fulfillment.delivery_zone_id}.
 * @param fee The zone's own delivery fee. Null when it has none and the general fee applies.
 */
public record DeliveryOptionsZonesItem(
    @SerializedName("id") String id,
    @SerializedName("name") String name,
    @SerializedName("fee") Money fee) {}
