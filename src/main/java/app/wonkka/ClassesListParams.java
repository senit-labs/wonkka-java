// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code classes().list}: List classes. */
public final class ClassesListParams implements CursorParams<ClassesListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String status;
  private String startsAfter;
  private String startsBefore;

  public ClassesListParams() {}

  public ClassesListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public ClassesListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public ClassesListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /** One of {@code scheduled}, {@code canceled}. */
  public ClassesListParams status(String status) {
    this.status = status;
    return this;
  }

  public ClassesListParams startsAfter(String startsAfter) {
    this.startsAfter = startsAfter;
    return this;
  }

  public ClassesListParams startsBefore(String startsBefore) {
    this.startsBefore = startsBefore;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("status", status);
    query.put("starts_after", startsAfter);
    query.put("starts_before", startsBefore);
    return query;
  }
}
