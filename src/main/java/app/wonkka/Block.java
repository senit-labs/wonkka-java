// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A stretch of time the agenda takes no bookings in: a closure of the location, or time off of a
 * professional or a unit.
 *
 * @param object Always {@code block}.
 * @param scope What it closes: the whole location, one professional's agenda or one unit. One of
 *     {@code location}, {@code professional}, {@code resource}.
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt A moment in UTC, in ISO 8601.
 * @param reason Why, as the customers who ask for that time are told.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Block(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("scope") String scope,
    @SerializedName("professional") BlockProfessional professional,
    @SerializedName("resource") BlockResource resource,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("reason") String reason,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
