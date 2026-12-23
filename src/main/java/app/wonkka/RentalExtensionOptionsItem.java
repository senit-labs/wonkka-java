// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param endsAt When it would end: what {@code POST /bookings/{id}/extend} takes as {@code
 *     ends_at}.
 * @param addedUnits How many periods that adds; null for a rental by the hour.
 * @param price What that adds to the booking's total.
 */
public record RentalExtensionOptionsItem(
    @SerializedName("ends_at") String endsAt,
    @SerializedName("added_units") Long addedUnits,
    @SerializedName("price") Money price) {}
