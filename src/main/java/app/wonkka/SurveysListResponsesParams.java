// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code surveys().listResponses}: List survey responses. */
public final class SurveysListResponsesParams implements CursorParams<SurveysListResponsesParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String kind;
  private String rating;
  private String customerId;
  private String respondedAfter;

  public SurveysListResponsesParams() {}

  public SurveysListResponsesParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public SurveysListResponsesParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public SurveysListResponsesParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /** One of {@code service}, {@code agent}. */
  public SurveysListResponsesParams kind(String kind) {
    this.kind = kind;
    return this;
  }

  /** One of {@code great}, {@code good}, {@code poor}, {@code helpful}, {@code unhelpful}. */
  public SurveysListResponsesParams rating(String rating) {
    this.rating = rating;
    return this;
  }

  public SurveysListResponsesParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  public SurveysListResponsesParams respondedAfter(String respondedAfter) {
    this.respondedAfter = respondedAfter;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("kind", kind);
    query.put("rating", rating);
    query.put("customer_id", customerId);
    query.put("responded_after", respondedAfter);
    return query;
  }
}
