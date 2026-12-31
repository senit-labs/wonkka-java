// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** The query of {@code diningRoom().retrieveTableAvailability}: Retrieve the free times for a table. */
public final class DiningRoomRetrieveTableAvailabilityParams {
  private String locationId;
  private final String date;
  private final Long guests;
  private String areaId;

  public DiningRoomRetrieveTableAvailabilityParams(String date, long guests) {
    this.date = Objects.requireNonNull(date, "date");
    this.guests = guests;
  }

  public DiningRoomRetrieveTableAvailabilityParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public DiningRoomRetrieveTableAvailabilityParams areaId(String areaId) {
    this.areaId = areaId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("location_id", locationId);
    query.put("date", date);
    query.put("guests", guests);
    query.put("area_id", areaId);
    return query;
  }
}
