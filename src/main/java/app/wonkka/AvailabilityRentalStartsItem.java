// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param date The date it can start on, in the location's time zone.
 * @param startsAt When it is handed over that day: what {@code POST /bookings} takes as {@code
 *     starts_at}.
 * @param lengths Each length it can be rented for from that date, with its list price for all of
 *     it. It may skip one: one night can be taken or end on a closed day while two are fine.
 */
public record AvailabilityRentalStartsItem(
    @SerializedName("date") String date,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("lengths") List<AvailabilityRentalStartsItemLengthsItem> lengths) {}
