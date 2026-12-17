// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param kind One of {@code in}, {@code out}.
 * @param createdAt A moment in UTC, in ISO 8601.
 */
public record CashShiftDetailMovementsItem(
    @SerializedName("id") String id,
    @SerializedName("kind") String kind,
    @SerializedName("amount") Money amount,
    @SerializedName("reason") String reason,
    @SerializedName("created_at") String createdAt) {}
