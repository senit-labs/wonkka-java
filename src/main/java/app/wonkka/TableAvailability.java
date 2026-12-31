// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * When a group gets a table on a day.
 *
 * @param object Always {@code table_availability}.
 * @param date The day, as {@code YYYY-MM-DD} in the location's time zone.
 * @param timezone The time zone the location keeps its hours in.
 * @param times The day's times. Empty when the location is closed.
 */
public record TableAvailability(
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("date") String date,
    @SerializedName("guests") long guests,
    @SerializedName("timezone") String timezone,
    @SerializedName("times") List<TableAvailabilityTimesItem> times) {}
