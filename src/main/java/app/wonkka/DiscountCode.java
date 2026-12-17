// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A code a customer types to get a discount.
 *
 * @param object Always {@code discount_code}.
 * @param code What the customer types, in upper case.
 * @param status Only an {@code active} code can be used. One of {@code draft}, {@code active},
 *     {@code inactive}, {@code archived}.
 * @param maxDiscount The most it takes off one order; null is no cap.
 * @param minSubtotal What the order must add up to; null is any amount.
 * @param maxUses How many times it can be used in all; null is no limit.
 * @param uses Purchases that were confirmed with it.
 * @param eligibility {@code all} is anyone, {@code first_purchase} only who never bought, and
 *     {@code selected} the customers the business picked. One of {@code all}, {@code
 *     first_purchase}, {@code selected}.
 * @param public_ Whether the assistant may offer it; otherwise the customer has to know it.
 */
public record DiscountCode(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("code") String code,
    @SerializedName("description") String description,
    @SerializedName("status") String status,
    @SerializedName("discount") DiscountCodeDiscount discount,
    @SerializedName("max_discount") Money maxDiscount,
    @SerializedName("min_subtotal") Money minSubtotal,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("max_uses") Long maxUses,
    @SerializedName("max_uses_per_customer") Long maxUsesPerCustomer,
    @SerializedName("uses") long uses,
    @SerializedName("eligibility") String eligibility,
    @SerializedName("public") boolean public_) {}
