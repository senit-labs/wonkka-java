// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code discounts().listGiftCards}: List gift cards. */
public final class DiscountsListGiftCardsParams implements CursorParams<DiscountsListGiftCardsParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String customerId;

  public DiscountsListGiftCardsParams() {}

  public DiscountsListGiftCardsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public DiscountsListGiftCardsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public DiscountsListGiftCardsParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public DiscountsListGiftCardsParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("customer_id", customerId);
    return query;
  }
}
