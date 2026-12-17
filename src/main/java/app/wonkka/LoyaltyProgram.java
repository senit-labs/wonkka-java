// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param object Always {@code loyalty_program}.
 * @param status {@code paused} keeps the rewards already earned but counts no new visits. Archived
 *     cards are not listed. One of {@code active}, {@code paused}.
 * @param stampsRequired Visits that fill the card and earn its reward.
 * @param reward What a full card gives, as a personal code.
 * @param rewardsAvailable Rewards earned and not used yet.
 */
public record LoyaltyProgram(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("name") String name,
    @SerializedName("status") String status,
    @SerializedName("stamps_required") long stampsRequired,
    @SerializedName("reward") LoyaltyProgramReward reward,
    @SerializedName("customers_with_stamps") long customersWithStamps,
    @SerializedName("rewards_available") long rewardsAvailable,
    @SerializedName("rewards_redeemed") long rewardsRedeemed) {}
