// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param locationId The location it is for. Required only when the workspace has several locations
 *     and the API key is not limited to one.
 * @param customerId Whose it is: the customer's {@code id}, or {@code ext:} followed by your {@code
 *     external_id}.
 * @param values Its values, by the {@code id} of each field of its kind. Fields the kind does not
 *     have are left out.
 */
public record AssetCreate(
    @SerializedName("location_id") String locationId,
    @SerializedName("customer_id") String customerId,
    @SerializedName("kind_id") String kindId,
    @SerializedName("values") JsonElement values,
    @SerializedName("notes") String notes,
    @SerializedName("maintenance") JsonElement maintenance) {
  /** A {@code AssetCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String locationId;
    private String customerId;
    private String kindId;
    private JsonElement values;
    private String notes;
    private JsonElement maintenance;

    private Builder() {}

    /**
     * The location it is for. Required only when the workspace has several locations and the API
     * key is not limited to one.
     */
    public Builder locationId(String locationId) {
      this.locationId = locationId;
      return this;
    }

    /**
     * Whose it is: the customer's {@code id}, or {@code ext:} followed by your {@code external_id}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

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

    public Builder maintenance(JsonElement maintenance) {
      this.maintenance = maintenance;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public AssetCreate build() {
      return new AssetCreate(
          locationId,
          Objects.requireNonNull(customerId, "customerId"),
          Objects.requireNonNull(kindId, "kindId"),
          Objects.requireNonNull(values, "values"),
          notes,
          maintenance);
    }
  }
}
