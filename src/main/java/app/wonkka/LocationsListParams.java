// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code locations().list}: List locations. */
public final class LocationsListParams implements CursorParams<LocationsListParams> {
  private Long limit;
  private String cursor;

  public LocationsListParams() {}

  public LocationsListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public LocationsListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    return query;
  }
}
