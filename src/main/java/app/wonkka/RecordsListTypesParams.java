// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code records().listTypes}: List record types. */
public final class RecordsListTypesParams implements CursorParams<RecordsListTypesParams> {
  private Long limit;
  private String cursor;
  private String locationId;

  public RecordsListTypesParams() {}

  public RecordsListTypesParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public RecordsListTypesParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public RecordsListTypesParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    return query;
  }
}
