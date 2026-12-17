// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code webhooks().listEndpoints}: List webhook endpoints. */
public final class WebhooksListEndpointsParams implements CursorParams<WebhooksListEndpointsParams> {
  private Long limit;
  private String cursor;

  public WebhooksListEndpointsParams() {}

  public WebhooksListEndpointsParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public WebhooksListEndpointsParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    return query;
  }
}
