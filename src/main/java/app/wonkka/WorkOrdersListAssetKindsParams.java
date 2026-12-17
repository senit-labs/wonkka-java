// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code workOrders().listAssetKinds}: List asset kinds. */
public final class WorkOrdersListAssetKindsParams {
  private String locationId;

  public WorkOrdersListAssetKindsParams() {}

  public WorkOrdersListAssetKindsParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("location_id", locationId);
    return query;
  }
}
