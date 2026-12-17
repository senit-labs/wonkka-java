// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code orders().list}: List orders. */
public final class OrdersListParams implements CursorParams<OrdersListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String status;
  private String createdAfter;
  private String createdBefore;
  private String updatedAfter;
  private String customerId;
  private String externalId;

  public OrdersListParams() {}

  public OrdersListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public OrdersListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public OrdersListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /**
   * One of {@code pending_payment}, {@code confirmed}, {@code completed}, {@code canceled}, {@code
   * expired}.
   */
  public OrdersListParams status(String status) {
    this.status = status;
    return this;
  }

  public OrdersListParams createdAfter(String createdAfter) {
    this.createdAfter = createdAfter;
    return this;
  }

  public OrdersListParams createdBefore(String createdBefore) {
    this.createdBefore = createdBefore;
    return this;
  }

  public OrdersListParams updatedAfter(String updatedAfter) {
    this.updatedAfter = updatedAfter;
    return this;
  }

  public OrdersListParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  public OrdersListParams externalId(String externalId) {
    this.externalId = externalId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("status", status);
    query.put("created_after", createdAfter);
    query.put("created_before", createdBefore);
    query.put("updated_after", updatedAfter);
    query.put("customer_id", customerId);
    query.put("external_id", externalId);
    return query;
  }
}
