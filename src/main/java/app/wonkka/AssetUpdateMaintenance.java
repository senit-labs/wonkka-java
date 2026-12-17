// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param everyReading Needs {@code every_months} too.
 */
public record AssetUpdateMaintenance(
    @SerializedName("every_months") Long everyMonths,
    @SerializedName("every_reading") Long everyReading) {
  /** A {@code AssetUpdateMaintenance} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private Long everyMonths;
    private Long everyReading;

    private Builder() {}

    public Builder everyMonths(long everyMonths) {
      this.everyMonths = everyMonths;
      return this;
    }

    /** Needs {@code every_months} too. */
    public Builder everyReading(long everyReading) {
      this.everyReading = everyReading;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public AssetUpdateMaintenance build() {
      return new AssetUpdateMaintenance(
          everyMonths,
          everyReading);
    }
  }
}
