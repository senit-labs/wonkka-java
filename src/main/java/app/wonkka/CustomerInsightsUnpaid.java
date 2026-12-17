// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param count How many past operations are still owed.
 */
public record CustomerInsightsUnpaid(
    @SerializedName("count") long count,
    @SerializedName("total") Money total) {}
