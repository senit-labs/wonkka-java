// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Why a request failed.
 *
 * @param code A stable identifier for the error. Branch on this, never on {@code message}. One of
 *     {@code auth.missing_key}, {@code auth.invalid_key}, {@code auth.revoked_key}, {@code
 *     auth.expired_key}, {@code auth.invalid_token}, {@code auth.insufficient_scope}, {@code
 *     location.required}, {@code location.not_found}, {@code location.forbidden}, {@code
 *     product.not_found}, {@code product.cannot_delete}, {@code product.stock_not_counted}, {@code
 *     product.stock_out_of_range}, {@code product_option.rejected}, {@code
 *     advanced_catalog.required}, {@code discount_code.rejected}, {@code order.undo_expired},
 *     {@code order.cannot_reschedule}, {@code order.cannot_delay}, {@code order.not_found}, {@code
 *     booking.rejected}, {@code booking.cannot_cancel}, {@code booking.cannot_reschedule}, {@code
 *     booking.cannot_extend}, {@code booking.attendance_rejected}, {@code professional.not_found},
 *     {@code block.not_found}, {@code block.rejected}, {@code assistant_knowledge.rejected}, {@code
 *     hours_change.not_found}, {@code dining.not_enabled}, {@code table_bill.not_found}, {@code
 *     table_bill.closed}, {@code table_bill.rejected}, {@code table_bill.order_rejected}, {@code
 *     table_bill.payment_rejected}, {@code table_bill.cannot_close}, {@code
 *     table_reservation.not_found}, {@code table_reservation.rejected}, {@code
 *     table_reservation.cannot_cancel}, {@code hours_change.rejected}, {@code
 *     bookings.not_enabled}, {@code service.not_found}, {@code class.not_found}, {@code
 *     enrollment.not_found}, {@code gift_card.not_found}, {@code gift_card.rejected}, {@code
 *     membership.not_found}, {@code enrollment.rejected}, {@code enrollment.cannot_cancel}, {@code
 *     classes.not_enabled}, {@code membership.rejected}, {@code membership.cannot_cancel}, {@code
 *     work_orders.not_enabled}, {@code work_order.not_found}, {@code work_order.rejected}, {@code
 *     work_order.stale}, {@code work_order.payment_rejected}, {@code work_order_item.not_found},
 *     {@code work_order_stage.not_found}, {@code asset.not_found}, {@code asset.rejected}, {@code
 *     memberships.not_enabled}, {@code membership.cannot_pause}, {@code membership.cannot_resume},
 *     {@code membership.cannot_renew}, {@code membership.schedule_rejected}, {@code
 *     membership.benefit_rejected}, {@code class.cannot_cancel}, {@code enrollment.cannot_move},
 *     {@code enrollment.attendance_rejected}, {@code records.not_enabled}, {@code
 *     record_type.not_found}, {@code record_request.not_found}, {@code record_request.rejected},
 *     {@code access.not_enabled}, {@code access_check.not_found}, {@code check_in.rejected}, {@code
 *     booking.not_found}, {@code order.cannot_move}, {@code order.changed}, {@code order.rejected},
 *     {@code order.cannot_change}, {@code order.payment_rejected}, {@code payments.not_enabled},
 *     {@code api_key.owner_missing}, {@code webhook.invalid_url}, {@code
 *     webhook_endpoint.not_found}, {@code webhook_endpoint.limit_reached}, {@code
 *     webhook_endpoint.disabled}, {@code webhook_delivery.not_found}, {@code
 *     webhook_delivery.already_delivered}, {@code webhook_delivery.in_progress}, {@code
 *     quote.not_found}, {@code payment.not_found}, {@code payment.rejected}, {@code
 *     booking.payment_rejected}, {@code enrollment.payment_rejected}, {@code
 *     live_charge.not_found}, {@code live_charge.rejected}, {@code refund.not_found}, {@code
 *     refund.rejected}, {@code dispute.not_found}, {@code membership.coupon_rejected}, {@code
 *     invoice.not_found}, {@code customer.not_found}, {@code customer.phone_taken}, {@code
 *     customer.document_taken}, {@code customer.identity_conflict}, {@code conversation.not_found},
 *     {@code conversations.not_available}, {@code conversation.window_closed}, {@code
 *     conversation.held_by_other}, {@code conversation.send_failed}, {@code conversation.rejected},
 *     {@code commerce.not_enabled}, {@code counter.not_enabled}, {@code cash_shift.not_found},
 *     {@code option_answer.not_found}, {@code request.invalid}, {@code request.invalid_json},
 *     {@code request.unsupported_media_type}, {@code request.too_large}, {@code
 *     request.invalid_cursor}, {@code request.not_found}, {@code request.method_not_allowed},
 *     {@code idempotency.invalid_key}, {@code idempotency.key_reused}, {@code
 *     idempotency.in_progress}, {@code rate_limit.exceeded}, {@code server.error}.
 * @param message What went wrong and how to fix it, for a developer.
 * @param requestId Send this to support to have the request traced.
 * @param issues Each problem with the request, for {@code request.invalid}.
 */
public record ApiError(
    @SerializedName("code") String code,
    @SerializedName("message") String message,
    @SerializedName("request_id") String requestId,
    @SerializedName("issues") List<ErrorIssuesItem> issues) {}
