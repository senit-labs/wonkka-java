// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param enabled Whether customers can reserve a table.
 * @param durationMinutes How long a table is kept for whoever reserved it.
 * @param maxGuests The largest group that reserves on its own; the team arranges a bigger one.
 * @param noticeMinutes How long before it a time can still be reserved.
 * @param daysAhead How many days ahead a table can be reserved.
 * @param depositPerGuest What the business asks per person to keep a table, taken off the bill.
 *     Null when it asks nothing.
 * @param refundHours A customer who cancels this many hours before gets the deposit back. Null: it
 *     is not returned.
 */
public record DiningSettingsReservations(
    @SerializedName("enabled") boolean enabled,
    @SerializedName("duration_minutes") long durationMinutes,
    @SerializedName("max_guests") long maxGuests,
    @SerializedName("notice_minutes") long noticeMinutes,
    @SerializedName("days_ahead") long daysAhead,
    @SerializedName("deposit_per_guest") Money depositPerGuest,
    @SerializedName("refund_hours") Long refundHours) {}
