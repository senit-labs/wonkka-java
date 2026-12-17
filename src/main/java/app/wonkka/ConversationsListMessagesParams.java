// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code conversations().listMessages}: List a conversation's messages. */
public final class ConversationsListMessagesParams implements CursorParams<ConversationsListMessagesParams> {
  private Long limit;
  private String cursor;

  public ConversationsListMessagesParams() {}

  public ConversationsListMessagesParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public ConversationsListMessagesParams cursor(String cursor) {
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
