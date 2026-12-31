// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code diningRoom().listTableReservations}: List table reservations. */
public final class DiningRoomListTableReservationsParams implements CursorParams<DiningRoomListTableReservationsParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String status;
  private String startsAfter;
  private String startsBefore;
  private String customerId;

  public DiningRoomListTableReservationsParams() {}

  public DiningRoomListTableReservationsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public DiningRoomListTableReservationsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public DiningRoomListTableReservationsParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /**
   * One of {@code awaiting_deposit}, {@code confirmed}, {@code seated}, {@code no_show}, {@code
   * canceled}.
   */
  public DiningRoomListTableReservationsParams status(String status) {
    this.status = status;
    return this;
  }

  public DiningRoomListTableReservationsParams startsAfter(String startsAfter) {
    this.startsAfter = startsAfter;
    return this;
  }

  public DiningRoomListTableReservationsParams startsBefore(String startsBefore) {
    this.startsBefore = startsBefore;
    return this;
  }

  public DiningRoomListTableReservationsParams customerId(String customerId) {
    this.customerId = customerId;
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
    query.put("customer_id", customerId);
    return query;
  }
}
