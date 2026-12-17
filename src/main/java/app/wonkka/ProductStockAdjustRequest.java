// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param delta Units that came in (positive) or went out (negative). The product's count moves by
 *     this much, whatever it is now.
 * @param reason Why. {@code received}: stock came in. {@code sold_elsewhere}: units sold outside
 *     Wonkka, at a counter or another channel. {@code damaged}: broken, expired or lost. {@code
 *     count}: a recount found a difference. {@code correction}: anything else. One of {@code
 *     received}, {@code sold_elsewhere}, {@code damaged}, {@code correction}, {@code count}.
 * @param note A line the team reads in the product's stock history.
 * @param externalId Your own id for the adjustment. Sending the same one again for the product
 *     moves nothing and answers with the product as it is, so a retry is safe.
 */
public record ProductStockAdjustRequest(
    @SerializedName("delta") long delta,
    @SerializedName("reason") String reason,
    @SerializedName("note") String note,
    @SerializedName("external_id") String externalId) {
  /** A {@code ProductStockAdjustRequest} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private Long delta;
    private String reason;
    private String note;
    private String externalId;

    private Builder() {}

    /**
     * Units that came in (positive) or went out (negative). The product's count moves by this much,
     * whatever it is now.
     */
    public Builder delta(long delta) {
      this.delta = delta;
      return this;
    }

    /**
     * Why. {@code received}: stock came in. {@code sold_elsewhere}: units sold outside Wonkka, at a
     * counter or another channel. {@code damaged}: broken, expired or lost. {@code count}: a
     * recount found a difference. {@code correction}: anything else. One of {@code received},
     * {@code sold_elsewhere}, {@code damaged}, {@code correction}, {@code count}.
     */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /** A line the team reads in the product's stock history. */
    public Builder note(String note) {
      this.note = note;
      return this;
    }

    /**
     * Your own id for the adjustment. Sending the same one again for the product moves nothing and
     * answers with the product as it is, so a retry is safe.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductStockAdjustRequest build() {
      return new ProductStockAdjustRequest(
          Objects.requireNonNull(delta, "delta"),
          Objects.requireNonNull(reason, "reason"),
          note,
          externalId);
    }
  }
}
