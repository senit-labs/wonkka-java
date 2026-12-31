// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param requestedAt A moment in UTC, in ISO 8601.
 */
public record TableBillCall(
    @SerializedName("requested_at") String requestedAt,
    @SerializedName("reason") String reason) {}
