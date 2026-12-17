// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * The customer's answers the team heard another way (in person, on a call), by item {@code id}.
 *
 * @param pending Items to ask about again.
 */
public record WorkOrderDecisions(
    @SerializedName("approve") List<String> approve,
    @SerializedName("decline") List<String> decline,
    @SerializedName("pending") List<String> pending) {
  /** A {@code WorkOrderDecisions} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private List<String> approve;
    private List<String> decline;
    private List<String> pending;

    private Builder() {}

    public Builder approve(List<String> approve) {
      this.approve = approve;
      return this;
    }

    public Builder decline(List<String> decline) {
      this.decline = decline;
      return this;
    }

    /** Items to ask about again. */
    public Builder pending(List<String> pending) {
      this.pending = pending;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public WorkOrderDecisions build() {
      return new WorkOrderDecisions(
          approve,
          decline,
          pending);
    }
  }
}
