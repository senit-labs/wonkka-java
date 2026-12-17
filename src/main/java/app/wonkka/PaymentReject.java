// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param reason Why the transfer is not taken. The customer reads it.
 */
public record PaymentReject(
    @SerializedName("reason") String reason) {
  /** A {@code PaymentReject} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String reason;

    private Builder() {}

    /** Why the transfer is not taken. The customer reads it. */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public PaymentReject build() {
      return new PaymentReject(
          Objects.requireNonNull(reason, "reason"));
    }
  }
}
