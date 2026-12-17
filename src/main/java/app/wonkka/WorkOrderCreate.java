// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * Send {@code asset_id} or {@code asset}, one of them.
 *
 * @param locationId The location it is for. Required only when the workspace has several locations
 *     and the API key is not limited to one.
 * @param customerId Who brought it: the customer's {@code id}, or {@code ext:} followed by your
 *     {@code external_id}.
 * @param assetId One of the customer's assets. Send it or {@code asset}.
 * @param asset An asset the customer brings for the first time: it is created with the work order.
 * @param bookingId The drop-off booking it comes from.
 */
public record WorkOrderCreate(
    @SerializedName("location_id") String locationId,
    @SerializedName("customer_id") String customerId,
    @SerializedName("asset_id") String assetId,
    @SerializedName("asset") WorkOrderCreateAsset asset,
    @SerializedName("problem") String problem,
    @SerializedName("reading") Long reading,
    @SerializedName("promised_at") String promisedAt,
    @SerializedName("booking_id") String bookingId) {
  /** A {@code WorkOrderCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String locationId;
    private String customerId;
    private String assetId;
    private WorkOrderCreateAsset asset;
    private String problem;
    private Long reading;
    private String promisedAt;
    private String bookingId;

    private Builder() {}

    /**
     * The location it is for. Required only when the workspace has several locations and the API
     * key is not limited to one.
     */
    public Builder locationId(String locationId) {
      this.locationId = locationId;
      return this;
    }

    /**
     * Who brought it: the customer's {@code id}, or {@code ext:} followed by your {@code
     * external_id}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    /** One of the customer's assets. Send it or {@code asset}. */
    public Builder assetId(String assetId) {
      this.assetId = assetId;
      return this;
    }

    /** An asset the customer brings for the first time: it is created with the work order. */
    public Builder asset(WorkOrderCreateAsset asset) {
      this.asset = asset;
      return this;
    }

    public Builder problem(String problem) {
      this.problem = problem;
      return this;
    }

    public Builder reading(long reading) {
      this.reading = reading;
      return this;
    }

    public Builder promisedAt(String promisedAt) {
      this.promisedAt = promisedAt;
      return this;
    }

    /** The drop-off booking it comes from. */
    public Builder bookingId(String bookingId) {
      this.bookingId = bookingId;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public WorkOrderCreate build() {
      return new WorkOrderCreate(
          locationId,
          Objects.requireNonNull(customerId, "customerId"),
          assetId,
          asset,
          problem,
          reading,
          promisedAt,
          bookingId);
    }
  }
}
