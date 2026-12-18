// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code records().listCustomer}: List a customer's records. */
public final class RecordsListCustomerParams implements CursorParams<RecordsListCustomerParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String recordTypeId;

  public RecordsListCustomerParams() {}

  public RecordsListCustomerParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public RecordsListCustomerParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public RecordsListCustomerParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public RecordsListCustomerParams recordTypeId(String recordTypeId) {
    this.recordTypeId = recordTypeId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("record_type_id", recordTypeId);
    return query;
  }
}
