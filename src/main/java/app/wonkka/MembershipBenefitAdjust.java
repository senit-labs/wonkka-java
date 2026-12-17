// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param kind Which benefit of the plan: one that covers a {@code service}, or its visits ({@code
 *     access}). One of {@code service}, {@code access}.
 * @param serviceId With {@code service}, the service the benefit covers.
 * @param used How many uses the member had in the week or period that is running, what Wonkka
 *     booked included. It cannot go under what Wonkka booked nor over what the plan gives.
 */
public record MembershipBenefitAdjust(
    @SerializedName("kind") String kind,
    @SerializedName("service_id") String serviceId,
    @SerializedName("used") long used) {
  /** A {@code MembershipBenefitAdjust} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String kind;
    private String serviceId;
    private Long used;

    private Builder() {}

    /**
     * Which benefit of the plan: one that covers a {@code service}, or its visits ({@code access}).
     * One of {@code service}, {@code access}.
     */
    public Builder kind(String kind) {
      this.kind = kind;
      return this;
    }

    /** With {@code service}, the service the benefit covers. */
    public Builder serviceId(String serviceId) {
      this.serviceId = serviceId;
      return this;
    }

    /**
     * How many uses the member had in the week or period that is running, what Wonkka booked
     * included. It cannot go under what Wonkka booked nor over what the plan gives.
     */
    public Builder used(long used) {
      this.used = used;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MembershipBenefitAdjust build() {
      return new MembershipBenefitAdjust(
          Objects.requireNonNull(kind, "kind"),
          serviceId,
          Objects.requireNonNull(used, "used"));
    }
  }
}
