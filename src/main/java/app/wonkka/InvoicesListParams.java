// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code invoices().list}: List invoices. */
public final class InvoicesListParams implements CursorParams<InvoicesListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String kind;
  private String paymentId;
  private String customerId;

  public InvoicesListParams() {}

  public InvoicesListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public InvoicesListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public InvoicesListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /** One of {@code invoice}, {@code credit_note}. */
  public InvoicesListParams kind(String kind) {
    this.kind = kind;
    return this;
  }

  public InvoicesListParams paymentId(String paymentId) {
    this.paymentId = paymentId;
    return this;
  }

  public InvoicesListParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("kind", kind);
    query.put("payment_id", paymentId);
    query.put("customer_id", customerId);
    return query;
  }
}
