// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

public record OrderQuotePromotionsItem(
    @SerializedName("id") String id,
    @SerializedName("name") String name,
    @SerializedName("amount") Money amount) {}
