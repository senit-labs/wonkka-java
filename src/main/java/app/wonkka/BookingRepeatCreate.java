// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param every For a series: how often it comes back after the booking, always at the same local
 *     time. {@code week} and {@code two_weeks} keep its weekday; {@code month} its day of the
 *     month, or the last one of a shorter month. Send it with {@code count}, or send {@code
 *     starts_at} instead. One of {@code week}, {@code two_weeks}, {@code month}.
 * @param count With {@code every}: how many bookings to add, the one that is repeated aside. Dates
 *     that already passed are skipped, so an old booking repeats from the next date on.
 * @param startsAt To book it again at times of your choice, in ISO 8601: one to duplicate the
 *     booking, several for dates with no fixed interval. Send it instead of {@code every} and
 *     {@code count}.
 * @param professionalId Who attends the copies. Left out, the same person.
 * @param resourceId The unit the copies take. Left out, the same one when the customer chooses the
 *     unit of that service, or the first free one when they do not.
 * @param overrideRules For a system the team operates: {@code true} books as the team would in the
 *     panel, as in {@code POST /bookings}. The minimum notice, the booking window and the records
 *     the business requires are not applied. Left out, {@code false}.
 * @param skipUnavailable What to do with a date that cannot be booked. Left out or {@code false},
 *     none is booked and the error's {@code issues} say which dates and why; {@code true} books the
 *     others and marks that one {@code unavailable}.
 * @param paymentMethod How the customer pays each copy ahead, as in {@code POST /bookings}: each
 *     one with something to pay ahead waits as {@code pending_payment} with a payment request of
 *     its own. One of {@code online}, {@code online_transfer}, {@code bank_transfer}.
 * @param externalId Your own id for the repetition. Each booking gets it as its {@code
 *     external_id}, followed by {@code :} and its local start ({@code SERIE-12:2026-12-08T12:00}),
 *     so sending the same dates again answers with the bookings already made.
 */
public record BookingRepeatCreate(
    @SerializedName("every") String every,
    @SerializedName("count") Long count,
    @SerializedName("starts_at") List<String> startsAt,
    @SerializedName("professional_id") String professionalId,
    @SerializedName("resource_id") String resourceId,
    @SerializedName("override_rules") Boolean overrideRules,
    @SerializedName("skip_unavailable") Boolean skipUnavailable,
    @SerializedName("payment_method") String paymentMethod,
    @SerializedName("external_id") String externalId) {
  /** A {@code BookingRepeatCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String every;
    private Long count;
    private List<String> startsAt;
    private String professionalId;
    private String resourceId;
    private Boolean overrideRules;
    private Boolean skipUnavailable;
    private String paymentMethod;
    private String externalId;

    private Builder() {}

    /**
     * For a series: how often it comes back after the booking, always at the same local time.
     * {@code week} and {@code two_weeks} keep its weekday; {@code month} its day of the month, or
     * the last one of a shorter month. Send it with {@code count}, or send {@code starts_at}
     * instead. One of {@code week}, {@code two_weeks}, {@code month}.
     */
    public Builder every(String every) {
      this.every = every;
      return this;
    }

    /**
     * With {@code every}: how many bookings to add, the one that is repeated aside. Dates that
     * already passed are skipped, so an old booking repeats from the next date on.
     */
    public Builder count(long count) {
      this.count = count;
      return this;
    }

    /**
     * To book it again at times of your choice, in ISO 8601: one to duplicate the booking, several
     * for dates with no fixed interval. Send it instead of {@code every} and {@code count}.
     */
    public Builder startsAt(List<String> startsAt) {
      this.startsAt = startsAt;
      return this;
    }

    /** Who attends the copies. Left out, the same person. */
    public Builder professionalId(String professionalId) {
      this.professionalId = professionalId;
      return this;
    }

    /**
     * The unit the copies take. Left out, the same one when the customer chooses the unit of that
     * service, or the first free one when they do not.
     */
    public Builder resourceId(String resourceId) {
      this.resourceId = resourceId;
      return this;
    }

    /**
     * For a system the team operates: {@code true} books as the team would in the panel, as in
     * {@code POST /bookings}. The minimum notice, the booking window and the records the business
     * requires are not applied. Left out, {@code false}.
     */
    public Builder overrideRules(boolean overrideRules) {
      this.overrideRules = overrideRules;
      return this;
    }

    /**
     * What to do with a date that cannot be booked. Left out or {@code false}, none is booked and
     * the error's {@code issues} say which dates and why; {@code true} books the others and marks
     * that one {@code unavailable}.
     */
    public Builder skipUnavailable(boolean skipUnavailable) {
      this.skipUnavailable = skipUnavailable;
      return this;
    }

    /**
     * How the customer pays each copy ahead, as in {@code POST /bookings}: each one with something
     * to pay ahead waits as {@code pending_payment} with a payment request of its own. One of
     * {@code online}, {@code online_transfer}, {@code bank_transfer}.
     */
    public Builder paymentMethod(String paymentMethod) {
      this.paymentMethod = paymentMethod;
      return this;
    }

    /**
     * Your own id for the repetition. Each booking gets it as its {@code external_id}, followed by
     * {@code :} and its local start ({@code SERIE-12:2026-12-08T12:00}), so sending the same dates
     * again answers with the bookings already made.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public BookingRepeatCreate build() {
      return new BookingRepeatCreate(
          every,
          count,
          startsAt,
          professionalId,
          resourceId,
          overrideRules,
          skipUnavailable,
          paymentMethod,
          externalId);
    }
  }
}
