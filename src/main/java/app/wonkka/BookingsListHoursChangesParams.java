// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code bookings().listHoursChanges}: List hours changes. */
public final class BookingsListHoursChangesParams implements CursorParams<BookingsListHoursChangesParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String professionalId;

  public BookingsListHoursChangesParams() {}

  public BookingsListHoursChangesParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public BookingsListHoursChangesParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public BookingsListHoursChangesParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public BookingsListHoursChangesParams professionalId(String professionalId) {
    this.professionalId = professionalId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("professional_id", professionalId);
    return query;
  }
}
