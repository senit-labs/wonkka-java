// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param mode One of {@code pickup}, {@code delivery}, {@code shipping}, {@code dine_in}.
 * @param scheduledFor When the order would be for; null is as soon as possible.
 */
public record OrderQuoteFulfillment(
    @SerializedName("mode") String mode,
    @SerializedName("scheduled_for") String scheduledFor) {}
