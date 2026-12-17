// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param type One of {@code percentage}, {@code fixed}.
 * @param percent The share taken off, for {@code percentage}: 10 is 10%.
 * @param amount The amount taken off the order, for {@code fixed}.
 */
public record DiscountCodeDiscount(
    @SerializedName("type") String type,
    @SerializedName("percent") Double percent,
    @SerializedName("amount") Money amount) {}
