// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code enrollments().list}: List enrollments. */
public final class EnrollmentsListParams implements CursorParams<EnrollmentsListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String classSessionId;
  private String status;
  private String customerId;
  private String startsAfter;
  private String startsBefore;

  public EnrollmentsListParams() {}

  public EnrollmentsListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public EnrollmentsListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public EnrollmentsListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public EnrollmentsListParams classSessionId(String classSessionId) {
    this.classSessionId = classSessionId;
    return this;
  }

  /** One of {@code enrolled}, {@code waitlisted}, {@code canceled}. */
  public EnrollmentsListParams status(String status) {
    this.status = status;
    return this;
  }

  public EnrollmentsListParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  public EnrollmentsListParams startsAfter(String startsAfter) {
    this.startsAfter = startsAfter;
    return this;
  }

  public EnrollmentsListParams startsBefore(String startsBefore) {
    this.startsBefore = startsBefore;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("class_session_id", classSessionId);
    query.put("status", status);
    query.put("customer_id", customerId);
    query.put("starts_after", startsAfter);
    query.put("starts_before", startsBefore);
    return query;
  }
}
