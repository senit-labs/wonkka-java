// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param methodType How the provider says it was paid, in its own words: a card, or the bank
 *     transfer of the country.
 * @param card The card it was paid with. Null otherwise.
 * @param installments How many installments the payer chose.
 */
public record PaymentProviderDetails(
    @SerializedName("method_type") String methodType,
    @SerializedName("card") PaymentProviderDetailsCard card,
    @SerializedName("installments") Long installments) {}
