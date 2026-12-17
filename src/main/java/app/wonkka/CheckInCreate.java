// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param accessCheckId The {@code id} of the access check that let them in.
 * @param overrideReason Why someone the door refused is let in anyway. Required for a check that
 *     was not {@code allowed}; such a check-in spends no visit.
 */
public record CheckInCreate(
    @SerializedName("access_check_id") String accessCheckId,
    @SerializedName("override_reason") String overrideReason) {
  /** A {@code CheckInCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String accessCheckId;
    private String overrideReason;

    private Builder() {}

    /** The {@code id} of the access check that let them in. */
    public Builder accessCheckId(String accessCheckId) {
      this.accessCheckId = accessCheckId;
      return this;
    }

    /**
     * Why someone the door refused is let in anyway. Required for a check that was not {@code
     * allowed}; such a check-in spends no visit.
     */
    public Builder overrideReason(String overrideReason) {
      this.overrideReason = overrideReason;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public CheckInCreate build() {
      return new CheckInCreate(
          Objects.requireNonNull(accessCheckId, "accessCheckId"),
          overrideReason);
    }
  }
}
