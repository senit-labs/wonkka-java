// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

/**
 * @param code The coupon's code, as the business created it in Cobros. Null takes the coupon off.
 */
public record MembershipCouponSet(
    @JsonAdapter(value = Transport.KeepNull.class, nullSafe = false)
    @SerializedName("code") String code) {
  /** A {@code MembershipCouponSet} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String code;

    private Builder() {}

    /** The coupon's code, as the business created it in Cobros. Null takes the coupon off. */
    public Builder code(String code) {
      this.code = code;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MembershipCouponSet build() {
      return new MembershipCouponSet(
          code);
    }
  }
}
