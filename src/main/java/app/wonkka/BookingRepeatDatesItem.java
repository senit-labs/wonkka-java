// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param status {@code booked} carries its {@code booking}; {@code unavailable} was not booked, and
 *     {@code detail} says why. One of {@code booked}, {@code unavailable}.
 */
public record BookingRepeatDatesItem(
    @SerializedName("starts_at") String startsAt,
    @SerializedName("status") String status,
    @SerializedName("booking") Booking booking,
    @SerializedName("detail") String detail) {}
