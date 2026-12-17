// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param dayOfWeek The day of the week, from 0 (Sunday) to 6 (Saturday).
 * @param startTime When it opens, as {@code HH:MM} in the location's time zone.
 * @param endTime When it closes, as {@code HH:MM} in the location's time zone.
 */
public record BookingSettingsOpeningHoursItem(
    @SerializedName("day_of_week") long dayOfWeek,
    @SerializedName("start_time") String startTime,
    @SerializedName("end_time") String endTime) {}
