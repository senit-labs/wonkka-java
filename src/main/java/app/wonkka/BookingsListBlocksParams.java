// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code bookings().listBlocks}: List blocks. */
public final class BookingsListBlocksParams implements CursorParams<BookingsListBlocksParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String endsAfter;
  private String startsBefore;
  private String professionalId;
  private String resourceId;

  public BookingsListBlocksParams() {}

  public BookingsListBlocksParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public BookingsListBlocksParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public BookingsListBlocksParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public BookingsListBlocksParams endsAfter(String endsAfter) {
    this.endsAfter = endsAfter;
    return this;
  }

  public BookingsListBlocksParams startsBefore(String startsBefore) {
    this.startsBefore = startsBefore;
    return this;
  }

  public BookingsListBlocksParams professionalId(String professionalId) {
    this.professionalId = professionalId;
    return this;
  }

  public BookingsListBlocksParams resourceId(String resourceId) {
    this.resourceId = resourceId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("ends_after", endsAfter);
    query.put("starts_before", startsBefore);
    query.put("professional_id", professionalId);
    query.put("resource_id", resourceId);
    return query;
  }
}
