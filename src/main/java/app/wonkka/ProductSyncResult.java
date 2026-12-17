// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param id The product's id in Wonkka; null when it was skipped.
 * @param status One of {@code created}, {@code updated}, {@code skipped}.
 * @param reason Why it was skipped. {@code name_and_price_required}: the code is new and a product
 *     cannot be created without both (a family needs its name). {@code is_a_family}: the code
 *     belongs to a family, which groups variants and is not sold itself. {@code not_a_family}: it
 *     was sent as a family and the code belongs to a product. {@code advanced_catalog_required}:
 *     families, variants and bundles need the advanced catalog, which the workspace does not have.
 *     {@code parent_rejected}: no family has that {@code parent_external_id}, or another of its
 *     variants already has the label. {@code in_use}: it cannot be withdrawn while an answer of a
 *     product option adds it to orders. {@code components_rejected}: a bundle's {@code components}
 *     name a product that does not exist, a family, another bundle, a product sold by date or the
 *     bundle itself, or a product that is not a bundle yet was sent as one without them. {@code
 *     cannot_be_bundle}: the product is sold by date, or another bundle delivers it. {@code
 *     external_id_taken}: the code belongs to a service or a class of the location. One of {@code
 *     name_and_price_required}, {@code is_a_family}, {@code not_a_family}, {@code
 *     advanced_catalog_required}, {@code parent_rejected}, {@code in_use}, {@code
 *     components_rejected}, {@code cannot_be_bundle}, {@code external_id_taken}.
 * @param stockIgnored True when a {@code stock} was sent for a product sold by date, whose stock
 *     lives in each date.
 */
public record ProductSyncResult(
    @SerializedName("external_id") String externalId,
    @SerializedName("id") String id,
    @SerializedName("status") String status,
    @SerializedName("reason") String reason,
    @SerializedName("stock_ignored") boolean stockIgnored) {}
