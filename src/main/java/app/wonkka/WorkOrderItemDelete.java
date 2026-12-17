// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record WorkOrderItemDelete(
    @SerializedName("item_id") String itemId) {
  /** A {@code WorkOrderItemDelete} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String itemId;

    private Builder() {}

    public Builder itemId(String itemId) {
      this.itemId = itemId;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public WorkOrderItemDelete build() {
      return new WorkOrderItemDelete(
          Objects.requireNonNull(itemId, "itemId"));
    }
  }
}
