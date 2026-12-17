// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code products().list}: List products. */
public final class ProductsListParams implements CursorParams<ProductsListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private Boolean active;
  private String updatedAfter;
  private String categoryId;
  private String kind;
  private String parentId;

  public ProductsListParams() {}

  public ProductsListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public ProductsListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public ProductsListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  public ProductsListParams active(boolean active) {
    this.active = active;
    return this;
  }

  public ProductsListParams updatedAfter(String updatedAfter) {
    this.updatedAfter = updatedAfter;
    return this;
  }

  public ProductsListParams categoryId(String categoryId) {
    this.categoryId = categoryId;
    return this;
  }

  /** One of {@code item}, {@code family}, {@code bundle}. */
  public ProductsListParams kind(String kind) {
    this.kind = kind;
    return this;
  }

  public ProductsListParams parentId(String parentId) {
    this.parentId = parentId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("active", active);
    query.put("updated_after", updatedAfter);
    query.put("category_id", categoryId);
    query.put("kind", kind);
    query.put("parent_id", parentId);
    return query;
  }
}
