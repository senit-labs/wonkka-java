// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param currency The currency the business is settled in. Every amount here is in it.
 * @param gross What the payment was worth before the provider's fees.
 * @param fees What the provider kept.
 * @param net What reaches the business. Null while the provider is still working it out.
 * @param netAfterRefunds The net once refunds and chargebacks took theirs.
 * @param availableOn The day the provider estimates the money can be withdrawn, as {@code
 *     YYYY-MM-DD}.
 */
public record PaymentSettlement(
    @SerializedName("currency") String currency,
    @SerializedName("gross") Money gross,
    @SerializedName("fees") Money fees,
    @SerializedName("net") Money net,
    @SerializedName("net_after_refunds") Money netAfterRefunds,
    @SerializedName("available_on") String availableOn) {}
