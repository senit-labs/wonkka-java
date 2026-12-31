// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A new webhook endpoint, with its signing secret.
 *
 * @param object Always {@code webhook_endpoint}.
 * @param events The event types it hears about. Empty, for an endpoint made in the panel, is every
 *     event except {@code message.received} and {@code record.completed}. One of {@code
 *     order.created}, {@code order.updated}, {@code order.overdue}, {@code order_intake.updated},
 *     {@code product.created}, {@code product.updated}, {@code product.deleted}, {@code
 *     product.stock_changed}, {@code table_bill.opened}, {@code table_bill.updated}, {@code
 *     table_bill.closed}, {@code table_reservation.created}, {@code table_reservation.updated},
 *     {@code booking.created}, {@code booking.updated}, {@code class_session.created}, {@code
 *     class_session.updated}, {@code enrollment.created}, {@code enrollment.updated}, {@code
 *     enrollment.waitlist_offered}, {@code membership.created}, {@code membership.updated}, {@code
 *     membership.payment_due}, {@code membership.payment_paid}, {@code membership.expired}, {@code
 *     membership.plan_change_requested}, {@code membership.renewal_requested}, {@code
 *     check_in.created}, {@code work_order.created}, {@code work_order.updated}, {@code
 *     asset.created}, {@code asset.updated}, {@code service.created}, {@code service.updated},
 *     {@code professional.created}, {@code professional.updated}, {@code block.created}, {@code
 *     block.deleted}, {@code customer.created}, {@code customer.updated}, {@code record.completed},
 *     {@code conversation.handoff_requested}, {@code conversation.resolved}, {@code
 *     message.received}, {@code survey.responded}, {@code payment.created}, {@code payment.paid},
 *     {@code payment.failed}, {@code payment.expired}, {@code payment.canceled}, {@code
 *     payment.refunded}, {@code payment.review_required}, {@code payment.disputed}, {@code
 *     invoice.issued}, {@code credit_note.issued}.
 * @param locationId The location it is held to when a key held to one location made it: it then
 *     hears only that location's events and workspace-level ones. Null: every location.
 * @param status {@code active} receives events; {@code failing} did not answer the last ones and is
 *     still tried; {@code disabled} receives nothing, switched off by you or after failing for
 *     days. One of {@code active}, {@code failing}, {@code disabled}.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param secret What signs every event sent to the endpoint. It is shown this once: keep it to
 *     check each signature.
 */
public record WebhookEndpointCreated(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("name") String name,
    @SerializedName("url") String url,
    @SerializedName("events") List<String> events,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("last_delivered_at") String lastDeliveredAt,
    @SerializedName("failing_since") String failingSince,
    @SerializedName("created_at") String createdAt,
    @SerializedName("secret") String secret) {}
