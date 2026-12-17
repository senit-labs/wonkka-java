// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param listUnitPrice What a unit costs for the way the order is paid, before any discount.
 * @param discount What a promotion or the discount code takes off the line.
 */
public record OrderQuoteItemsItem(
    @SerializedName("product_id") String productId,
    @SerializedName("name") String name,
    @SerializedName("quantity") long quantity,
    @SerializedName("list_unit_price") Money listUnitPrice,
    @SerializedName("unit_price") Money unitPrice,
    @SerializedName("discount") Money discount,
    @SerializedName("total") Money total) {}
