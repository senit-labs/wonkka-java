// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code payments().listDisputes}: List disputes. */
public final class PaymentsListDisputesParams implements CursorParams<PaymentsListDisputesParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String paymentId;
  private String status;

  public PaymentsListDisputesParams() {}

  public PaymentsListDisputesParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public PaymentsListDisputesParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public PaymentsListDisputesParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public PaymentsListDisputesParams paymentId(String paymentId) {
    this.paymentId = paymentId;
    return this;
  }

  /** One of {@code open}, {@code won}, {@code lost}. */
  public PaymentsListDisputesParams status(String status) {
    this.status = status;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("payment_id", paymentId);
    query.put("status", status);
    return query;
  }
}
