// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param addedUnits How many periods to add, of the kind it was booked by (its {@code stay_unit}),
 *     for a rental sold that way. Send this or {@code ends_at}.
 * @param endsAt When it ends now, in ISO 8601: one of the ends {@code GET /bookings/{id}/extension}
 *     lists. The end the booking already has changes nothing, so sending this again is safe.
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are.
 */
public record RentalExtend(
    @SerializedName("added_units") Long addedUnits,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code RentalExtend} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private Long addedUnits;
    private String endsAt;
    private Boolean notifyCustomer;

    private Builder() {}

    /**
     * How many periods to add, of the kind it was booked by (its {@code stay_unit}), for a rental
     * sold that way. Send this or {@code ends_at}.
     */
    public Builder addedUnits(long addedUnits) {
      this.addedUnits = addedUnits;
      return this;
    }

    /**
     * When it ends now, in ISO 8601: one of the ends {@code GET /bookings/{id}/extension} lists.
     * The end the booking already has changes nothing, so sending this again is safe.
     */
    public Builder endsAt(String endsAt) {
      this.endsAt = endsAt;
      return this;
    }

    /** Whether the customer is told on WhatsApp. Left out, they are. */
    public Builder notifyCustomer(boolean notifyCustomer) {
      this.notifyCustomer = notifyCustomer;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public RentalExtend build() {
      return new RentalExtend(
          addedUnits,
          endsAt,
          notifyCustomer);
    }
  }
}
