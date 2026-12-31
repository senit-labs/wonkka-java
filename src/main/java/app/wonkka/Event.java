// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/**
 * Something that changed in the workspace.
 *
 * @param object Always {@code event}.
 * @param type One of {@code order.created}, {@code order.updated}, {@code order.overdue}, {@code
 *     order_intake.updated}, {@code product.created}, {@code product.updated}, {@code
 *     product.deleted}, {@code product.stock_changed}, {@code table_bill.opened}, {@code
 *     table_bill.updated}, {@code table_bill.closed}, {@code table_reservation.created}, {@code
 *     table_reservation.updated}, {@code booking.created}, {@code booking.updated}, {@code
 *     class_session.created}, {@code class_session.updated}, {@code enrollment.created}, {@code
 *     enrollment.updated}, {@code enrollment.waitlist_offered}, {@code membership.created}, {@code
 *     membership.updated}, {@code membership.payment_due}, {@code membership.payment_paid}, {@code
 *     membership.expired}, {@code membership.plan_change_requested}, {@code
 *     membership.renewal_requested}, {@code check_in.created}, {@code work_order.created}, {@code
 *     work_order.updated}, {@code asset.created}, {@code asset.updated}, {@code service.created},
 *     {@code service.updated}, {@code professional.created}, {@code professional.updated}, {@code
 *     block.created}, {@code block.deleted}, {@code customer.created}, {@code customer.updated},
 *     {@code record.completed}, {@code conversation.handoff_requested}, {@code
 *     conversation.resolved}, {@code message.received}, {@code survey.responded}, {@code
 *     payment.created}, {@code payment.paid}, {@code payment.failed}, {@code payment.expired},
 *     {@code payment.canceled}, {@code payment.refunded}, {@code payment.review_required}, {@code
 *     payment.disputed}, {@code invoice.issued}, {@code credit_note.issued}.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param data What the event is about as it is now, told apart by its {@code object}: an order, a
 *     location's order settings, a product, a booking, a service, a professional, a block, a class
 *     session, an enrollment, a membership, a check-in, a customer, a customer record, a
 *     conversation, a message, a survey response, a payment, an invoice, a work order, an asset, a
 *     table bill or a table reservation (a credit note is an invoice with {@code kind:
 *     credit_note}). Null when it no longer exists, except a removed block, which is sent as it
 *     was, and a deleted product, which is sent as its {@code id} with {@code deleted: true}.
 */
public record Event(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("type") String type,
    @SerializedName("created_at") String createdAt,
    @SerializedName("data") JsonElement data) {}
