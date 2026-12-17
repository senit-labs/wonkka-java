// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * An asset the customer brings for the first time: it is created with the work order.
 *
 * @param values Its values, by the {@code id} of each field of its kind. Fields the kind does not
 *     have are left out.
 */
public record WorkOrderCreateAsset(
    @SerializedName("kind_id") String kindId,
    @SerializedName("values") JsonElement values,
    @SerializedName("notes") String notes) {
  /** A {@code WorkOrderCreateAsset} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String kindId;
    private JsonElement values;
    private String notes;

    private Builder() {}

    public Builder kindId(String kindId) {
      this.kindId = kindId;
      return this;
    }

    /**
     * Its values, by the {@code id} of each field of its kind. Fields the kind does not have are
     * left out.
     */
    public Builder values(JsonElement values) {
      this.values = values;
      return this;
    }

    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public WorkOrderCreateAsset build() {
      return new WorkOrderCreateAsset(
          Objects.requireNonNull(kindId, "kindId"),
          Objects.requireNonNull(values, "values"),
          notes);
    }
  }
}
