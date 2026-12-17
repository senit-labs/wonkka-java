// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param orderId The order: its {@code id}, or {@code ext:} followed by your {@code external_id} to
 *     ask payment for.
 * @param bookingId The booking: its {@code id}, or {@code ext:} followed by your {@code
 *     external_id} to ask payment for.
 * @param enrollmentId The enrollment, by its {@code id} to ask payment for.
 * @param workOrderId The work order, by its {@code id} to ask payment for.
 */
public record PaymentRequest(
    @SerializedName("order_id") String orderId,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("enrollment_id") String enrollmentId,
    @SerializedName("work_order_id") String workOrderId) {
  /** A {@code PaymentRequest} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String orderId;
    private String bookingId;
    private String enrollmentId;
    private String workOrderId;

    private Builder() {}

    /**
     * The order: its {@code id}, or {@code ext:} followed by your {@code external_id} to ask
     * payment for.
     */
    public Builder orderId(String orderId) {
      this.orderId = orderId;
      return this;
    }

    /**
     * The booking: its {@code id}, or {@code ext:} followed by your {@code external_id} to ask
     * payment for.
     */
    public Builder bookingId(String bookingId) {
      this.bookingId = bookingId;
      return this;
    }

    /** The enrollment, by its {@code id} to ask payment for. */
    public Builder enrollmentId(String enrollmentId) {
      this.enrollmentId = enrollmentId;
      return this;
    }

    /** The work order, by its {@code id} to ask payment for. */
    public Builder workOrderId(String workOrderId) {
      this.workOrderId = workOrderId;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public PaymentRequest build() {
      return new PaymentRequest(
          orderId,
          bookingId,
          enrollmentId,
          workOrderId);
    }
  }
}
