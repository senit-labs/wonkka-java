// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A class's weekly schedule: the days and time it runs. Its classes are written ahead from it, and
 * members keep their fixed days on it.
 *
 * @param object Always {@code class_schedule}.
 * @param weekdays The days it runs, from 0 (Sunday) to 6 (Saturday).
 * @param startTime When it starts, as {@code HH:MM} in {@code timezone}.
 * @param endsOn The last day it runs. Null while it has no end.
 * @param status One of {@code active}, {@code ended}.
 * @param nextClassAt When its next class starts. Null when none is ahead.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record ClassSchedule(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("service") ClassScheduleService service,
    @SerializedName("professional") ClassScheduleProfessional professional,
    @SerializedName("weekdays") List<Long> weekdays,
    @SerializedName("start_time") String startTime,
    @SerializedName("duration_minutes") long durationMinutes,
    @SerializedName("capacity") long capacity,
    @SerializedName("timezone") String timezone,
    @SerializedName("starts_on") String startsOn,
    @SerializedName("ends_on") String endsOn,
    @SerializedName("status") String status,
    @SerializedName("next_class_at") String nextClassAt,
    @SerializedName("updated_at") String updatedAt) {}
