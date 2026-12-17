// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param kind One of {@code percentage}, {@code fixed_amount}.
 * @param percentage For {@code percentage}.
 * @param amountOff For {@code fixed_amount}, in the business's currency. Null when it has no amount
 *     in it.
 */
public record MembershipCouponStateCoupon(
    @SerializedName("code") String code,
    @SerializedName("kind") String kind,
    @SerializedName("percentage") Double percentage,
    @SerializedName("amount_off") Money amountOff,
    @SerializedName("cycles_total") Long cyclesTotal,
    @SerializedName("cycles_remaining") Long cyclesRemaining) {}
