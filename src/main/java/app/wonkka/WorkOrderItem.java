// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A part or labour line.
 *
 * @param kind A {@code part} is a product; {@code labour} is a service. One of {@code part}, {@code
 *     labour}.
 * @param productId The product or service of the catalog it is, when it is one. A part that counts
 *     stock leaves it when the work order is delivered.
 * @param decision The customer's answer. Only {@code approved} items are charged; one changed after
 *     its quote went out is {@code pending} again. One of {@code pending}, {@code approved}, {@code
 *     declined}.
 * @param decidedBy Who answered: the customer on WhatsApp, or the team for them. One of {@code
 *     customer}, {@code team}.
 * @param quoteRevision The quote it was sent in. Null until it is.
 */
public record WorkOrderItem(
    @SerializedName("id") String id,
    @SerializedName("kind") String kind,
    @SerializedName("product_id") String productId,
    @SerializedName("name") String name,
    @SerializedName("quantity") long quantity,
    @SerializedName("unit_price") Money unitPrice,
    @SerializedName("total") Money total,
    @SerializedName("decision") String decision,
    @SerializedName("decided_by") String decidedBy,
    @SerializedName("decided_at") String decidedAt,
    @SerializedName("quote_revision") Long quoteRevision) {}
