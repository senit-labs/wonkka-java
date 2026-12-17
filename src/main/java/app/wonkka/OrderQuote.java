// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * What an order would cost, without placing it.
 *
 * @param object Always {@code order_quote}.
 * @param items The lines the order would have. A product an answer adds is a line of its own, and a
 *     line whose units answer differently is split.
 * @param discountCode The discount code it is priced with, when it applies.
 * @param discountCodeSetAside A valid code that was sent and not used, because the promotions save
 *     the customer more.
 * @param paymentMethod The way of paying it is priced for. One of {@code online}, {@code
 *     online_transfer}, {@code bank_transfer}, {@code cash}.
 * @param paymentRequired Whether the order has to be paid before it is prepared: it would be
 *     created as {@code pending_payment}.
 * @param blockedBy Why {@code POST /orders} would refuse this order as it was sent, though it has a
 *     price. Empty when it would be taken, and always empty when it was sent with {@code
 *     override_rules}.
 * @param delivery The delivery's terms, for an order that goes to an address. Null for a pickup.
 */
public record OrderQuote(
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("fulfillment") OrderQuoteFulfillment fulfillment,
    @SerializedName("items") List<OrderQuoteItemsItem> items,
    @SerializedName("subtotal") Money subtotal,
    @SerializedName("discount") Money discount,
    @SerializedName("discount_code") String discountCode,
    @SerializedName("discount_code_set_aside") String discountCodeSetAside,
    @SerializedName("promotions") List<OrderQuotePromotionsItem> promotions,
    @SerializedName("delivery_fee") Money deliveryFee,
    @SerializedName("total") Money total,
    @SerializedName("payment_method") String paymentMethod,
    @SerializedName("payment_required") boolean paymentRequired,
    @SerializedName("blocked_by") List<OrderQuoteBlockedByItem> blockedBy,
    @SerializedName("delivery") OrderQuoteDelivery delivery) {}
