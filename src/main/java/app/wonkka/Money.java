// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * An amount of money.
 *
 * @param amount The amount in the currency's minor unit, as an integer: 140000 is 1,400.00.
 * @param currency ISO 4217 currency code.
 */
public record Money(
    @SerializedName("amount") long amount,
    @SerializedName("currency") String currency) {}
