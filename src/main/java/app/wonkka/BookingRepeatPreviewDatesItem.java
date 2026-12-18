// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt A moment in UTC, in ISO 8601.
 * @param available Whether the booking can be repeated then.
 * @param detail Why it cannot: the time is taken, outside the hours or beyond what customers may
 *     book. Null when it can.
 */
public record BookingRepeatPreviewDatesItem(
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("available") boolean available,
    @SerializedName("detail") String detail) {}
