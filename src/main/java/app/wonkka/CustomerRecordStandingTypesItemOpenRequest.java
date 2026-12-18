// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param expiresAt A moment in UTC, in ISO 8601.
 */
public record CustomerRecordStandingTypesItemOpenRequest(
    @SerializedName("id") String id,
    @SerializedName("created_at") String createdAt,
    @SerializedName("expires_at") String expiresAt) {}
