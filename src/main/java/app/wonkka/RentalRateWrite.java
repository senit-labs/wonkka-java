// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param unit What one period of this rate is. Neither the rental's own {@code unit} nor another
 *     rate's. One of {@code day}, {@code night}, {@code week}, {@code half_month}, {@code month}.
 * @param price What one period of this rate costs, in the minor unit.
 * @param minUnits The fewest periods it is rented for. Left out, 1.
 * @param maxUnits The most periods it is rented for. Left out or null, no limit of its own: up to
 *     90 days or nights, 52 weeks, 24 half months or 12 months.
 */
public record RentalRateWrite(
    @SerializedName("unit") String unit,
    @SerializedName("price") RentalRateWritePrice price,
    @SerializedName("min_units") Long minUnits,
    @SerializedName("max_units") Long maxUnits) {
  /** A {@code RentalRateWrite} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String unit;
    private RentalRateWritePrice price;
    private Long minUnits;
    private Long maxUnits;

    private Builder() {}

    /**
     * What one period of this rate is. Neither the rental's own {@code unit} nor another rate's.
     * One of {@code day}, {@code night}, {@code week}, {@code half_month}, {@code month}.
     */
    public Builder unit(String unit) {
      this.unit = unit;
      return this;
    }

    /** What one period of this rate costs, in the minor unit. */
    public Builder price(RentalRateWritePrice price) {
      this.price = price;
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
     * @throws NullPointerException when a field the API requires was not set
     */
    public RentalRateWrite build() {
      return new RentalRateWrite(
          Objects.requireNonNull(unit, "unit"),
          Objects.requireNonNull(price, "price"),
          minUnits,
          maxUnits);
    }
  }
}
