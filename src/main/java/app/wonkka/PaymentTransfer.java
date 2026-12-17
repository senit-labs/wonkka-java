// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param holder Who holds the CVU, as the customer's bank shows it before they send the money.
 */
public record PaymentTransfer(
    @SerializedName("alias") String alias,
    @SerializedName("cvu") String cvu,
    @SerializedName("holder") String holder) {}
