// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param startsAt When it starts now, in ISO 8601. The booking keeps its length. A rental by dates
 *     moves to that date, in the location's time zone, and keeps its hours too.
 * @param professionalId Who attends it now. Left out, the same person.
 * @param resourceId The unit it takes now. Left out, the same one.
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are.
 */
public record BookingReschedule(
    @SerializedName("starts_at") String startsAt,
    @SerializedName("professional_id") String professionalId,
    @SerializedName("resource_id") String resourceId,
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code BookingReschedule} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String startsAt;
    private String professionalId;
    private String resourceId;
    private Boolean notifyCustomer;

    private Builder() {}

    /**
     * When it starts now, in ISO 8601. The booking keeps its length. A rental by dates moves to
     * that date, in the location's time zone, and keeps its hours too.
     */
    public Builder startsAt(String startsAt) {
      this.startsAt = startsAt;
      return this;
    }

    /** Who attends it now. Left out, the same person. */
    public Builder professionalId(String professionalId) {
      this.professionalId = professionalId;
      return this;
    }

    /** The unit it takes now. Left out, the same one. */
    public Builder resourceId(String resourceId) {
      this.resourceId = resourceId;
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
    public BookingReschedule build() {
      return new BookingReschedule(
          Objects.requireNonNull(startsAt, "startsAt"),
          professionalId,
          resourceId,
          notifyCustomer);
    }
  }
}
