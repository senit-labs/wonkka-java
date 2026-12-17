// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param customerId Who becomes a member: the customer's {@code id}, or {@code ext:} followed by
 *     your {@code external_id}. Create the customer first with {@code PUT /customers/{id}}.
 * @param planId The plan, from {@code GET /membership-plans}.
 * @param paymentMethod How the first period is paid. {@code cash}, {@code bank_transfer}, {@code
 *     card} and {@code other}: your system already collected it, and Wonkka writes the payment down
 *     and starts the membership as {@code active}. {@code online}: Wonkka sends the customer a
 *     payment link on WhatsApp, and the membership is {@code past_due} until they pay. {@code
 *     online_transfer} does the same with a transfer to the business's account at Cresium, which
 *     Wonkka confirms by itself. Where the location collects online with Mercado Pago and the plan
 *     renews by months or years, paying that first fee also starts the automatic debit: Mercado
 *     Pago charges each following period by itself. One of {@code cash}, {@code bank_transfer},
 *     {@code card}, {@code other}, {@code online}, {@code online_transfer}.
 * @param startsOn The first day of the period paid, as {@code YYYY-MM-DD} in the location's time
 *     zone. Left out, today. The period lasts one interval of the plan, or runs to the plan's
 *     billing day when it has one.
 * @param document The customer's document number, for a plan that asks for one ({@code
 *     requires_document}). Saved to the customer only when their profile has none.
 * @param currentPeriodEnd For a member who already pays the business, brought over from another
 *     system: the last day they paid for, as {@code YYYY-MM-DD} in the location's time zone. The
 *     membership starts {@code active} through that day, no payment is written down and the
 *     customer gets no message; renewals run from there. Not with {@code payment_method: online} or
 *     {@code online_transfer}, and {@code starts_on} is not read.
 * @param schedule The class days and times the member keeps, saved with the fee so they are seated
 *     at once. A time that filled up meanwhile leaves the schedule unsaved and the membership in:
 *     read {@code fixed_slots} and set it again with {@code PUT /memberships/{id}/schedule}.
 */
public record MembershipCreate(
    @SerializedName("customer_id") String customerId,
    @SerializedName("plan_id") String planId,
    @SerializedName("payment_method") String paymentMethod,
    @SerializedName("starts_on") String startsOn,
    @SerializedName("document") String document,
    @SerializedName("current_period_end") String currentPeriodEnd,
    @SerializedName("schedule") List<MembershipCreateScheduleItem> schedule) {
  /** A {@code MembershipCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String customerId;
    private String planId;
    private String paymentMethod;
    private String startsOn;
    private String document;
    private String currentPeriodEnd;
    private List<MembershipCreateScheduleItem> schedule;

    private Builder() {}

    /**
     * Who becomes a member: the customer's {@code id}, or {@code ext:} followed by your {@code
     * external_id}. Create the customer first with {@code PUT /customers/{id}}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    /** The plan, from {@code GET /membership-plans}. */
    public Builder planId(String planId) {
      this.planId = planId;
      return this;
    }

    /**
     * How the first period is paid. {@code cash}, {@code bank_transfer}, {@code card} and {@code
     * other}: your system already collected it, and Wonkka writes the payment down and starts the
     * membership as {@code active}. {@code online}: Wonkka sends the customer a payment link on
     * WhatsApp, and the membership is {@code past_due} until they pay. {@code online_transfer} does
     * the same with a transfer to the business's account at Cresium, which Wonkka confirms by
     * itself. Where the location collects online with Mercado Pago and the plan renews by months or
     * years, paying that first fee also starts the automatic debit: Mercado Pago charges each
     * following period by itself. One of {@code cash}, {@code bank_transfer}, {@code card}, {@code
     * other}, {@code online}, {@code online_transfer}.
     */
    public Builder paymentMethod(String paymentMethod) {
      this.paymentMethod = paymentMethod;
      return this;
    }

    /**
     * The first day of the period paid, as {@code YYYY-MM-DD} in the location's time zone. Left
     * out, today. The period lasts one interval of the plan, or runs to the plan's billing day when
     * it has one.
     */
    public Builder startsOn(String startsOn) {
      this.startsOn = startsOn;
      return this;
    }

    /**
     * The customer's document number, for a plan that asks for one ({@code requires_document}).
     * Saved to the customer only when their profile has none.
     */
    public Builder document(String document) {
      this.document = document;
      return this;
    }

    /**
     * For a member who already pays the business, brought over from another system: the last day
     * they paid for, as {@code YYYY-MM-DD} in the location's time zone. The membership starts
     * {@code active} through that day, no payment is written down and the customer gets no message;
     * renewals run from there. Not with {@code payment_method: online} or {@code online_transfer},
     * and {@code starts_on} is not read.
     */
    public Builder currentPeriodEnd(String currentPeriodEnd) {
      this.currentPeriodEnd = currentPeriodEnd;
      return this;
    }

    /**
     * The class days and times the member keeps, saved with the fee so they are seated at once. A
     * time that filled up meanwhile leaves the schedule unsaved and the membership in: read {@code
     * fixed_slots} and set it again with {@code PUT /memberships/{id}/schedule}.
     */
    public Builder schedule(List<MembershipCreateScheduleItem> schedule) {
      this.schedule = schedule;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MembershipCreate build() {
      return new MembershipCreate(
          Objects.requireNonNull(customerId, "customerId"),
          Objects.requireNonNull(planId, "planId"),
          Objects.requireNonNull(paymentMethod, "paymentMethod"),
          startsOn,
          document,
          currentPeriodEnd,
          schedule);
    }
  }
}
