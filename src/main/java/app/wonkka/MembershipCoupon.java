// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A coupon the business created for its members' renewal fees. Not an order's discount code.
 *
 * @param object Always {@code membership_coupon}.
 * @param cycles How many charges it discounts. Null for every one.
 * @param expiresOn The last day it can be used, as {@code YYYY-MM-DD}.
 * @param status One of {@code active}, {@code expired}, {@code used_up}, {@code archived}.
 */
public record MembershipCoupon(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("code") String code,
    @SerializedName("name") String name,
    @SerializedName("description") String description,
    @SerializedName("discount") MembershipCouponDiscount discount,
    @SerializedName("cycles") Long cycles,
    @SerializedName("expires_on") String expiresOn,
    @SerializedName("max_uses") Long maxUses,
    @SerializedName("uses") long uses,
    @SerializedName("status") String status,
    @SerializedName("created_at") String createdAt) {}
