// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * One session of a group class, on a date, with its seats.
 *
 * @param object Always {@code class_session}.
 * @param status {@code scheduled} is on; {@code canceled} will not happen. One of {@code
 *     scheduled}, {@code canceled}.
 * @param service The class that is given, as the catalog names it.
 * @param professional Who gives it, when someone is assigned.
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt A moment in UTC, in ISO 8601.
 * @param scheduleId The weekly schedule the class comes from ({@code GET /class-schedules}). Null
 *     for a class added on its own.
 * @param price What one seat costs that day, taken as a single class ({@code kind: single}).
 * @param trialPrice What a trial class costs, when the class offers one. Null when it does not.
 * @param seats How full the class is right now.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record ClassSession(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("service") ClassSessionService service,
    @SerializedName("professional") ClassSessionProfessional professional,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("schedule_id") String scheduleId,
    @SerializedName("price") Money price,
    @SerializedName("trial_price") Money trialPrice,
    @SerializedName("seats") ClassSessionSeats seats,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt,
    @SerializedName("canceled_at") String canceledAt) {}
