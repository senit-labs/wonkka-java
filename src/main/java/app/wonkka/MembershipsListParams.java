// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code memberships().list}: List memberships. */
public final class MembershipsListParams implements CursorParams<MembershipsListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String status;
  private String customerId;

  public MembershipsListParams() {}

  public MembershipsListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public MembershipsListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public MembershipsListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /** One of {@code active}, {@code past_due}, {@code paused}, {@code canceled}, {@code expired}. */
  public MembershipsListParams status(String status) {
    this.status = status;
    return this;
  }

  public MembershipsListParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("status", status);
    query.put("customer_id", customerId);
    return query;
  }
}
