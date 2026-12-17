// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * What a change did to an order and to what it owes.
 *
 * @param object Always {@code order_change}.
 * @param changed {@code false} when the request left the order as it was: nothing was written and
 *     nobody was told.
 * @param repriced Whether its lines or its delivery fee were priced again. A new address or new
 *     notes alone change no price.
 * @param previousTotal What the order added up to before the change.
 * @param paid What was already collected for the order.
 * @param outstanding What is still owed after the change. A higher total leaves more owed; nothing
 *     is charged by this call.
 * @param overpaid What was collected over the new total. It is not refunded by this call: the team
 *     decides and refunds it from the panel.
 * @param paymentRequest What the change did to the order's payment request. {@code none}: no
 *     request was payable. {@code unchanged}: one is, and the total did not move. {@code replaced}:
 *     the request for the previous total was called off (its link no longer works) and the order
 *     was asked for again for the new total; the customer is sent the new link. {@code failed}: the
 *     previous request was called off and the change was saved, but the new link could not be
 *     created, so the order has no payment request: ask for it again or record the payment. One of
 *     {@code none}, {@code unchanged}, {@code replaced}, {@code failed}.
 * @param checkoutUrl Where the customer pays the new request, when {@code payment_request} is
 *     {@code replaced} and it was asked for online. Null otherwise.
 * @param customerNotified Whether the customer was told of the change on WhatsApp: a message with
 *     what the order has now, its total and, when it moved, where it goes. {@code false} when
 *     nothing changed, when {@code notify_customer} was {@code false}, when the business turned
 *     that message off, when the customer has no WhatsApp the business can write to or asked not to
 *     be written to, or when their last message to the business is more than 24 hours old.
 */
public record OrderChange(
    @SerializedName("object") String object,
    @SerializedName("changed") boolean changed,
    @SerializedName("repriced") boolean repriced,
    @SerializedName("previous_total") Money previousTotal,
    @SerializedName("total") Money total,
    @SerializedName("paid") Money paid,
    @SerializedName("outstanding") Money outstanding,
    @SerializedName("overpaid") Money overpaid,
    @SerializedName("payment_request") String paymentRequest,
    @SerializedName("checkout_url") String checkoutUrl,
    @SerializedName("customer_notified") boolean customerNotified,
    @SerializedName("order") Order order) {}
