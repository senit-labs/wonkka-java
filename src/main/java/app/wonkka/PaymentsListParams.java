// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code payments().list}: List payments. */
public final class PaymentsListParams implements CursorParams<PaymentsListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String status;
  private String method;
  private String paidAfter;
  private String paidBefore;
  private String orderId;
  private String bookingId;
  private String enrollmentId;
  private String membershipId;
  private String workOrderId;
  private String tableReservationId;
  private String customerId;

  public PaymentsListParams() {}

  public PaymentsListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public PaymentsListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public PaymentsListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /**
   * One of {@code pending}, {@code pending_review}, {@code paid}, {@code refund_processing}, {@code
   * refunded}, {@code disputed}, {@code failed}, {@code canceled}, {@code expired}.
   */
  public PaymentsListParams status(String status) {
    this.status = status;
    return this;
  }

  /** One of {@code cash}, {@code bank_transfer}, {@code card}, {@code other}. */
  public PaymentsListParams method(String method) {
    this.method = method;
    return this;
  }

  public PaymentsListParams paidAfter(String paidAfter) {
    this.paidAfter = paidAfter;
    return this;
  }

  public PaymentsListParams paidBefore(String paidBefore) {
    this.paidBefore = paidBefore;
    return this;
  }

  public PaymentsListParams orderId(String orderId) {
    this.orderId = orderId;
    return this;
  }

  public PaymentsListParams bookingId(String bookingId) {
    this.bookingId = bookingId;
    return this;
  }

  public PaymentsListParams enrollmentId(String enrollmentId) {
    this.enrollmentId = enrollmentId;
    return this;
  }

  public PaymentsListParams membershipId(String membershipId) {
    this.membershipId = membershipId;
    return this;
  }

  public PaymentsListParams workOrderId(String workOrderId) {
    this.workOrderId = workOrderId;
    return this;
  }

  public PaymentsListParams tableReservationId(String tableReservationId) {
    this.tableReservationId = tableReservationId;
    return this;
  }

  public PaymentsListParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("status", status);
    query.put("method", method);
    query.put("paid_after", paidAfter);
    query.put("paid_before", paidBefore);
    query.put("order_id", orderId);
    query.put("booking_id", bookingId);
    query.put("enrollment_id", enrollmentId);
    query.put("membership_id", membershipId);
    query.put("work_order_id", workOrderId);
    query.put("table_reservation_id", tableReservationId);
    query.put("customer_id", customerId);
    return query;
  }
}
