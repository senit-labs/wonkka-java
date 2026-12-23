// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * The times a service can still be booked, on one day or over a few.
 *
 * @param object Always {@code availability}.
 * @param date The day read, or the first one of a range.
 * @param dateTo The last day read: the same as {@code date} when one day was asked for.
 * @param timezone The location's time zone, which {@code date} is read in.
 * @param stayUnit For a rental by dates, the period {@code rental_starts} counts and prices: the
 *     one asked for, or the rental's own. What {@code POST /bookings} takes as {@code stay_unit}.
 *     Null for a service booked by the hour. One of {@code day}, {@code night}, {@code week},
 *     {@code half_month}, {@code month}.
 * @param rentalStarts For a rental by dates (the service's {@code rental_terms}), the dates it can
 *     start on; its {@code slots} are empty. Lengths go up to 30 unless its minimum or the {@code
 *     stay_units} asked for is longer. Null for a service booked by the hour.
 */
public record Availability(
    @SerializedName("object") String object,
    @SerializedName("service_id") String serviceId,
    @SerializedName("date") String date,
    @SerializedName("date_to") String dateTo,
    @SerializedName("timezone") String timezone,
    @SerializedName("slots") List<AvailabilitySlotsItem> slots,
    @SerializedName("stay_unit") String stayUnit,
    @SerializedName("rental_starts") List<AvailabilityRentalStartsItem> rentalStarts) {}
