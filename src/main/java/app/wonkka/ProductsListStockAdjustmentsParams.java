// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code products().listStockAdjustments}: List a product's stock adjustments. */
public final class ProductsListStockAdjustmentsParams implements CursorParams<ProductsListStockAdjustmentsParams> {
  private Long limit;
  private String cursor;
  private String locationId;

  public ProductsListStockAdjustmentsParams() {}

  public ProductsListStockAdjustmentsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public ProductsListStockAdjustmentsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public ProductsListStockAdjustmentsParams locationId(String locationId) {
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
