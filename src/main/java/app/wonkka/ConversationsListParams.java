// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code conversations().list}: List conversations. */
public final class ConversationsListParams implements CursorParams<ConversationsListParams> {
  private Long limit;
  private String cursor;
  private String locationId;
  private String state;
  private Boolean needsAttention;
  private Boolean unread;
  private String customerId;
  private String phone;
  private String labelId;
  private String query;

  public ConversationsListParams() {}

  public ConversationsListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public ConversationsListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public ConversationsListParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  /** One of {@code open}, {@code resolved}. */
  public ConversationsListParams state(String state) {
    this.state = state;
    return this;
  }

  public ConversationsListParams needsAttention(boolean needsAttention) {
    this.needsAttention = needsAttention;
    return this;
  }

  public ConversationsListParams unread(boolean unread) {
    this.unread = unread;
    return this;
  }

  public ConversationsListParams customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  public ConversationsListParams phone(String phone) {
    this.phone = phone;
    return this;
  }

  public ConversationsListParams labelId(String labelId) {
    this.labelId = labelId;
    return this;
  }

  public ConversationsListParams query(String query) {
    this.query = query;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("location_id", locationId);
    query.put("state", state);
    query.put("needs_attention", needsAttention);
    query.put("unread", unread);
    query.put("customer_id", customerId);
    query.put("phone", phone);
    query.put("label_id", labelId);
    query.put("query", query);
    return query;
  }
}
