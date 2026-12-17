// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code customers().retrieveInsights}: Retrieve a customer's insights. */
public final class CustomersRetrieveInsightsParams {
  private String locationId;

  public CustomersRetrieveInsightsParams() {}

  public CustomersRetrieveInsightsParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("location_id", locationId);
    return query;
  }
}
