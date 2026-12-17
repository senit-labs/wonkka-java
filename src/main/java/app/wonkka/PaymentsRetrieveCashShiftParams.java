// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code payments().retrieveCashShift}: Retrieve a till shift. */
public final class PaymentsRetrieveCashShiftParams {
  private String locationId;

  public PaymentsRetrieveCashShiftParams() {}

  public PaymentsRetrieveCashShiftParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("location_id", locationId);
    return query;
  }
}
