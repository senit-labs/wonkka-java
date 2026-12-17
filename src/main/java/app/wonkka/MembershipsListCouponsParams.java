// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code memberships().listCoupons}: List membership coupons. */
public final class MembershipsListCouponsParams implements CursorParams<MembershipsListCouponsParams> {
  private Long limit;
  private String cursor;
  private String locationId;

  public MembershipsListCouponsParams() {}

  public MembershipsListCouponsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public MembershipsListCouponsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public MembershipsListCouponsParams locationId(String locationId) {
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
