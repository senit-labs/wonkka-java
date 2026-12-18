// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code records().retrieveCustomerStanding}: Retrieve how a customer stands with their records. */
public final class RecordsRetrieveCustomerStandingParams {
  private String locationId;
  private String attendeeName;

  public RecordsRetrieveCustomerStandingParams() {}

  public RecordsRetrieveCustomerStandingParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public RecordsRetrieveCustomerStandingParams attendeeName(String attendeeName) {
    this.attendeeName = attendeeName;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("location_id", locationId);
    query.put("attendee_name", attendeeName);
    return query;
  }
}
