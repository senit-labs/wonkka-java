// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A group of products in a location's catalog.
 *
 * @param object Always {@code category}.
 * @param active Whether the catalog still lists it.
 * @param position Where the business put it in the catalog, lowest first.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Category(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("name") String name,
    @SerializedName("description") String description,
    @SerializedName("active") boolean active,
    @SerializedName("position") long position,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
