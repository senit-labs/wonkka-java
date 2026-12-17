// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * One change of a product's count, said by difference.
 *
 * @param object Always {@code stock_adjustment}.
 * @param externalId Your own id for the adjustment, when you sent one.
 * @param delta Units that came in (positive) or went out (negative).
 * @param stock The product's count right after it.
 * @param reason One of {@code received}, {@code sold_elsewhere}, {@code damaged}, {@code
 *     correction}, {@code count}.
 * @param source Who made it: an API key, or someone of the team from the panel. One of {@code api},
 *     {@code panel}.
 * @param createdAt A moment in UTC, in ISO 8601.
 */
public record StockAdjustment(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("product_id") String productId,
    @SerializedName("location_id") String locationId,
    @SerializedName("external_id") String externalId,
    @SerializedName("delta") long delta,
    @SerializedName("stock") long stock,
    @SerializedName("reason") String reason,
    @SerializedName("note") String note,
    @SerializedName("source") String source,
    @SerializedName("created_at") String createdAt) {}
