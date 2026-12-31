// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * How a location's dining room works.
 *
 * @param object Always {@code dining_settings}.
 * @param timezone The location's time zone, which its hours are read in.
 * @param cover What each person who pays it is charged with a table's first order. Null when none
 *     is charged. Wonkka adds it by itself: never send it as an item.
 * @param payAhead Whether an order a diner sends from the table's QR is paid before it goes to the
 *     kitchen.
 * @param kitchen Whether the kitchen takes orders now. Null when it keeps no hours of its own.
 * @param waiters Who serves tables, for a bill and its tips.
 * @param areas The parts of the room with tables.
 */
public record DiningSettings(
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("timezone") String timezone,
    @SerializedName("cover") DiningSettingsCover cover,
    @SerializedName("pay_ahead") boolean payAhead,
    @SerializedName("tips") DiningSettingsTips tips,
    @SerializedName("kitchen") DiningSettingsKitchen kitchen,
    @SerializedName("waiters") List<DiningSettingsWaitersItem> waiters,
    @SerializedName("areas") List<DiningSettingsAreasItem> areas,
    @SerializedName("reservations") DiningSettingsReservations reservations) {}
