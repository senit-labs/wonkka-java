// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code bookings().listProfessionals}: List professionals. */
public final class BookingsListProfessionalsParams implements CursorParams<BookingsListProfessionalsParams> {
  private Long limit;
  private String cursor;
  private String locationId;

  public BookingsListProfessionalsParams() {}

  public BookingsListProfessionalsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public BookingsListProfessionalsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public BookingsListProfessionalsParams locationId(String locationId) {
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
