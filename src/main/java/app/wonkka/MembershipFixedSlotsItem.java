// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param scheduleId The weekly schedule, from {@code GET /class-schedules}.
 * @param weekday From 0 (Sunday) to 6 (Saturday).
 */
public record MembershipFixedSlotsItem(
    @SerializedName("schedule_id") String scheduleId,
    @SerializedName("weekday") long weekday,
    @SerializedName("start_time") String startTime,
    @SerializedName("service") MembershipFixedSlotsItemService service) {}
