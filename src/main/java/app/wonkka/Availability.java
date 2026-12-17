// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * The times a service can still be booked, on one day or over a few.
 *
 * @param object Always {@code availability}.
 * @param date The day read, or the first one of a range.
 * @param dateTo The last day read: the same as {@code date} when one day was asked for.
 * @param timezone The location's time zone, which {@code date} is read in.
 */
public record Availability(
    @SerializedName("object") String object,
    @SerializedName("service_id") String serviceId,
    @SerializedName("date") String date,
    @SerializedName("date_to") String dateTo,
    @SerializedName("timezone") String timezone,
    @SerializedName("slots") List<AvailabilitySlotsItem> slots) {}
