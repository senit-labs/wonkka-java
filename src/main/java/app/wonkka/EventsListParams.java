// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code events().list}: List events. */
public final class EventsListParams implements CursorParams<EventsListParams> {
  private Long limit;
  private String cursor;
  private String type;

  public EventsListParams() {}

  public EventsListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public EventsListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  /**
   * One of {@code order.created}, {@code order.updated}, {@code order.overdue}, {@code
   * order_intake.updated}, {@code product.created}, {@code product.updated}, {@code
   * product.deleted}, {@code product.stock_changed}, {@code table_bill.opened}, {@code
   * table_bill.updated}, {@code table_bill.closed}, {@code table_reservation.created}, {@code
   * table_reservation.updated}, {@code booking.created}, {@code booking.updated}, {@code
   * class_session.created}, {@code class_session.updated}, {@code enrollment.created}, {@code
   * enrollment.updated}, {@code enrollment.waitlist_offered}, {@code membership.created}, {@code
   * membership.updated}, {@code membership.payment_due}, {@code membership.payment_paid}, {@code
   * membership.expired}, {@code membership.plan_change_requested}, {@code
   * membership.renewal_requested}, {@code check_in.created}, {@code work_order.created}, {@code
   * work_order.updated}, {@code asset.created}, {@code asset.updated}, {@code service.created},
   * {@code service.updated}, {@code professional.created}, {@code professional.updated}, {@code
   * block.created}, {@code block.deleted}, {@code customer.created}, {@code customer.updated},
   * {@code record.completed}, {@code conversation.handoff_requested}, {@code
   * conversation.resolved}, {@code message.received}, {@code survey.responded}, {@code
   * payment.created}, {@code payment.paid}, {@code payment.failed}, {@code payment.expired}, {@code
   * payment.canceled}, {@code payment.refunded}, {@code payment.review_required}, {@code
   * payment.disputed}, {@code invoice.issued}, {@code credit_note.issued}.
   */
  public EventsListParams type(String type) {
    this.type = type;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("type", type);
    return query;
  }
}
