// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code assistant().updateKnowledge}: Update the assistant's knowledge. */
public final class AssistantUpdateKnowledgeParams {
  private String locationId;

  public AssistantUpdateKnowledgeParams() {}

  public AssistantUpdateKnowledgeParams locationId(String locationId) {
    this.locationId = locationId;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("location_id", locationId);
    return query;
  }
}
