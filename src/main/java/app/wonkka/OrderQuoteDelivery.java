// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param free Whether the order reached free delivery.
 * @param freeFrom From what amount of products it is free; null: never.
 * @param missingForFree What is still missing to reach free delivery.
 * @param minimum What the products must add up to; null: no minimum.
 * @param shortOfMinimum What is missing to that minimum; 0 when reached. Above 0 the order is not
 *     taken, by the assistant or by {@code POST /orders}, unless it is sent with {@code
 *     override_rules}.
 */
public record OrderQuoteDelivery(
    @SerializedName("free") boolean free,
    @SerializedName("free_from") Money freeFrom,
    @SerializedName("missing_for_free") Money missingForFree,
    @SerializedName("minimum") Money minimum,
    @SerializedName("short_of_minimum") Money shortOfMinimum) {}
