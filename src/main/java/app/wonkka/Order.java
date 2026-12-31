// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Products a customer ordered.
 *
 * @param object Always {@code order}.
 * @param reference The order's number, as the business and the customer read it.
 * @param externalId Your own id for it, when your system created it through the API.
 * @param status {@code pending_payment} waits for the customer to pay; {@code confirmed} is an
 *     order to prepare; {@code completed} was delivered; {@code canceled} and {@code expired} will
 *     not happen. One of {@code pending_payment}, {@code confirmed}, {@code completed}, {@code
 *     canceled}, {@code expired}.
 * @param discountCode The discount code the order was priced with. Null when none was used, or when
 *     promotions saved more: they never add up.
 * @param promotions The promotions behind {@code discount}. Empty when a code or nothing applied.
 * @param paid What the business collected and still keeps, online or by hand: everything collected
 *     less {@code refunded}.
 * @param refunded What was given back to the customer, of what they had paid.
 * @param balance What is still owed: {@code total} less everything collected, which is {@code paid}
 *     plus {@code refunded}, and never below 0. A refund does not reopen the debt: paid in full and
 *     then refunded in full, it reads {@code paid} 0, {@code refunded} the total and {@code
 *     balance} 0.
 * @param paymentMethod How the customer chose to pay. {@code cash} is paid when the order is picked
 *     up or delivered. One of {@code online}, {@code online_transfer}, {@code bank_transfer},
 *     {@code cash}.
 * @param source Where the order came from: WhatsApp, the panel ({@code dashboard}), the in-store
 *     counter, an import, this API or Wonkka itself. One of {@code whatsapp}, {@code dashboard},
 *     {@code counter}, {@code import}, {@code api}, {@code system}.
 * @param dining Where it is eaten, for a {@code dine_in} order. Null for any other.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 * @param acceptedAt When the business took the order to prepare it.
 * @param readyAt When it was ready to be picked up or sent.
 * @param deliveredAt When it was handed to the customer.
 * @param cancellationReason Why the business cancelled it, as the customer was told. Null for an
 *     order that is not cancelled, or that the customer cancelled.
 */
public record Order(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("reference") String reference,
    @SerializedName("external_id") String externalId,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("fulfillment") OrderFulfillment fulfillment,
    @SerializedName("customer") OrderCustomer customer,
    @SerializedName("items") List<OrderItemsItem> items,
    @SerializedName("subtotal") Money subtotal,
    @SerializedName("discount") Money discount,
    @SerializedName("discount_code") String discountCode,
    @SerializedName("promotions") List<OrderPromotionsItem> promotions,
    @SerializedName("delivery_fee") Money deliveryFee,
    @SerializedName("total") Money total,
    @SerializedName("paid") Money paid,
    @SerializedName("refunded") Money refunded,
    @SerializedName("balance") Money balance,
    @SerializedName("payment_method") String paymentMethod,
    @SerializedName("notes") String notes,
    @SerializedName("source") String source,
    @SerializedName("dining") OrderDining dining,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt,
    @SerializedName("confirmed_at") String confirmedAt,
    @SerializedName("accepted_at") String acceptedAt,
    @SerializedName("ready_at") String readyAt,
    @SerializedName("delivered_at") String deliveredAt,
    @SerializedName("canceled_at") String canceledAt,
    @SerializedName("cancellation_reason") String cancellationReason,
    @SerializedName("completed_at") String completedAt) {}
