// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * Where the business goes. Required when the service's {@code place} is {@code customer}, and not
 * read for any other. The zones the business serves bind only what customers book on their own, so
 * check them before booking.
 *
 * @param details How to find or enter it: the floor, the doorbell.
 */
public record BookingCreateVisit(
    @SerializedName("address") String address,
    @SerializedName("details") String details,
    @SerializedName("latitude") Double latitude,
    @SerializedName("longitude") Double longitude) {
  /** A {@code BookingCreateVisit} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String address;
    private String details;
    private Double latitude;
    private Double longitude;

    private Builder() {}

    public Builder address(String address) {
      this.address = address;
      return this;
    }

    /** How to find or enter it: the floor, the doorbell. */
    public Builder details(String details) {
      this.details = details;
      return this;
    }

    public Builder latitude(double latitude) {
      this.latitude = latitude;
      return this;
    }

    public Builder longitude(double longitude) {
      this.longitude = longitude;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public BookingCreateVisit build() {
      return new BookingCreateVisit(
          Objects.requireNonNull(address, "address"),
          details,
          latitude,
          longitude);
    }
  }
}
