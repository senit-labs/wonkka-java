// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param customerId Who is asked: the customer's {@code id}, or {@code ext:} followed by your
 *     {@code external_id}.
 * @param recordTypeId Which record, from {@code GET /record-types}: one whose {@code
 *     customer_fills} is true.
 * @param bookingId The customer's booking it is for, by its {@code id} or {@code ext:} and your
 *     {@code external_id}. The record then shows with that visit. When the booking is for someone
 *     else ({@code attendee_name}), the record asked for is theirs.
 * @param attendeeName Whose record it is, when it is someone the customer books for and there is no
 *     booking to say so. Leave it out with {@code booking_id}.
 * @param send Whether Wonkka sends the link to the customer on WhatsApp. Left out or {@code false},
 *     nothing is sent and {@code url} is yours to give them.
 */
public record RecordRequestCreate(
    @SerializedName("customer_id") String customerId,
    @SerializedName("record_type_id") String recordTypeId,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("attendee_name") String attendeeName,
    @SerializedName("send") Boolean send) {
  /** A {@code RecordRequestCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String customerId;
    private String recordTypeId;
    private String bookingId;
    private String attendeeName;
    private Boolean send;

    private Builder() {}

    /**
     * Who is asked: the customer's {@code id}, or {@code ext:} followed by your {@code
     * external_id}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    /** Which record, from {@code GET /record-types}: one whose {@code customer_fills} is true. */
    public Builder recordTypeId(String recordTypeId) {
      this.recordTypeId = recordTypeId;
      return this;
    }

    /**
     * The customer's booking it is for, by its {@code id} or {@code ext:} and your {@code
     * external_id}. The record then shows with that visit. When the booking is for someone else
     * ({@code attendee_name}), the record asked for is theirs.
     */
    public Builder bookingId(String bookingId) {
      this.bookingId = bookingId;
      return this;
    }

    /**
     * Whose record it is, when it is someone the customer books for and there is no booking to say
     * so. Leave it out with {@code booking_id}.
     */
    public Builder attendeeName(String attendeeName) {
      this.attendeeName = attendeeName;
      return this;
    }

    /**
     * Whether Wonkka sends the link to the customer on WhatsApp. Left out or {@code false}, nothing
     * is sent and {@code url} is yours to give them.
     */
    public Builder send(boolean send) {
      this.send = send;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public RecordRequestCreate build() {
      return new RecordRequestCreate(
          Objects.requireNonNull(customerId, "customerId"),
          Objects.requireNonNull(recordTypeId, "recordTypeId"),
          bookingId,
          attendeeName,
          send);
    }
  }
}
