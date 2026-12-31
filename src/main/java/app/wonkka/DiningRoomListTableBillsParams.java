// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code diningRoom().listTableBills}: List table bills. */
public final class DiningRoomListTableBillsParams implements CursorParams<DiningRoomListTableBillsParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String status;
  private String tableId;
  private String openedAfter;

  public DiningRoomListTableBillsParams() {}

  public DiningRoomListTableBillsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public DiningRoomListTableBillsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public DiningRoomListTableBillsParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /** One of {@code open}, {@code closed}. */
  public DiningRoomListTableBillsParams status(String status) {
    this.status = status;
    return this;
  }

  public DiningRoomListTableBillsParams tableId(String tableId) {
    this.tableId = tableId;
    return this;
  }

  public DiningRoomListTableBillsParams openedAfter(String openedAfter) {
    this.openedAfter = openedAfter;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("status", status);
    query.put("table_id", tableId);
    query.put("opened_after", openedAfter);
    return query;
  }
}
