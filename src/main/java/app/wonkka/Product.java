// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Something the business sells.
 *
 * @param object Always {@code product}.
 * @param externalId Your own code for the product (its SKU). Unique in the location. Use it to
 *     address the product as {@code ext:&lt;external_id&gt;}.
 * @param alternateNames Other names customers use for it; the WhatsApp assistant understands them
 *     and its search finds it by them. Up to 8, 40 characters each.
 * @param imageUrl A public link to the product's photo, as customers get it on WhatsApp. It changes
 *     when the photo does. Null when it has none.
 * @param kind {@code item} is sold as is. {@code family} groups variants and is never sold itself.
 *     {@code bundle} is sold at its own price and delivers other products. One of {@code item},
 *     {@code family}, {@code bundle}.
 * @param parentId The family this product is a variant of, if any.
 * @param variantLabel What tells this variant apart inside its family.
 * @param price The list price. Null when the product has no price yet.
 * @param stock Units on hand. Null when the product is not counted, or is sold by date.
 * @param available Units an order can still take: {@code stock} less what the orders being paid,
 *     prepared or already delivered hold. For a bundle, what its own count and its components'
 *     leave. Null when nothing limits it.
 * @param paymentPrices What the product costs paid a certain way, where that differs from {@code
 *     price}. Empty when it costs the same however it is paid.
 * @param scheduledPrice The next list price the business scheduled, which an order for that day or
 *     later already pays. Null when none is scheduled.
 * @param components What one unit of a bundle delivers. Empty for any other product.
 * @param category The catalog category it is listed under.
 * @param soldOut Set while the business marked it as run out, whatever its {@code stock} says:
 *     {@code available} is 0 meanwhile. Null when it is not. One that comes back by itself sends no
 *     event.
 * @param active Whether customers can be offered the product.
 * @param featured Whether the business recommends it first.
 * @param foodLabels For food: who it suits, such as {@code gluten_free}, and the allergens it
 *     contains, such as {@code contains_milk}. Empty means the business has not said, never that it
 *     contains none. One of {@code gluten_free}, {@code vegan}, {@code vegetarian}, {@code
 *     lactose_free}, {@code contains_gluten}, {@code contains_milk}, {@code contains_egg}, {@code
 *     contains_fish}, {@code contains_shellfish}, {@code contains_peanuts}, {@code contains_nuts},
 *     {@code contains_soy}, {@code contains_sesame}, {@code contains_sulphites}.
 * @param options What the business asks about each unit ordered, such as its scent or whether the
 *     customer brings a container. Send the answers picked in the order's {@code items[].answers}.
 *     Empty when it asks nothing.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Product(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("external_id") String externalId,
    @SerializedName("name") String name,
    @SerializedName("alternate_names") List<String> alternateNames,
    @SerializedName("description") String description,
    @SerializedName("image_url") String imageUrl,
    @SerializedName("kind") String kind,
    @SerializedName("parent_id") String parentId,
    @SerializedName("variant_label") String variantLabel,
    @SerializedName("price") Money price,
    @SerializedName("stock") Long stock,
    @SerializedName("available") Long available,
    @SerializedName("payment_prices") List<ProductPaymentPricesItem> paymentPrices,
    @SerializedName("scheduled_price") ProductScheduledPrice scheduledPrice,
    @SerializedName("components") List<ProductComponentsItem> components,
    @SerializedName("category") ProductCategory category,
    @SerializedName("sold_out") ProductSoldOut soldOut,
    @SerializedName("active") boolean active,
    @SerializedName("featured") boolean featured,
    @SerializedName("food_labels") List<String> foodLabels,
    @SerializedName("options") List<ProductOption> options,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
