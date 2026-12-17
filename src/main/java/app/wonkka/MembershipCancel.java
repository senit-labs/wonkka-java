// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param reason Why it ends. Kept with the cancellation; the team reads it.
 */
public record MembershipCancel(
    @SerializedName("reason") String reason) {
  /** A {@code MembershipCancel} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String reason;

    private Builder() {}

    /** Why it ends. Kept with the cancellation; the team reads it. */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MembershipCancel build() {
      return new MembershipCancel(
          reason);
    }
  }
}
