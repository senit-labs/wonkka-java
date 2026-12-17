// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param paymentMethod One of {@code online}, {@code online_transfer}, {@code bank_transfer},
 *     {@code cash}.
 */
public record ProductPaymentPricesItem(
    @SerializedName("payment_method") String paymentMethod,
    @SerializedName("price") Money price) {}
