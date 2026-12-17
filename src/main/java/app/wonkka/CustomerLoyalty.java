// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param object Always {@code customer_loyalty}.
 */
public record CustomerLoyalty(
    @SerializedName("object") String object,
    @SerializedName("customer_id") String customerId,
    @SerializedName("cards") List<CustomerLoyaltyCardsItem> cards) {}
