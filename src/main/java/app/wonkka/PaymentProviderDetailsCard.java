// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param lastFour The last four digits, never more of the card.
 */
public record PaymentProviderDetailsCard(
    @SerializedName("brand") String brand,
    @SerializedName("last_four") String lastFour) {}
