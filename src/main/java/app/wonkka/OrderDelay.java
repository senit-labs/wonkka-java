// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param minutes How much later than it was promised.
 * @param reason Why it runs late. The customer is told this reason.
 */
public record OrderDelay(
    @SerializedName("minutes") long minutes,
    @SerializedName("reason") String reason) {
  /** A {@code OrderDelay} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private Long minutes;
    private String reason;

    private Builder() {}

    /** How much later than it was promised. */
    public Builder minutes(long minutes) {
      this.minutes = minutes;
      return this;
    }

    /** Why it runs late. The customer is told this reason. */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public OrderDelay build() {
      return new OrderDelay(
          Objects.requireNonNull(minutes, "minutes"),
          Objects.requireNonNull(reason, "reason"));
    }
  }
}
