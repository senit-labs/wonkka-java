// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Where its quote stands.
 *
 * @param status {@code draft} before a quote is sent; then {@code sent}, {@code partial} while some
 *     items wait for an answer, and {@code answered}. One of {@code draft}, {@code sent}, {@code
 *     partial}, {@code answered}.
 * @param revision How many quotes were sent. 0 before the first.
 */
public record WorkOrderQuote(
    @SerializedName("status") String status,
    @SerializedName("revision") long revision,
    @SerializedName("sent_at") String sentAt,
    @SerializedName("answered_at") String answeredAt) {}
