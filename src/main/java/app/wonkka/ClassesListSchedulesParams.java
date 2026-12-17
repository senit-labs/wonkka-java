// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code classes().listSchedules}: List class schedules. */
public final class ClassesListSchedulesParams implements CursorParams<ClassesListSchedulesParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String serviceId;

  public ClassesListSchedulesParams() {}

  public ClassesListSchedulesParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public ClassesListSchedulesParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public ClassesListSchedulesParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public ClassesListSchedulesParams serviceId(String serviceId) {
    this.serviceId = serviceId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("service_id", serviceId);
    return query;
  }
}
