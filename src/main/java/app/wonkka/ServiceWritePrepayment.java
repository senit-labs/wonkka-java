// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * What the business asks ahead to hold a time of this service.
 *
 * @param requirement What a booking must pay ahead: nothing, a deposit, or the full price. Asking
 *     for money ahead needs a way to collect it online. One of {@code none}, {@code deposit},
 *     {@code full}.
 * @param deposit The deposit, when {@code requirement} is {@code deposit}.
 */
public record ServiceWritePrepayment(
    @SerializedName("requirement") String requirement,
    @SerializedName("deposit") ServiceWritePrepaymentDeposit deposit) {
  /** A {@code ServiceWritePrepayment} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String requirement;
    private ServiceWritePrepaymentDeposit deposit;

    private Builder() {}

    /**
     * What a booking must pay ahead: nothing, a deposit, or the full price. Asking for money ahead
     * needs a way to collect it online. One of {@code none}, {@code deposit}, {@code full}.
     */
    public Builder requirement(String requirement) {
      this.requirement = requirement;
      return this;
    }

    /** The deposit, when {@code requirement} is {@code deposit}. */
    public Builder deposit(ServiceWritePrepaymentDeposit deposit) {
      this.deposit = deposit;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ServiceWritePrepayment build() {
      return new ServiceWritePrepayment(
          Objects.requireNonNull(requirement, "requirement"),
          deposit);
    }
  }
}
