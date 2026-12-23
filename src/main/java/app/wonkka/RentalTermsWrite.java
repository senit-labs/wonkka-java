// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param unit What one period is, and what the price is for: a {@code day} (a bike, a car), a
 *     {@code night} (a cabin), a {@code week}, a {@code half_month} of 15 days or a {@code month},
 *     from a date to the same one of the next month (a parking space). One of {@code day}, {@code
 *     night}, {@code week}, {@code half_month}, {@code month}.
 * @param startTime When it is handed over on its first day, as {@code HH:MM} in the location's time
 *     zone.
 * @param endTime When it comes back, as {@code HH:MM}. No later than {@code start_time}, it ends on
 *     the date its last period is complete: one night, the next day; one month from the 5th, the
 *     5th. Later than {@code start_time}, on the date before: one day comes back the same day. By
 *     the night it is never later.
 * @param minUnits The fewest periods it is rented for. Left out, 1.
 * @param maxUnits The most periods it is rented for. Left out or null, no limit of its own: up to
 *     90 days or nights, 52 weeks, 24 half months or 12 months.
 * @param withinHours Whether it only starts and ends while the location is open. {@code false} for
 *     a place that takes guests on a day its desk is closed. Left out, {@code true}.
 * @param otherRates The other periods it is sold by, each at its own price: a bed by the night that
 *     is also rented by the week and by the month. They share its hours and its units. The list
 *     replaces the saved one, and an empty one removes them. Left out, the saved ones stay, except
 *     one with the {@code unit} you send as the rental's own.
 */
public record RentalTermsWrite(
    @SerializedName("unit") String unit,
    @SerializedName("start_time") String startTime,
    @SerializedName("end_time") String endTime,
    @SerializedName("min_units") Long minUnits,
    @SerializedName("max_units") Long maxUnits,
    @SerializedName("within_hours") Boolean withinHours,
    @SerializedName("other_rates") List<RentalRateWrite> otherRates) {
  /** A {@code RentalTermsWrite} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String unit;
    private String startTime;
    private String endTime;
    private Long minUnits;
    private Long maxUnits;
    private Boolean withinHours;
    private List<RentalRateWrite> otherRates;

    private Builder() {}

    /**
     * What one period is, and what the price is for: a {@code day} (a bike, a car), a {@code night}
     * (a cabin), a {@code week}, a {@code half_month} of 15 days or a {@code month}, from a date to
     * the same one of the next month (a parking space). One of {@code day}, {@code night}, {@code
     * week}, {@code half_month}, {@code month}.
     */
    public Builder unit(String unit) {
      this.unit = unit;
      return this;
    }

    /** When it is handed over on its first day, as {@code HH:MM} in the location's time zone. */
    public Builder startTime(String startTime) {
      this.startTime = startTime;
      return this;
    }

    /**
     * When it comes back, as {@code HH:MM}. No later than {@code start_time}, it ends on the date
     * its last period is complete: one night, the next day; one month from the 5th, the 5th. Later
     * than {@code start_time}, on the date before: one day comes back the same day. By the night it
     * is never later.
     */
    public Builder endTime(String endTime) {
      this.endTime = endTime;
      return this;
    }

    /** The fewest periods it is rented for. Left out, 1. */
    public Builder minUnits(long minUnits) {
      this.minUnits = minUnits;
      return this;
    }

    /**
     * The most periods it is rented for. Left out or null, no limit of its own: up to 90 days or
     * nights, 52 weeks, 24 half months or 12 months.
     */
    public Builder maxUnits(long maxUnits) {
      this.maxUnits = maxUnits;
      return this;
    }

    /**
     * Whether it only starts and ends while the location is open. {@code false} for a place that
     * takes guests on a day its desk is closed. Left out, {@code true}.
     */
    public Builder withinHours(boolean withinHours) {
      this.withinHours = withinHours;
      return this;
    }

    /**
     * The other periods it is sold by, each at its own price: a bed by the night that is also
     * rented by the week and by the month. They share its hours and its units. The list replaces
     * the saved one, and an empty one removes them. Left out, the saved ones stay, except one with
     * the {@code unit} you send as the rental's own.
     */
    public Builder otherRates(List<RentalRateWrite> otherRates) {
      this.otherRates = otherRates;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public RentalTermsWrite build() {
      return new RentalTermsWrite(
          Objects.requireNonNull(unit, "unit"),
          Objects.requireNonNull(startTime, "startTime"),
          Objects.requireNonNull(endTime, "endTime"),
          minUnits,
          maxUnits,
          withinHours,
          otherRates);
    }
  }
}
