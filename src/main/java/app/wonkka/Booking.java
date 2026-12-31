// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A time a customer reserved.
 *
 * @param object Always {@code booking}.
 * @param reference The booking's number, as the business and the customer read it.
 * @param externalId Your own id for it, when your system created it through the API.
 * @param status {@code pending_payment} holds the time while the customer pays; {@code confirmed}
 *     is booked; {@code completed} already happened; {@code canceled} and {@code expired} freed the
 *     time. One of {@code pending_payment}, {@code confirmed}, {@code completed}, {@code canceled},
 *     {@code expired}.
 * @param kind An appointment with the business, or something it rents out. One of {@code
 *     appointment}, {@code rental}.
 * @param professional Who attends it, when the service has someone.
 * @param resource The unit it takes (a court, a room), when the service is booked by unit.
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt A moment in UTC, in ISO 8601.
 * @param stayUnit What a rental by dates was booked in; null for any other booking. One of {@code
 *     day}, {@code night}, {@code week}, {@code half_month}, {@code month}.
 * @param stayUnits How many periods it was booked for; null for any other booking.
 * @param attendeeName Who comes, when it is not the customer who booked.
 * @param visit Where the business goes, for a service it gives at the customer's address. Null when
 *     the customer comes to the business.
 * @param attendance Whether the customer came, as the team marked it once the time started. Null
 *     while nobody said: it is not a no-show by default. One of {@code attended}, {@code no_show}.
 * @param customerConfirmedAt When the customer confirmed they are coming, from a reminder. Null
 *     until they do, and again when the booking moves to another time.
 * @param deposit What the business asks ahead to hold the time, when it asks for a deposit; null
 *     when it asks for nothing or for the full price.
 * @param calendarUrl A public page of the booking, with the links that add it to the customer's
 *     calendar.
 * @param paid What the business collected and still keeps, online or by hand: everything collected
 *     less {@code refunded}.
 * @param refunded What was given back to the customer, of what they had paid.
 * @param balance What is still owed: {@code total} less everything collected, which is {@code paid}
 *     plus {@code refunded}, and never below 0. A refund does not reopen the debt: paid in full and
 *     then refunded in full, it reads {@code paid} 0, {@code refunded} the total and {@code
 *     balance} 0.
 * @param source One of {@code whatsapp}, {@code dashboard}, {@code import}, {@code api}, {@code
 *     system}.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Booking(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("reference") String reference,
    @SerializedName("external_id") String externalId,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("kind") String kind,
    @SerializedName("service") BookingService service,
    @SerializedName("professional") BookingProfessional professional,
    @SerializedName("resource") BookingResource resource,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("stay_unit") String stayUnit,
    @SerializedName("stay_units") Long stayUnits,
    @SerializedName("customer") BookingCustomer customer,
    @SerializedName("attendee_name") String attendeeName,
    @SerializedName("visit") BookingVisit visit,
    @SerializedName("attendance") String attendance,
    @SerializedName("customer_confirmed_at") String customerConfirmedAt,
    @SerializedName("deposit") Money deposit,
    @SerializedName("calendar_url") String calendarUrl,
    @SerializedName("total") Money total,
    @SerializedName("paid") Money paid,
    @SerializedName("refunded") Money refunded,
    @SerializedName("balance") Money balance,
    @SerializedName("source") String source,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt,
    @SerializedName("canceled_at") String canceledAt) {}
