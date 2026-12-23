// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * How a rental sold by dates works.
 *
 * @param unit What one period is, and what the price is for: a {@code day} (a bike, a car), a
 *     {@code night} (a cabin), a {@code week}, a {@code half_month} of 15 days or a {@code month},
 *     from a date to the same one of the next month (a parking space). One of {@code day}, {@code
 *     night}, {@code week}, {@code half_month}, {@code month}.
 * @param startTime When it is handed over on its first day, as {@code HH:MM} in the location's time
 *     zone.
 * @param endTime When it comes back, as {@code HH:MM}. No later than {@code start_time}, it ends on
 *     the date its last period is complete: one night, the next day; one month from the 5th, the
 *     5th. Later than {@code start_time}, on the date before: one day comes back the same day. By
 *     the night it is never later.
 * @param minUnits The fewest periods it is rented for.
 * @param maxUnits The most periods it is rented for; null: no limit of its own, up to 90 days or
 *     nights, 52 weeks, 24 half months or 12 months.
 * @param withinHours Whether it only starts and ends while the location is open.
 * @param otherRates The other periods it is sold by, each at its own price; empty when it is sold
 *     only by its {@code unit}.
 */
public record RentalTerms(
    @SerializedName("unit") String unit,
    @SerializedName("start_time") String startTime,
    @SerializedName("end_time") String endTime,
    @SerializedName("min_units") long minUnits,
    @SerializedName("max_units") Long maxUnits,
    @SerializedName("within_hours") boolean withinHours,
    @SerializedName("other_rates") List<RentalRate> otherRates) {}
