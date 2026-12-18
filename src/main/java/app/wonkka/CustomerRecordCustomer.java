// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Whose it is. Their name and phone are read from {@code GET /customers/{id}}, with its own scope.
 */
public record CustomerRecordCustomer(
    @SerializedName("id") String id,
    @SerializedName("external_id") String externalId) {}
