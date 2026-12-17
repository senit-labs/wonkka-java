// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * The rules a location takes bookings by. Free times and new bookings already follow them.
 *
 * @param object Always {@code booking_settings}.
 * @param timezone The location's time zone, which its hours are read in.
 * @param openingHours When the location is usually open each week. An hours change ({@code GET
 *     /hours-changes}) replaces it on its dates. A professional or a unit with hours of their own
 *     follows those instead, kept inside an hours change of the location on its dates.
 * @param bookingWindowDays How many days ahead a booking can be made: today and this many days
 *     after it. Null: no limit.
 * @param minNoticeMinutes How long before it starts a time can still be booked. 0: any time that
 *     has not passed.
 * @param confirmationRequired Whether a time the customer picks in the chat waits for their
 *     confirmation before it is booked. A booking made through the API is booked at once.
 * @param concurrentLimit How many bookings of services without a professional or a unit may overlap
 *     at the location.
 */
public record BookingSettings(
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("timezone") String timezone,
    @SerializedName("opening_hours") List<BookingSettingsOpeningHoursItem> openingHours,
    @SerializedName("booking_window_days") Long bookingWindowDays,
    @SerializedName("min_notice_minutes") long minNoticeMinutes,
    @SerializedName("confirmation_required") boolean confirmationRequired,
    @SerializedName("concurrent_limit") long concurrentLimit) {}
