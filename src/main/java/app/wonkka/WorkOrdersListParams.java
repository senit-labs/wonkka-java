// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code workOrders().list}: List work orders. */
public final class WorkOrdersListParams implements CursorParams<WorkOrdersListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String customerId;
  private String assetId;
  private String stageId;
  private String status;
  private String updatedAfter;

  public WorkOrdersListParams() {}

  public WorkOrdersListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public WorkOrdersListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public WorkOrdersListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public WorkOrdersListParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  public WorkOrdersListParams assetId(String assetId) {
    this.assetId = assetId;
    return this;
  }

  public WorkOrdersListParams stageId(String stageId) {
    this.stageId = stageId;
    return this;
  }

  /** One of {@code open}, {@code delivered}, {@code canceled}. */
  public WorkOrdersListParams status(String status) {
    this.status = status;
    return this;
  }

  public WorkOrdersListParams updatedAfter(String updatedAfter) {
    this.updatedAfter = updatedAfter;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("customer_id", customerId);
    query.put("asset_id", assetId);
    query.put("stage_id", stageId);
    query.put("status", status);
    query.put("updated_after", updatedAfter);
    return query;
  }
}
