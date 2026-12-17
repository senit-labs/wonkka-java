// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * What a full card gives, as a personal code.
 *
 * @param type {@code free_item} gives {@code units} of what it covers free; {@code percentage} and
 *     {@code fixed} take a share or an amount off. One of {@code free_item}, {@code percentage},
 *     {@code fixed}.
 */
public record LoyaltyProgramReward(
    @SerializedName("type") String type,
    @SerializedName("units") Long units,
    @SerializedName("percent") Double percent,
    @SerializedName("amount") Money amount) {}
