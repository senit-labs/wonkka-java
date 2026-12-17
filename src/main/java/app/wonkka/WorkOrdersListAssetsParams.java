// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code workOrders().listAssets}: List assets. */
public final class WorkOrdersListAssetsParams implements CursorParams<WorkOrdersListAssetsParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String customerId;
  private String kindId;
  private String updatedAfter;

  public WorkOrdersListAssetsParams() {}

  public WorkOrdersListAssetsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public WorkOrdersListAssetsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public WorkOrdersListAssetsParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public WorkOrdersListAssetsParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  public WorkOrdersListAssetsParams kindId(String kindId) {
    this.kindId = kindId;
    return this;
  }

  public WorkOrdersListAssetsParams updatedAfter(String updatedAfter) {
    this.updatedAfter = updatedAfter;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("customer_id", customerId);
    query.put("kind_id", kindId);
    query.put("updated_after", updatedAfter);
    return query;
  }
}
