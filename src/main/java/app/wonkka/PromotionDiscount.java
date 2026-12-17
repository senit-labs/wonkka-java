// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * What it does to each unit it applies to.
 *
 * @param type {@code percentage} takes a share off each unit, {@code fixed} an amount off each
 *     unit, and {@code price} sets what each unit costs. One of {@code percentage}, {@code fixed},
 *     {@code price}.
 * @param percent The share taken off, for {@code percentage}: 10 is 10%.
 * @param amount The amount off each unit for {@code fixed}, or the unit's price for {@code price}.
 */
public record PromotionDiscount(
    @SerializedName("type") String type,
    @SerializedName("percent") Double percent,
    @SerializedName("amount") Money amount) {}
