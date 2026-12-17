// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param dayOfWeek The day of the week, from 0 (Sunday) to 6 (Saturday).
 * @param startTime When it opens, as {@code HH:MM} in the location's time zone.
 * @param endTime When it closes, as {@code HH:MM} in the location's time zone.
 */
public record HoursChangeCreateHoursItem(
    @SerializedName("day_of_week") long dayOfWeek,
    @SerializedName("start_time") String startTime,
    @SerializedName("end_time") String endTime) {
  /** A {@code HoursChangeCreateHoursItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private Long dayOfWeek;
    private String startTime;
    private String endTime;

    private Builder() {}

    /** The day of the week, from 0 (Sunday) to 6 (Saturday). */
    public Builder dayOfWeek(long dayOfWeek) {
      this.dayOfWeek = dayOfWeek;
      return this;
    }

    /** When it opens, as {@code HH:MM} in the location's time zone. */
    public Builder startTime(String startTime) {
      this.startTime = startTime;
      return this;
    }

    /** When it closes, as {@code HH:MM} in the location's time zone. */
    public Builder endTime(String endTime) {
      this.endTime = endTime;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public HoursChangeCreateHoursItem build() {
      return new HoursChangeCreateHoursItem(
          Objects.requireNonNull(dayOfWeek, "dayOfWeek"),
          Objects.requireNonNull(startTime, "startTime"),
          Objects.requireNonNull(endTime, "endTime"));
    }
  }
}
