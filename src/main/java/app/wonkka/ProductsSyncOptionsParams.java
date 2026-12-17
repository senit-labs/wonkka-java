// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code products().syncOptions}: Sync a product's options. */
public final class ProductsSyncOptionsParams {
  private String locationId;

  public ProductsSyncOptionsParams() {}

  public ProductsSyncOptionsParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("location_id", locationId);
    return query;
  }
}
