// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * What a coupon would do to a member's coming charges.
 *
 * @param object Always {@code membership_coupon_preview}.
 * @param fee Each charge before the coupon.
 * @param discountedFee Each charge with it.
 * @param startsAt The first charge it would discount.
 * @param endsAt The last one. Null when it lasts forever.
 */
public record MembershipCouponPreview(
    @SerializedName("object") String object,
    @SerializedName("code") String code,
    @SerializedName("name") String name,
    @SerializedName("discount") MembershipCouponPreviewDiscount discount,
    @SerializedName("cycles") Long cycles,
    @SerializedName("fee") Money fee,
    @SerializedName("discounted_fee") Money discountedFee,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt) {}
