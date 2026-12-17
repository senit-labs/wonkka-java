// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param method One of {@code cash}, {@code bank_transfer}, {@code card}, {@code other}, {@code
 *     mercado_pago}, {@code cresium}, {@code stripe}.
 */
public record CashShiftDetailByMethodItem(
    @SerializedName("method") String method,
    @SerializedName("amount") Money amount) {}
