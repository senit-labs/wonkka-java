// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param code The coupon's code, as the business created it in Cobros. Case and spaces do not
 *     matter.
 */
public record MembershipCouponPreviewRequest(
    @SerializedName("code") String code) {
  /** A {@code MembershipCouponPreviewRequest} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String code;

    private Builder() {}

    /** The coupon's code, as the business created it in Cobros. Case and spaces do not matter. */
    public Builder code(String code) {
      this.code = code;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MembershipCouponPreviewRequest build() {
      return new MembershipCouponPreviewRequest(
          Objects.requireNonNull(code, "code"));
    }
  }
}
