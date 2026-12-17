// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param rewards Its rewards: each is a personal discount code, good at any checkout that takes a
 *     code ({@code discount_code} when quoting or creating an order).
 */
public record CustomerLoyaltyCardsItem(
    @SerializedName("program_id") String programId,
    @SerializedName("program_name") String programName,
    @SerializedName("stamps") long stamps,
    @SerializedName("stamps_required") long stampsRequired,
    @SerializedName("rewards") List<CustomerLoyaltyCardsItemRewardsItem> rewards) {}
