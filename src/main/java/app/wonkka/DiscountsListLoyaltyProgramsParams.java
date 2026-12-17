// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code discounts().listLoyaltyPrograms}: List loyalty cards. */
public final class DiscountsListLoyaltyProgramsParams implements CursorParams<DiscountsListLoyaltyProgramsParams> {
  private Long limit;
  private String cursor;
  private String locationId;

  public DiscountsListLoyaltyProgramsParams() {}

  public DiscountsListLoyaltyProgramsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public DiscountsListLoyaltyProgramsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public DiscountsListLoyaltyProgramsParams locationId(String locationId) {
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
