// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code webhooks().listDeliveries}: List an endpoint's deliveries. */
public final class WebhooksListDeliveriesParams implements CursorParams<WebhooksListDeliveriesParams> {
  private Long limit;
  private String cursor;
  private String status;

  public WebhooksListDeliveriesParams() {}

  public WebhooksListDeliveriesParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public WebhooksListDeliveriesParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  /** One of {@code pending}, {@code delivered}, {@code failed}. */
  public WebhooksListDeliveriesParams status(String status) {
    this.status = status;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("status", status);
    return query;
  }
}
