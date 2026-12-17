// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param kindId Another kind for it. Left out: the one it has.
 * @param values Its values, by the {@code id} of each field of its kind. Fields the kind does not
 *     have are left out.
 * @param notes Left out: as it is. Null clears it.
 */
public record AssetUpdate(
    @SerializedName("kind_id") String kindId,
    @SerializedName("values") JsonElement values,
    @SerializedName("notes") String notes,
    @SerializedName("maintenance") JsonElement maintenance) {
  /** A {@code AssetUpdate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String kindId;
    private JsonElement values;
    private String notes;
    private JsonElement maintenance;

    private Builder() {}

    /** Another kind for it. Left out: the one it has. */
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

    /** Left out: as it is. Null clears it. */
    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    public Builder maintenance(JsonElement maintenance) {
      this.maintenance = maintenance;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public AssetUpdate build() {
      return new AssetUpdate(
          kindId,
          Objects.requireNonNull(values, "values"),
          notes,
          maintenance);
    }
  }
}
