// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A discount the business gives without a code. Each line takes the one promotion that saves the
 * most; promotions never add up with each other or with a discount code.
 *
 * @param object Always {@code promotion}.
 * @param status {@code active} applies to orders; {@code inactive} is switched off. One of {@code
 *     active}, {@code inactive}.
 * @param discount What it does to each unit it applies to.
 * @param appliesToAll Whether it applies to every product; otherwise only to {@code product_ids}
 *     and {@code category_ids}.
 * @param excludedProductIds Products inside what it targets that never take it; they still count
 *     toward its minimums.
 * @param minQuantity Units of what it targets the order needs; 1 is any amount.
 * @param maxQuantity Units past which it stops; null is no limit.
 * @param minSubtotal What the products it targets must add up to; 0 is any amount.
 * @param paymentMethods The ways of paying it runs for. Empty is any. One of {@code online}, {@code
 *     online_transfer}, {@code bank_transfer}, {@code cash}.
 * @param weekdays The days it runs on in the location's week, 0 being Sunday.
 * @param hours The hours it runs at on those days, on the location's clock; null is all day. Hours
 *     that end at or before they start go on past midnight.
 * @param exclusive When it applies, no other promotion runs on the same order.
 */
public record Promotion(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("name") String name,
    @SerializedName("status") String status,
    @SerializedName("discount") PromotionDiscount discount,
    @SerializedName("applies_to_all") boolean appliesToAll,
    @SerializedName("product_ids") List<String> productIds,
    @SerializedName("category_ids") List<String> categoryIds,
    @SerializedName("excluded_product_ids") List<String> excludedProductIds,
    @SerializedName("excluded_category_ids") List<String> excludedCategoryIds,
    @SerializedName("min_quantity") long minQuantity,
    @SerializedName("max_quantity") Long maxQuantity,
    @SerializedName("min_subtotal") Money minSubtotal,
    @SerializedName("payment_methods") List<String> paymentMethods,
    @SerializedName("weekdays") List<Long> weekdays,
    @SerializedName("hours") PromotionHours hours,
    @SerializedName("exclusive") boolean exclusive) {}
