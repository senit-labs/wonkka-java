// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code access().listCheckIns}: List check-ins. */
public final class AccessListCheckInsParams implements CursorParams<AccessListCheckInsParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String customerId;
  private String checkedInAfter;
  private String checkedInBefore;

  public AccessListCheckInsParams() {}

  public AccessListCheckInsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public AccessListCheckInsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public AccessListCheckInsParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public AccessListCheckInsParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  public AccessListCheckInsParams checkedInAfter(String checkedInAfter) {
    this.checkedInAfter = checkedInAfter;
    return this;
  }

  public AccessListCheckInsParams checkedInBefore(String checkedInBefore) {
    this.checkedInBefore = checkedInBefore;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("customer_id", customerId);
    query.put("checked_in_after", checkedInAfter);
    query.put("checked_in_before", checkedInBefore);
    return query;
  }
}
