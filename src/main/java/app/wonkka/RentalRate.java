// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Another period a rental is sold by, at its own price.
 *
 * @param unit What one period of this rate is. Neither the rental's own {@code unit} nor another
 *     rate's. One of {@code day}, {@code night}, {@code week}, {@code half_month}, {@code month}.
 * @param minUnits The fewest periods it is rented for.
 * @param maxUnits The most periods it is rented for; null: no limit of its own, up to 90 days or
 *     nights, 52 weeks, 24 half months or 12 months.
 */
public record RentalRate(
    @SerializedName("unit") String unit,
    @SerializedName("price") Money price,
    @SerializedName("min_units") long minUnits,
    @SerializedName("max_units") Long maxUnits) {}
