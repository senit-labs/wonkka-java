// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param status {@code reserved} is held by a purchase waiting for its payment; {@code voided} was
 *     taken back by the business. One of {@code available}, {@code reserved}, {@code redeemed},
 *     {@code expired}, {@code voided}.
 */
public record CustomerLoyaltyCardsItemRewardsItem(
    @SerializedName("code") String code,
    @SerializedName("status") String status,
    @SerializedName("expires_at") String expiresAt) {}
