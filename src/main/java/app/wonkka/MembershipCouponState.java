// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * The coupon on a membership.
 *
 * @param object Always {@code membership_coupon_state}.
 * @param available Whether the membership can take a coupon: one that ended cannot.
 * @param fee The fee before the coupon.
 * @param nextChargeAt When the next fee is due: the first a new coupon discounts.
 * @param endsAt The last fee the coupon discounts. Null while it lasts forever, and without a
 *     coupon.
 * @param coupon The coupon on it. Null when it has none.
 */
public record MembershipCouponState(
    @SerializedName("object") String object,
    @SerializedName("membership_id") String membershipId,
    @SerializedName("available") boolean available,
    @SerializedName("fee") Money fee,
    @SerializedName("next_charge_at") String nextChargeAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("coupon") MembershipCouponStateCoupon coupon) {}
