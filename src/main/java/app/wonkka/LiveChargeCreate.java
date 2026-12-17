// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param orderId The order: its {@code id}, or {@code ext:} followed by your {@code external_id} to
 *     ask payment for.
 * @param bookingId The booking: its {@code id}, or {@code ext:} followed by your {@code
 *     external_id} to ask payment for.
 * @param enrollmentId The enrollment, by its {@code id} to ask payment for.
 * @param workOrderId The work order, by its {@code id} to ask payment for.
 * @param membershipId The membership whose waiting fee to charge, by its {@code id}.
 * @param way How the buyer pays: {@code qr}, a Mercado Pago QR for the exact amount, which any
 *     wallet scans; {@code cvu}, a transfer to the business's CVU at Cresium; {@code card}, a
 *     Mercado Pago checkout the buyer opens. Only the ways the location has connected are taken.
 *     One of {@code qr}, {@code cvu}, {@code card}.
 * @param amount What to charge now, when it is a part of what is owed. Left out, everything it
 *     still owes.
 */
public record LiveChargeCreate(
    @SerializedName("order_id") String orderId,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("enrollment_id") String enrollmentId,
    @SerializedName("work_order_id") String workOrderId,
    @SerializedName("membership_id") String membershipId,
    @SerializedName("way") String way,
    @SerializedName("amount") LiveChargeCreateAmount amount) {
  /** A {@code LiveChargeCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String orderId;
    private String bookingId;
    private String enrollmentId;
    private String workOrderId;
    private String membershipId;
    private String way;
    private LiveChargeCreateAmount amount;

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

    /** The membership whose waiting fee to charge, by its {@code id}. */
    public Builder membershipId(String membershipId) {
      this.membershipId = membershipId;
      return this;
    }

    /**
     * How the buyer pays: {@code qr}, a Mercado Pago QR for the exact amount, which any wallet
     * scans; {@code cvu}, a transfer to the business's CVU at Cresium; {@code card}, a Mercado Pago
     * checkout the buyer opens. Only the ways the location has connected are taken. One of {@code
     * qr}, {@code cvu}, {@code card}.
     */
    public Builder way(String way) {
      this.way = way;
      return this;
    }

    /**
     * What to charge now, when it is a part of what is owed. Left out, everything it still owes.
     */
    public Builder amount(LiveChargeCreateAmount amount) {
      this.amount = amount;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public LiveChargeCreate build() {
      return new LiveChargeCreate(
          orderId,
          bookingId,
          enrollmentId,
          workOrderId,
          membershipId,
          Objects.requireNonNull(way, "way"),
          amount);
    }
  }
}
