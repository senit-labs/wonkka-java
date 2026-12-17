// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param scheduleId The weekly schedule, from {@code GET /class-schedules}.
 * @param weekday One of the schedule's days, from 0 (Sunday) to 6 (Saturday).
 */
public record MembershipCreateScheduleItem(
    @SerializedName("schedule_id") String scheduleId,
    @SerializedName("weekday") long weekday) {
  /** A {@code MembershipCreateScheduleItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String scheduleId;
    private Long weekday;

    private Builder() {}

    /** The weekly schedule, from {@code GET /class-schedules}. */
    public Builder scheduleId(String scheduleId) {
      this.scheduleId = scheduleId;
      return this;
    }

    /** One of the schedule's days, from 0 (Sunday) to 6 (Saturday). */
    public Builder weekday(long weekday) {
      this.weekday = weekday;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MembershipCreateScheduleItem build() {
      return new MembershipCreateScheduleItem(
          Objects.requireNonNull(scheduleId, "scheduleId"),
          Objects.requireNonNull(weekday, "weekday"));
    }
  }
}
