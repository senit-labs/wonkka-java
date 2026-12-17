// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Money of a payment that goes back to the customer.
 *
 * @param object Always {@code refund}.
 * @param status {@code pending} is on its way back to the customer; {@code completed} reached them;
 *     {@code failed} did not go through; {@code in_review} waits for the team: to check it with the
 *     provider. One of {@code pending}, {@code completed}, {@code failed}, {@code in_review}.
 * @param reason Why the money goes back, as the team wrote it.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Refund(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("payment_id") String paymentId,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("amount") Money amount,
    @SerializedName("reason") String reason,
    @SerializedName("requested_at") String requestedAt,
    @SerializedName("completed_at") String completedAt,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
