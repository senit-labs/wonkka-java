// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param externalId Your code for the product, as it is now.
 * @param parentItemId The item whose answer added this product to the order. Null for a product the
 *     customer ordered.
 * @param name The product's name when the order was placed.
 * @param listUnitPrice What a unit costs for the way the order is paid, before any discount.
 * @param discount What a promotion or the discount code took off the line. {@code total} already
 *     has it taken off.
 * @param answers What the line answered to the product's options. A product an answer added is an
 *     item of its own.
 * @param components What a bundle delivers: the products inside it, which carry no price of their
 *     own. Empty for any other product.
 */
public record OrderItemsItem(
    @SerializedName("id") String id,
    @SerializedName("product_id") String productId,
    @SerializedName("external_id") String externalId,
    @SerializedName("parent_item_id") String parentItemId,
    @SerializedName("name") String name,
    @SerializedName("quantity") long quantity,
    @SerializedName("list_unit_price") Money listUnitPrice,
    @SerializedName("unit_price") Money unitPrice,
    @SerializedName("discount") Money discount,
    @SerializedName("total") Money total,
    @SerializedName("notes") String notes,
    @SerializedName("answers") List<OrderItemsItemAnswersItem> answers,
    @SerializedName("components") List<OrderItemsItemComponentsItem> components) {}
