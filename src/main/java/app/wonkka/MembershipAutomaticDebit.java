// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param status {@code active}: Mercado Pago charges every period by itself. {@code retrying}: the
 *     period's charge was refused and Mercado Pago tries again. {@code failed}: it ran out of
 *     tries, so that period went out as a payment link; the next one is charged as usual. One of
 *     {@code active}, {@code retrying}, {@code failed}.
 * @param nextChargeAt When Mercado Pago charges next.
 */
public record MembershipAutomaticDebit(
    @SerializedName("status") String status,
    @SerializedName("next_charge_at") String nextChargeAt) {}
