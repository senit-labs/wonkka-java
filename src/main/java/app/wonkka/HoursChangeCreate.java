// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param professionalId This professional's hours, kept inside the location's usual week. Left out,
 *     the location's.
 * @param startsOn The first day it holds, as {@code YYYY-MM-DD}: today or later, in the location's
 *     time zone.
 * @param name A name for the team.
 * @param hours The week it keeps on those days: at least one stretch, none overlapping another of
 *     its day. A day left out is closed.
 */
public record HoursChangeCreate(
    @SerializedName("professional_id") String professionalId,
    @SerializedName("starts_on") String startsOn,
    @SerializedName("ends_on") String endsOn,
    @SerializedName("name") String name,
    @SerializedName("hours") List<HoursChangeCreateHoursItem> hours) {
  /** A {@code HoursChangeCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String professionalId;
    private String startsOn;
    private String endsOn;
    private String name;
    private List<HoursChangeCreateHoursItem> hours;

    private Builder() {}

    /**
     * This professional's hours, kept inside the location's usual week. Left out, the location's.
     */
    public Builder professionalId(String professionalId) {
      this.professionalId = professionalId;
      return this;
    }

    /**
     * The first day it holds, as {@code YYYY-MM-DD}: today or later, in the location's time zone.
     */
    public Builder startsOn(String startsOn) {
      this.startsOn = startsOn;
      return this;
    }

    public Builder endsOn(String endsOn) {
      this.endsOn = endsOn;
      return this;
    }

    /** A name for the team. */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * The week it keeps on those days: at least one stretch, none overlapping another of its day. A
     * day left out is closed.
     */
    public Builder hours(List<HoursChangeCreateHoursItem> hours) {
      this.hours = hours;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public HoursChangeCreate build() {
      return new HoursChangeCreate(
          professionalId,
          Objects.requireNonNull(startsOn, "startsOn"),
          endsOn,
          name,
          Objects.requireNonNull(hours, "hours"));
    }
  }
}
