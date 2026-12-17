// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * The class the seat is in.
 *
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt A moment in UTC, in ISO 8601.
 */
public record EnrollmentClassSession(
    @SerializedName("id") String id,
    @SerializedName("service") EnrollmentClassSessionService service,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt) {}
