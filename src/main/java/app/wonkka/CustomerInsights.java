// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * What a location knows about a customer from their history, as the panel's customer sheet shows
 * it.
 *
 * @param object Always {@code customer_insights}.
 * @param locationId The location these figures were counted at.
 * @param segment Where the customer stands: {@code first_visit} has not come yet, {@code new} came
 *     a few times, {@code regular} keeps coming, and {@code lapsed} has been away for longer than
 *     they usually are. One of {@code first_visit}, {@code new}, {@code regular}, {@code lapsed}.
 * @param whatsappStatus Whether Wonkka's automatic WhatsApp messages reach the customer at this
 *     location: {@code reachable}; {@code no_phone}; {@code opted_out}, they asked not to be
 *     written to; {@code not_allowed}, the business limited who the assistant talks to and they are
 *     left out; {@code automations_off}, the assistant is switched off. One of {@code reachable},
 *     {@code no_phone}, {@code opted_out}, {@code not_allowed}, {@code automations_off}.
 * @param visits Bookings, rentals and classes that already started and the customer kept.
 * @param noShows Visits the customer was marked absent from.
 * @param canceled Bookings and classes that were cancelled, by anyone.
 * @param attendanceRate The share of started visits the customer came to, from 0 to 1. Null before
 *     any.
 * @param spent What the customer paid the location so far.
 * @param unpaid Past operations with a price and no payment recorded. Null when nothing is owed, or
 *     the location does not record payments.
 * @param nextVisitAt When their next booking, rental or class starts. Null when none is ahead.
 * @param averageDaysBetweenVisits Null until the customer came at least twice.
 */
public record CustomerInsights(
    @SerializedName("object") String object,
    @SerializedName("customer_id") String customerId,
    @SerializedName("location_id") String locationId,
    @SerializedName("segment") String segment,
    @SerializedName("whatsapp_status") String whatsappStatus,
    @SerializedName("visits") long visits,
    @SerializedName("no_shows") long noShows,
    @SerializedName("canceled") long canceled,
    @SerializedName("attendance_rate") Double attendanceRate,
    @SerializedName("spent") Money spent,
    @SerializedName("unpaid") CustomerInsightsUnpaid unpaid,
    @SerializedName("first_visit_at") String firstVisitAt,
    @SerializedName("last_visit_at") String lastVisitAt,
    @SerializedName("next_visit_at") String nextVisitAt,
    @SerializedName("average_days_between_visits") Double averageDaysBetweenVisits) {}
