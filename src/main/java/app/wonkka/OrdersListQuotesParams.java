// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code orders().listQuotes}: List quotes. */
public final class OrdersListQuotesParams implements CursorParams<OrdersListQuotesParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String customerId;
  private String createdAfter;

  public OrdersListQuotesParams() {}

  public OrdersListQuotesParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public OrdersListQuotesParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public OrdersListQuotesParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public OrdersListQuotesParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  public OrdersListQuotesParams createdAfter(String createdAfter) {
    this.createdAfter = createdAfter;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("customer_id", customerId);
    query.put("created_after", createdAfter);
    return query;
  }
}
