// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param reason Why it is paused. Kept with the pause; the team reads it.
 * @param resumesOn The day the member plans to be back, as {@code YYYY-MM-DD} in the location's
 *     time zone, after today. Wonkka resumes the membership that day. Left out, it stays paused
 *     until it is resumed.
 */
public record MembershipPause(
    @SerializedName("reason") String reason,
    @SerializedName("resumes_on") String resumesOn) {
  /** A {@code MembershipPause} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String reason;
    private String resumesOn;

    private Builder() {}

    /** Why it is paused. Kept with the pause; the team reads it. */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /**
     * The day the member plans to be back, as {@code YYYY-MM-DD} in the location's time zone, after
     * today. Wonkka resumes the membership that day. Left out, it stays paused until it is resumed.
     */
    public Builder resumesOn(String resumesOn) {
      this.resumesOn = resumesOn;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MembershipPause build() {
      return new MembershipPause(
          reason,
          resumesOn);
    }
  }
}
