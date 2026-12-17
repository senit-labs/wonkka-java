// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param quantity Units the whole line delivers of it.
 */
public record OrderItemsItemComponentsItem(
    @SerializedName("product_id") String productId,
    @SerializedName("external_id") String externalId,
    @SerializedName("name") String name,
    @SerializedName("quantity") long quantity) {}
