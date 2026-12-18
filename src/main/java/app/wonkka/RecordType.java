// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A kind of record the business keeps about its customers, with its rules. Its document and fields
 * are not part of the API.
 *
 * @param object Always {@code record_type}.
 * @param name What the business calls it. Null when the type is {@code restricted}: the panel shows
 *     which one has this {@code id}.
 * @param restricted Whether only some of the team may read its records (managers, or who wrote each
 *     one). Its name and its records stay out of the API; whether a customer has it does not.
 * @param frequency {@code once}: one in force per customer, such as a medical clearance. {@code
 *     visit}: an entry per visit, which is never asked for and never expires. One of {@code once},
 *     {@code visit}.
 * @param customerFills Whether the customer fills it in from a link, which is what {@code POST
 *     /record-requests} gives. Otherwise only the team does, in the panel.
 * @param expiry {@code never} expires; {@code months} after its date ({@code validity_months}); or
 *     on the {@code date} written on each record. One of {@code never}, {@code months}, {@code
 *     date}.
 * @param validityMonths How long it is valid, when {@code expiry} is {@code months}.
 * @param remindsExpiry Whether the customer is asked for a new one on WhatsApp before it expires.
 * @param bookingRule What a booking does when the customer has none in force. {@code ask} sends
 *     them the link after booking. {@code require} refuses what the customer books on their own
 *     until it is complete, with the assistant or with {@code POST /bookings} ({@code
 *     booking.rejected}); the team still can, and so does {@code override_rules}. An enrollment
 *     made with {@code POST /enrollments} is the team's, and is not stopped. One of {@code none},
 *     {@code ask}, {@code require}.
 * @param bookingServiceIds The services {@code booking_rule} is about. Null: every service, or no
 *     rule.
 * @param accessRule {@code block}: the door does not let in who has none in force ({@code
 *     record_required} in an access check). One of {@code none}, {@code block}.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record RecordType(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("name") String name,
    @SerializedName("restricted") boolean restricted,
    @SerializedName("frequency") String frequency,
    @SerializedName("customer_fills") boolean customerFills,
    @SerializedName("expiry") String expiry,
    @SerializedName("validity_months") Long validityMonths,
    @SerializedName("reminds_expiry") boolean remindsExpiry,
    @SerializedName("booking_rule") String bookingRule,
    @SerializedName("booking_service_ids") List<String> bookingServiceIds,
    @SerializedName("access_rule") String accessRule,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
