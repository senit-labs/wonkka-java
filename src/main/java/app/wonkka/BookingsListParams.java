// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code bookings().list}: List bookings. */
public final class BookingsListParams implements CursorParams<BookingsListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String status;
  private String startsAfter;
  private String startsBefore;
  private String updatedAfter;
  private String customerId;
  private String professionalId;
  private String serviceId;
  private String sort;

  public BookingsListParams() {}

  public BookingsListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public BookingsListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public BookingsListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /**
   * One of {@code pending_payment}, {@code confirmed}, {@code completed}, {@code canceled}, {@code
   * expired}.
   */
  public BookingsListParams status(String status) {
    this.status = status;
    return this;
  }

  public BookingsListParams startsAfter(String startsAfter) {
    this.startsAfter = startsAfter;
    return this;
  }

  public BookingsListParams startsBefore(String startsBefore) {
    this.startsBefore = startsBefore;
    return this;
  }

  public BookingsListParams updatedAfter(String updatedAfter) {
    this.updatedAfter = updatedAfter;
    return this;
  }

  public BookingsListParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  public BookingsListParams professionalId(String professionalId) {
    this.professionalId = professionalId;
    return this;
  }

  public BookingsListParams serviceId(String serviceId) {
    this.serviceId = serviceId;
    return this;
  }

  /** One of {@code created_at}, {@code starts_at}. */
  public BookingsListParams sort(String sort) {
    this.sort = sort;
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
    query.put("updated_after", updatedAfter);
    query.put("customer_id", customerId);
    query.put("professional_id", professionalId);
    query.put("service_id", serviceId);
    query.put("sort", sort);
    return query;
  }
}
