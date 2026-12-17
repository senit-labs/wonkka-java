// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param options Up to 20 options, by your ids.
 * @param replace Left out, nothing you did not name is touched. {@code true} makes the request the
 *     whole truth for what your system made: an option of the product you did not name stops being
 *     asked for it, and is deleted when it has an {@code external_id} and no other product or
 *     category uses it; an answer with an {@code external_id} that you did not name is deleted from
 *     the options you sent. Options and answers made in the panel, which have no {@code
 *     external_id}, are never deleted.
 */
public record ProductOptionsSyncRequest(
    @SerializedName("options") List<ProductOptionWrite> options,
    @SerializedName("replace") Boolean replace) {
  /** A {@code ProductOptionsSyncRequest} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private List<ProductOptionWrite> options;
    private Boolean replace;

    private Builder() {}

    /** Up to 20 options, by your ids. */
    public Builder options(List<ProductOptionWrite> options) {
      this.options = options;
      return this;
    }

    /**
     * Left out, nothing you did not name is touched. {@code true} makes the request the whole truth
     * for what your system made: an option of the product you did not name stops being asked for
     * it, and is deleted when it has an {@code external_id} and no other product or category uses
     * it; an answer with an {@code external_id} that you did not name is deleted from the options
     * you sent. Options and answers made in the panel, which have no {@code external_id}, are never
     * deleted.
     */
    public Builder replace(boolean replace) {
      this.replace = replace;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductOptionsSyncRequest build() {
      return new ProductOptionsSyncRequest(
          Objects.requireNonNull(options, "options"),
          replace);
    }
  }
}
