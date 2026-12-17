// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code orders().retrieveDeliveryOptions}: Retrieve delivery options. */
public final class OrdersRetrieveDeliveryOptionsParams {
  private String locationId;
  private String date;
  private String zoneId;

  public OrdersRetrieveDeliveryOptionsParams() {}

  public OrdersRetrieveDeliveryOptionsParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public OrdersRetrieveDeliveryOptionsParams date(String date) {
    this.date = date;
    return this;
  }

  public OrdersRetrieveDeliveryOptionsParams zoneId(String zoneId) {
    this.zoneId = zoneId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("location_id", locationId);
    query.put("date", date);
    query.put("zone_id", zoneId);
    return query;
  }
}
