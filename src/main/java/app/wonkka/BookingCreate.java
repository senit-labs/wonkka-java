// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param externalId Your own id for the booking. Sending the same one again creates nothing new and
 *     answers with the booking already made, so a retry is safe. An id another kind of record
 *     holds, or a record outside the key's location, is refused with {@code request.invalid} on
 *     {@code external_id}; so is the same id sent for a different customer by a key without {@code
 *     bookings:read}.
 * @param customerId Who books: the customer's {@code id}, or {@code ext:} followed by your {@code
 *     external_id}. Create the customer first with {@code PUT /customers/{id}}.
 * @param attendeeName Who comes, when it is not the customer who books, such as their son. The team
 *     sees the name on the booking, and the records the business asks for are that person's. The
 *     confirmation and the payment stay the customer's.
 * @param visit Where the business goes. Required when the service's {@code place} is {@code
 *     customer}, and not read for any other. The zones the business serves bind only what customers
 *     book on their own, so check them before booking.
 * @param startsAt When it starts, in ISO 8601. For a rental by dates, any time of the date it
 *     starts on, in the location's time zone: its hours are the rental's own.
 * @param endsAt When it ends. Left out, the service's own duration decides. Not read when {@code
 *     stay_units} is sent. For a rental by dates, any time of the date it ends on: without {@code
 *     stay_unit}, the booking takes the cheapest of the periods it is sold by that goes exactly
 *     from one date to the other.
 * @param stayUnits How many periods of {@code stay_unit}, for a rental by dates (the service's
 *     {@code rental_terms}). Left out, they are counted from {@code starts_at} to {@code ends_at}
 *     and, without an end, it is the fewest the rental takes. Sent for anything else, the booking
 *     is refused.
 * @param stayUnit Which of the periods the rental is sold by: the {@code unit} of its {@code
 *     rental_terms} or of one in {@code other_rates}, at that one's price. Left out, it is the
 *     rental's own {@code unit}, or the cheapest that fits when only {@code ends_at} is sent. Any
 *     other, or one sent for a service not rented by dates, is refused. One of {@code day}, {@code
 *     night}, {@code week}, {@code half_month}, {@code month}.
 * @param professionalId Who attends it. Required when the service needs a professional.
 * @param resourceId The unit it takes, for a service booked by unit. Left out, the first free one
 *     is given.
 * @param discountCode A discount code of the business. One that does not exist or no longer applies
 *     refuses the booking.
 * @param paymentMethod How the customer pays ahead, one of the service's {@code payment_methods}. A
 *     booking with something to pay ahead (the service's {@code prepayment}, or the deposit the
 *     business asks of a customer who missed or moved bookings) then waits as {@code
 *     pending_payment}, and the customer gets the payment request on WhatsApp; one with nothing to
 *     pay ahead is confirmed, at that way's price. Left out, the customer pays at the place and the
 *     booking is confirmed, but only when nothing has to be paid ahead: a booking that has to be is
 *     refused with {@code booking.rejected}, so leaving this out never skips a prepayment. Where
 *     the location takes no payment ahead (the service's {@code payment_methods} is empty), such a
 *     booking is made as {@code pending_payment} and waits for its payment, which {@code GET
 *     /payments} lists, to be confirmed with {@code POST /payments/{id}/confirm}. One of {@code
 *     online}, {@code online_transfer}, {@code bank_transfer}.
 * @param overrideRules For a system the team operates, such as the front desk's: {@code true} books
 *     as the team would in the panel. The minimum notice, the booking window and the records the
 *     business requires before booking, which bind only what customers book on their own, are not
 *     applied; the deposit asked of a customer who missed or moved bookings is not asked; and
 *     {@code payment_method} can be left out of a booking whose service has a {@code prepayment}:
 *     the customer pays at the place, and the booking waits as {@code pending_payment} until its
 *     payment, which {@code GET /payments} lists, is confirmed with {@code POST
 *     /payments/{id}/confirm}, as when the team picks paying at the place. The panel has no way to
 *     confirm such a booking unpaid, so neither does this. Left out, {@code false}.
 */
public record BookingCreate(
    @SerializedName("external_id") String externalId,
    @SerializedName("customer_id") String customerId,
    @SerializedName("attendee_name") String attendeeName,
    @SerializedName("service_id") String serviceId,
    @SerializedName("visit") BookingCreateVisit visit,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("stay_units") Long stayUnits,
    @SerializedName("stay_unit") String stayUnit,
    @SerializedName("professional_id") String professionalId,
    @SerializedName("resource_id") String resourceId,
    @SerializedName("discount_code") String discountCode,
    @SerializedName("payment_method") String paymentMethod,
    @SerializedName("override_rules") Boolean overrideRules) {
  /** A {@code BookingCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String externalId;
    private String customerId;
    private String attendeeName;
    private String serviceId;
    private BookingCreateVisit visit;
    private String startsAt;
    private String endsAt;
    private Long stayUnits;
    private String stayUnit;
    private String professionalId;
    private String resourceId;
    private String discountCode;
    private String paymentMethod;
    private Boolean overrideRules;

    private Builder() {}

    /**
     * Your own id for the booking. Sending the same one again creates nothing new and answers with
     * the booking already made, so a retry is safe. An id another kind of record holds, or a record
     * outside the key's location, is refused with {@code request.invalid} on {@code external_id};
     * so is the same id sent for a different customer by a key without {@code bookings:read}.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /**
     * Who books: the customer's {@code id}, or {@code ext:} followed by your {@code external_id}.
     * Create the customer first with {@code PUT /customers/{id}}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * Who comes, when it is not the customer who books, such as their son. The team sees the name
     * on the booking, and the records the business asks for are that person's. The confirmation and
     * the payment stay the customer's.
     */
    public Builder attendeeName(String attendeeName) {
      this.attendeeName = attendeeName;
      return this;
    }

    public Builder serviceId(String serviceId) {
      this.serviceId = serviceId;
      return this;
    }

    /**
     * Where the business goes. Required when the service's {@code place} is {@code customer}, and
     * not read for any other. The zones the business serves bind only what customers book on their
     * own, so check them before booking.
     */
    public Builder visit(BookingCreateVisit visit) {
      this.visit = visit;
      return this;
    }

    /**
     * When it starts, in ISO 8601. For a rental by dates, any time of the date it starts on, in the
     * location's time zone: its hours are the rental's own.
     */
    public Builder startsAt(String startsAt) {
      this.startsAt = startsAt;
      return this;
    }

    /**
     * When it ends. Left out, the service's own duration decides. Not read when {@code stay_units}
     * is sent. For a rental by dates, any time of the date it ends on: without {@code stay_unit},
     * the booking takes the cheapest of the periods it is sold by that goes exactly from one date
     * to the other.
     */
    public Builder endsAt(String endsAt) {
      this.endsAt = endsAt;
      return this;
    }

    /**
     * How many periods of {@code stay_unit}, for a rental by dates (the service's {@code
     * rental_terms}). Left out, they are counted from {@code starts_at} to {@code ends_at} and,
     * without an end, it is the fewest the rental takes. Sent for anything else, the booking is
     * refused.
     */
    public Builder stayUnits(long stayUnits) {
      this.stayUnits = stayUnits;
      return this;
    }

    /**
     * Which of the periods the rental is sold by: the {@code unit} of its {@code rental_terms} or
     * of one in {@code other_rates}, at that one's price. Left out, it is the rental's own {@code
     * unit}, or the cheapest that fits when only {@code ends_at} is sent. Any other, or one sent
     * for a service not rented by dates, is refused. One of {@code day}, {@code night}, {@code
     * week}, {@code half_month}, {@code month}.
     */
    public Builder stayUnit(String stayUnit) {
      this.stayUnit = stayUnit;
      return this;
    }

    /** Who attends it. Required when the service needs a professional. */
    public Builder professionalId(String professionalId) {
      this.professionalId = professionalId;
      return this;
    }

    /** The unit it takes, for a service booked by unit. Left out, the first free one is given. */
    public Builder resourceId(String resourceId) {
      this.resourceId = resourceId;
      return this;
    }

    /**
     * A discount code of the business. One that does not exist or no longer applies refuses the
     * booking.
     */
    public Builder discountCode(String discountCode) {
      this.discountCode = discountCode;
      return this;
    }

    /**
     * How the customer pays ahead, one of the service's {@code payment_methods}. A booking with
     * something to pay ahead (the service's {@code prepayment}, or the deposit the business asks of
     * a customer who missed or moved bookings) then waits as {@code pending_payment}, and the
     * customer gets the payment request on WhatsApp; one with nothing to pay ahead is confirmed, at
     * that way's price. Left out, the customer pays at the place and the booking is confirmed, but
     * only when nothing has to be paid ahead: a booking that has to be is refused with {@code
     * booking.rejected}, so leaving this out never skips a prepayment. Where the location takes no
     * payment ahead (the service's {@code payment_methods} is empty), such a booking is made as
     * {@code pending_payment} and waits for its payment, which {@code GET /payments} lists, to be
     * confirmed with {@code POST /payments/{id}/confirm}. One of {@code online}, {@code
     * online_transfer}, {@code bank_transfer}.
     */
    public Builder paymentMethod(String paymentMethod) {
      this.paymentMethod = paymentMethod;
      return this;
    }

    /**
     * For a system the team operates, such as the front desk's: {@code true} books as the team
     * would in the panel. The minimum notice, the booking window and the records the business
     * requires before booking, which bind only what customers book on their own, are not applied;
     * the deposit asked of a customer who missed or moved bookings is not asked; and {@code
     * payment_method} can be left out of a booking whose service has a {@code prepayment}: the
     * customer pays at the place, and the booking waits as {@code pending_payment} until its
     * payment, which {@code GET /payments} lists, is confirmed with {@code POST
     * /payments/{id}/confirm}, as when the team picks paying at the place. The panel has no way to
     * confirm such a booking unpaid, so neither does this. Left out, {@code false}.
     */
    public Builder overrideRules(boolean overrideRules) {
      this.overrideRules = overrideRules;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public BookingCreate build() {
      return new BookingCreate(
          externalId,
          Objects.requireNonNull(customerId, "customerId"),
          attendeeName,
          Objects.requireNonNull(serviceId, "serviceId"),
          visit,
          Objects.requireNonNull(startsAt, "startsAt"),
          endsAt,
          stayUnits,
          stayUnit,
          professionalId,
          resourceId,
          discountCode,
          paymentMethod,
          overrideRules);
    }
  }
}
