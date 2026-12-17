// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param slots Every day and time the member keeps after this request. Empty drops them all.
 */
public record MembershipSchedule(
    @SerializedName("slots") List<MembershipScheduleSlotsItem> slots) {
  /** A {@code MembershipSchedule} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private List<MembershipScheduleSlotsItem> slots;

    private Builder() {}

    /** Every day and time the member keeps after this request. Empty drops them all. */
    public Builder slots(List<MembershipScheduleSlotsItem> slots) {
      this.slots = slots;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MembershipSchedule build() {
      return new MembershipSchedule(
          Objects.requireNonNull(slots, "slots"));
    }
  }
}
