// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code customers().list}: List customers. */
public final class CustomersListParams implements CursorParams<CustomersListParams> {
  private Long limit;
  private String cursor;
  private String phone;
  private String email;
  private String documentNumber;
  private String externalId;
  private String updatedAfter;
  private String query;

  public CustomersListParams() {}

  public CustomersListParams limit(long limit) {
    this.limit = limit;
    return this;
  }

  public CustomersListParams cursor(String cursor) {
    this.cursor = cursor;
    return this;
  }

  public String cursor() {
    return cursor;
  }

  public CustomersListParams phone(String phone) {
    this.phone = phone;
    return this;
  }

  public CustomersListParams email(String email) {
    this.email = email;
    return this;
  }

  public CustomersListParams documentNumber(String documentNumber) {
    this.documentNumber = documentNumber;
    return this;
  }

  public CustomersListParams externalId(String externalId) {
    this.externalId = externalId;
    return this;
  }

  public CustomersListParams updatedAfter(String updatedAfter) {
    this.updatedAfter = updatedAfter;
    return this;
  }

  public CustomersListParams query(String query) {
    this.query = query;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("limit", limit);
    query.put("cursor", cursor);
    query.put("phone", phone);
    query.put("email", email);
    query.put("document_number", documentNumber);
    query.put("external_id", externalId);
    query.put("updated_after", updatedAfter);
    query.put("query", query);
    return query;
  }
}
