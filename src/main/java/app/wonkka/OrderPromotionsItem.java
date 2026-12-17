// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param name As the promotion read when the order was priced.
 * @param amount What it took off the order.
 */
public record OrderPromotionsItem(
    @SerializedName("id") String id,
    @SerializedName("name") String name,
    @SerializedName("amount") Money amount) {}
