// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param reason Why it is annulled. The team reads it in the payment.
 * @param reopen Whether what it paid for goes back to waiting for payment ({@code true}) or stays
 *     confirmed ({@code false}). Left out, it stays confirmed.
 */
public record PaymentVoid(
    @SerializedName("reason") String reason,
    @SerializedName("reopen") Boolean reopen) {
  /** A {@code PaymentVoid} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String reason;
    private Boolean reopen;

    private Builder() {}

    /** Why it is annulled. The team reads it in the payment. */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /**
     * Whether what it paid for goes back to waiting for payment ({@code true}) or stays confirmed
     * ({@code false}). Left out, it stays confirmed.
     */
    public Builder reopen(boolean reopen) {
      this.reopen = reopen;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public PaymentVoid build() {
      return new PaymentVoid(
          Objects.requireNonNull(reason, "reason"),
          reopen);
    }
  }
}
