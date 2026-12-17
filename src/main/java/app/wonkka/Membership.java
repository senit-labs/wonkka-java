// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A customer's membership: the plan they pay and how it stands.
 *
 * @param object Always {@code membership}.
 * @param status {@code active} has its fee paid or, once {@code current_period_end} passed, is
 *     still inside the plan's days to pay ({@code standing} reads {@code owing}); {@code past_due}
 *     owes a fee: its days to pay ran out, or the member joined with a first fee still to pay
 *     online; {@code paused} is on hold; {@code canceled} and {@code expired} ended. Only an {@code
 *     active} membership whose paid period has not ended opens the door: the days to pay are for
 *     paying, and let nobody in. One of {@code active}, {@code past_due}, {@code paused}, {@code
 *     canceled}, {@code expired}.
 * @param plan The plan the member is on. Null when it was deleted.
 * @param type {@code pack} is a pack bought once: it never renews, is not paused and ends when it
 *     expires or its benefits run out. A customer may hold several. One of {@code recurring},
 *     {@code pack}.
 * @param price What the member pays each period.
 * @param interval How often the plan is paid: every {@code count} {@code unit}s.
 * @param currentPeriodStart A moment in UTC, in ISO 8601.
 * @param currentPeriodEnd Until when what was paid lasts.
 * @param standing Where the member stands with their fee, as the panel shows it. {@code current}:
 *     paid, more than a week left. {@code expiring}: paid, ends within a week. {@code owing}: the
 *     period ended and its fee can still be paid on time. {@code expired}: past the days to pay.
 *     {@code pending}: joined with a first fee still to pay online. {@code inactive}: paused or
 *     ended. One of {@code current}, {@code expiring}, {@code owing}, {@code expired}, {@code
 *     pending}, {@code inactive}.
 * @param payUntil The end of the last day the next fee can be paid on time: {@code
 *     current_period_end} plus the plan's days to pay.
 * @param amountDue The fee the member owes right now, without the late fee: a fee waiting to be
 *     paid, or the period after the one that ended. Zero when nothing is owed.
 * @param lateFee What paying {@code amount_due} today adds for being late, by the plan's {@code
 *     late_fees}. Zero when it is on time.
 * @param paymentUrl Where the customer pays the fee online, while a payment link is open. Null
 *     otherwise.
 * @param billingDay The day of the month the plan is paid on. Null when the member pays on the day
 *     they joined.
 * @param lastVisitAt The member's latest check-in at the location. Null when they never came in.
 * @param automaticDebit The member's automatic debit, when the business's Mercado Pago charges them
 *     every period. Null when they pay each fee from a reminder or by hand. A fee registered
 *     another way ({@code POST /memberships/{id}/renew}, or the team at the desk) ends the
 *     automatic debit too.
 * @param fixedSlots The class days and times the member keeps every week. Each paid period seats
 *     them in those classes, covered by the plan.
 * @param makeups Classes of their fixed schedule the member missed and can still make up: the ones
 *     they skipped, and the ones the business closed or cancelled.
 * @param benefits What the plan gives the member right now and how much of it was used: one entry
 *     per benefit, for the period or the week that is running.
 * @param pausedAt Since when it is on hold. While the status is still {@code active}, a pause
 *     booked for that moment: the end of the paid period, on a plan that pauses that way. Null when
 *     there is no pause.
 * @param pauseReason Why it was paused, in the words of whoever paused it. Null when none was
 *     given, and when there is no pause.
 * @param resumesOn The day the member plans to be back, as {@code YYYY-MM-DD} in the location's
 *     time zone: Wonkka resumes the membership that day. When that day finds no paid time left to
 *     come back to, the membership stays paused and this goes back to null: renew it instead. Null
 *     when the pause has no end set.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Membership(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("customer") MembershipCustomer customer,
    @SerializedName("plan") MembershipPlan plan,
    @SerializedName("type") String type,
    @SerializedName("price") Money price,
    @SerializedName("interval") MembershipInterval interval,
    @SerializedName("current_period_start") String currentPeriodStart,
    @SerializedName("current_period_end") String currentPeriodEnd,
    @SerializedName("standing") String standing,
    @SerializedName("pay_until") String payUntil,
    @SerializedName("amount_due") Money amountDue,
    @SerializedName("late_fee") Money lateFee,
    @SerializedName("payment_url") String paymentUrl,
    @SerializedName("billing_day") Long billingDay,
    @SerializedName("last_visit_at") String lastVisitAt,
    @SerializedName("automatic_debit") MembershipAutomaticDebit automaticDebit,
    @SerializedName("fixed_slots") List<MembershipFixedSlotsItem> fixedSlots,
    @SerializedName("makeups") List<MembershipMakeupsItem> makeups,
    @SerializedName("benefits") List<MembershipBenefitsItem> benefits,
    @SerializedName("paused_at") String pausedAt,
    @SerializedName("pause_reason") String pauseReason,
    @SerializedName("resumes_on") String resumesOn,
    @SerializedName("canceled_at") String canceledAt,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
