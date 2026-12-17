// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Where and when a location delivers.
 *
 * @param object Always {@code delivery_options}.
 * @param date The day the slots are read for. Null when the business has no delivery slots.
 * @param timezone The location's time zone, which {@code date} is read in.
 * @param zones The zones the business delivers to. Empty when it drew none.
 * @param slots The delivery slots that run that day, earliest first. Empty when the business
 *     delivers at any time.
 */
public record DeliveryOptions(
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("date") String date,
    @SerializedName("timezone") String timezone,
    @SerializedName("zones") List<DeliveryOptionsZonesItem> zones,
    @SerializedName("slots") List<DeliveryOptionsSlotsItem> slots) {}
