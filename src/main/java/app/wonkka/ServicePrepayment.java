// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * What the business asks ahead to hold a time of this service.
 *
 * @param requirement What a booking must pay ahead: nothing, a deposit, or the full price. One of
 *     {@code none}, {@code deposit}, {@code full}.
 * @param deposit The deposit at the service's price, when {@code requirement} is {@code deposit}.
 */
public record ServicePrepayment(
    @SerializedName("requirement") String requirement,
    @SerializedName("deposit") Money deposit) {}
