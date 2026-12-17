// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A customer's seat in a class.
 *
 * @param object Always {@code enrollment}.
 * @param reference The enrollment's number, as the business and the customer read it. Null while
 *     the person only waits in line.
 * @param status {@code enrolled} has a seat; {@code waitlisted} is in line for one; {@code
 *     canceled} gave it up. One of {@code enrolled}, {@code waitlisted}, {@code canceled}.
 * @param classSession The class the seat is in.
 * @param seats How many seats the customer took.
 * @param trial Whether it is the customer's trial class.
 * @param noShow Whether the team marked that the customer did not come. The same as {@code
 *     attendance: no_show}.
 * @param attendance Whether the customer came. {@code no_show}: the team marked them absent. {@code
 *     attended}: the class started and nobody marked them absent. Wonkka keeps only who was absent
 *     from a class, so {@code attended} is what every started class reads until someone is marked
 *     {@code no_show}: it does not mean anyone checked them in. Null while the class has not
 *     started, and for a place that is waiting or cancelled. One of {@code attended}, {@code
 *     no_show}.
 * @param waitlistedAt Since when they wait in line, which is their place in it. Null for a seat
 *     taken right away.
 * @param offerExpiresAt Until when the seat that freed up is kept for them, while they are {@code
 *     waitlisted} and were offered it. Null when no offer is open.
 * @param cancellationReason Why the team cancelled it, in their words. Null when it is not
 *     cancelled, and when the customer gave it up or it ended by itself.
 * @param membershipId The membership that pays for the seat, when the customer's plan covers it.
 * @param paid What the business collected and still keeps, online or by hand: everything collected
 *     less {@code refunded}.
 * @param refunded What was given back to the customer, of what they had paid.
 * @param balance What is still owed: {@code total} less everything collected, which is {@code paid}
 *     plus {@code refunded}, and never below 0. A refund does not reopen the debt: paid in full and
 *     then refunded in full, it reads {@code paid} 0, {@code refunded} the total and {@code
 *     balance} 0.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Enrollment(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("reference") String reference,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("class_session") EnrollmentClassSession classSession,
    @SerializedName("customer") EnrollmentCustomer customer,
    @SerializedName("seats") long seats,
    @SerializedName("trial") boolean trial,
    @SerializedName("no_show") boolean noShow,
    @SerializedName("attendance") String attendance,
    @SerializedName("waitlisted_at") String waitlistedAt,
    @SerializedName("offer_expires_at") String offerExpiresAt,
    @SerializedName("cancellation_reason") String cancellationReason,
    @SerializedName("membership_id") String membershipId,
    @SerializedName("total") Money total,
    @SerializedName("paid") Money paid,
    @SerializedName("refunded") Money refunded,
    @SerializedName("balance") Money balance,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt,
    @SerializedName("canceled_at") String canceledAt) {}
