// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param stayUnits How many periods: what {@code POST /bookings} takes as {@code stay_units}.
 * @param endsAt A moment in UTC, in ISO 8601.
 */
public record AvailabilityRentalStartsItemLengthsItem(
    @SerializedName("stay_units") long stayUnits,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("price") Money price) {}
