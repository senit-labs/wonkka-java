// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param customerId Who takes the seat: the customer's {@code id}, or {@code ext:} followed by your
 *     {@code external_id}. Create the customer first with {@code PUT /customers/{id}}.
 * @param classSessionId The class, from {@code GET /classes}.
 * @param kind {@code single} is one class at the class's price that day. {@code trial} is the
 *     customer's trial class, at the trial price, where the class offers one and they have not
 *     taken theirs. {@code makeup} seats a member in place of a class of their fixed schedule they
 *     skipped ({@code makeup_of_class_session_id}), covered by their plan. {@code membership} seats
 *     a member with their plan in a class outside their fixed schedule: it takes one use of the
 *     benefit that covers the class, of that class's week or of the period, and charges nothing.
 *     Left out, {@code single}. One of {@code single}, {@code trial}, {@code makeup}, {@code
 *     membership}.
 * @param makeupOfClassSessionId With {@code kind: makeup}, the class the member skipped and makes
 *     up here: a {@code class_session_id} of their membership's {@code makeups}.
 * @param membershipId With {@code kind: membership}, the membership whose plan pays for the seat.
 *     Left out, the customer's membership that covers the class.
 * @param waitlist What to do when the class is full: {@code true} puts the customer in line ({@code
 *     status: waitlisted}), and Wonkka offers them the seat on WhatsApp when one frees up. Left
 *     out, a full class answers {@code enrollment.rejected}. With {@code kind: membership} the plan
 *     has to cover the class now, and its use is taken, checked again, when they take the seat they
 *     are offered. A trial class and a make-up never wait in line.
 */
public record EnrollmentCreate(
    @SerializedName("customer_id") String customerId,
    @SerializedName("class_session_id") String classSessionId,
    @SerializedName("kind") String kind,
    @SerializedName("makeup_of_class_session_id") String makeupOfClassSessionId,
    @SerializedName("membership_id") String membershipId,
    @SerializedName("waitlist") Boolean waitlist) {
  /** A {@code EnrollmentCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String customerId;
    private String classSessionId;
    private String kind;
    private String makeupOfClassSessionId;
    private String membershipId;
    private Boolean waitlist;

    private Builder() {}

    /**
     * Who takes the seat: the customer's {@code id}, or {@code ext:} followed by your {@code
     * external_id}. Create the customer first with {@code PUT /customers/{id}}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    /** The class, from {@code GET /classes}. */
    public Builder classSessionId(String classSessionId) {
      this.classSessionId = classSessionId;
      return this;
    }

    /**
     * {@code single} is one class at the class's price that day. {@code trial} is the customer's
     * trial class, at the trial price, where the class offers one and they have not taken theirs.
     * {@code makeup} seats a member in place of a class of their fixed schedule they skipped
     * ({@code makeup_of_class_session_id}), covered by their plan. {@code membership} seats a
     * member with their plan in a class outside their fixed schedule: it takes one use of the
     * benefit that covers the class, of that class's week or of the period, and charges nothing.
     * Left out, {@code single}. One of {@code single}, {@code trial}, {@code makeup}, {@code
     * membership}.
     */
    public Builder kind(String kind) {
      this.kind = kind;
      return this;
    }

    /**
     * With {@code kind: makeup}, the class the member skipped and makes up here: a {@code
     * class_session_id} of their membership's {@code makeups}.
     */
    public Builder makeupOfClassSessionId(String makeupOfClassSessionId) {
      this.makeupOfClassSessionId = makeupOfClassSessionId;
      return this;
    }

    /**
     * With {@code kind: membership}, the membership whose plan pays for the seat. Left out, the
     * customer's membership that covers the class.
     */
    public Builder membershipId(String membershipId) {
      this.membershipId = membershipId;
      return this;
    }

    /**
     * What to do when the class is full: {@code true} puts the customer in line ({@code status:
     * waitlisted}), and Wonkka offers them the seat on WhatsApp when one frees up. Left out, a full
     * class answers {@code enrollment.rejected}. With {@code kind: membership} the plan has to
     * cover the class now, and its use is taken, checked again, when they take the seat they are
     * offered. A trial class and a make-up never wait in line.
     */
    public Builder waitlist(boolean waitlist) {
      this.waitlist = waitlist;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public EnrollmentCreate build() {
      return new EnrollmentCreate(
          Objects.requireNonNull(customerId, "customerId"),
          Objects.requireNonNull(classSessionId, "classSessionId"),
          kind,
          makeupOfClassSessionId,
          membershipId,
          waitlist);
    }
  }
}
