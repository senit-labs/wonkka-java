// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Money the team asks for in front of the buyer, which a provider collects while they wait: a QR, a
 * CVU or a card link.
 *
 * @param id The charge's payment: the same {@code id} reads it in {@code GET /payments/{id}}.
 * @param object Always {@code live_charge}.
 * @param status {@code waiting} for the buyer to pay; {@code confirming}: the provider took the
 *     money and is confirming it; {@code paid}; {@code failed}, {@code expired} and {@code
 *     canceled} collected nothing; {@code review} waits for the team (a second payment, an answer
 *     that was lost). One of {@code waiting}, {@code confirming}, {@code paid}, {@code failed},
 *     {@code expired}, {@code canceled}, {@code review}.
 * @param way One of {@code qr}, {@code cvu}, {@code card}.
 * @param pays What it charges for.
 * @param expiresAt When the provider stops offering it. Null where it has no window.
 * @param instrument What the buyer pays with. Only the answer that starts the charge carries it
 *     (and its replay with the same {@code Idempotency-Key}): keep it to show it. Null when reading
 *     the charge again.
 */
public record LiveCharge(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("way") String way,
    @SerializedName("amount") Money amount,
    @SerializedName("pays") LiveChargePays pays,
    @SerializedName("expires_at") String expiresAt,
    @SerializedName("instrument") LiveChargeInstrument instrument) {}
