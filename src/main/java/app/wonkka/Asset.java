// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/**
 * Something a customer brings to the business, with its history of work orders.
 *
 * @param object Always {@code asset}.
 * @param title How it reads, built from its kind's title fields.
 * @param values Its values, by the {@code id} of each field of its kind.
 * @param lastReading The reading at its last visit.
 * @param lastServiceAt When its last work order was delivered.
 * @param nextMaintenanceAt When its next maintenance is due. Null when no rule applies.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Asset(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("customer") AssetCustomer customer,
    @SerializedName("kind") AssetKind kind,
    @SerializedName("title") String title,
    @SerializedName("values") JsonElement values,
    @SerializedName("notes") String notes,
    @SerializedName("maintenance") JsonElement maintenance,
    @SerializedName("last_reading") Long lastReading,
    @SerializedName("last_service_at") String lastServiceAt,
    @SerializedName("next_maintenance_at") String nextMaintenanceAt,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
