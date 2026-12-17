// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param id Send it as {@code answer_id} when creating an order.
 * @param externalId Your own id for the answer, unique in its option.
 * @param surcharge What it adds to the price of each unit that takes it.
 * @param addsProductId A product of the catalog the answer adds to the order, one per unit that
 *     takes it, at that product's price.
 * @param default_ Taken when the order does not answer the option.
 * @param available False while it ran out: an order cannot take it until the business turns it back
 *     on.
 * @param group The section the answer is listed under, such as a family of flavors.
 */
public record ProductOptionAnswersItem(
    @SerializedName("id") String id,
    @SerializedName("external_id") String externalId,
    @SerializedName("label") String label,
    @SerializedName("surcharge") Money surcharge,
    @SerializedName("adds_product_id") String addsProductId,
    @SerializedName("default") boolean default_,
    @SerializedName("available") boolean available,
    @SerializedName("group") String group) {}
