// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A chargeback: a customer contested a card payment with their bank. It is answered in the
 * provider's own dashboard; the payment keeps its history.
 *
 * @param object Always {@code dispute}.
 * @param status {@code open} waits for the bank's decision; {@code won} gave the money back to the
 *     business; {@code lost} kept it with the customer. One of {@code open}, {@code won}, {@code
 *     lost}.
 * @param amount What the customer contested.
 * @param reason Why, as the provider reports it.
 * @param evidenceDueAt Until when the business can send its evidence, in the provider's own
 *     dashboard. Null when the provider set no deadline.
 * @param openedAt When the provider reported the chargeback.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Dispute(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("payment_id") String paymentId,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("amount") Money amount,
    @SerializedName("reason") String reason,
    @SerializedName("evidence_due_at") String evidenceDueAt,
    @SerializedName("opened_at") String openedAt,
    @SerializedName("resolved_at") String resolvedAt,
    @SerializedName("updated_at") String updatedAt) {}
