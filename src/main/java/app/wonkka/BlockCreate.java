// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param startsAt When it starts, in ISO 8601.
 * @param endsAt When it ends, in ISO 8601: after {@code starts_at}, in the future and at most a
 *     year later.
 * @param professionalId Only this professional's agenda. Left out with {@code resource_id}, the
 *     whole location closes.
 * @param resourceId Only this unit. Not together with {@code professional_id}.
 * @param reason Why, as the customers who ask for that time are told.
 * @param makeups Whether the classes it takes off the agenda are left for their members with a
 *     fixed slot to make up another day. {@code false} for the business's own holidays, when nobody
 *     gets a class back.
 */
public record BlockCreate(
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("professional_id") String professionalId,
    @SerializedName("resource_id") String resourceId,
    @SerializedName("reason") String reason,
    @SerializedName("makeups") Boolean makeups) {
  /** A {@code BlockCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String startsAt;
    private String endsAt;
    private String professionalId;
    private String resourceId;
    private String reason;
    private Boolean makeups;

    private Builder() {}

    /** When it starts, in ISO 8601. */
    public Builder startsAt(String startsAt) {
      this.startsAt = startsAt;
      return this;
    }

    /**
     * When it ends, in ISO 8601: after {@code starts_at}, in the future and at most a year later.
     */
    public Builder endsAt(String endsAt) {
      this.endsAt = endsAt;
      return this;
    }

    /**
     * Only this professional's agenda. Left out with {@code resource_id}, the whole location
     * closes.
     */
    public Builder professionalId(String professionalId) {
      this.professionalId = professionalId;
      return this;
    }

    /** Only this unit. Not together with {@code professional_id}. */
    public Builder resourceId(String resourceId) {
      this.resourceId = resourceId;
      return this;
    }

    /** Why, as the customers who ask for that time are told. */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /**
     * Whether the classes it takes off the agenda are left for their members with a fixed slot to
     * make up another day. {@code false} for the business's own holidays, when nobody gets a class
     * back.
     */
    public Builder makeups(boolean makeups) {
      this.makeups = makeups;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public BlockCreate build() {
      return new BlockCreate(
          Objects.requireNonNull(startsAt, "startsAt"),
          Objects.requireNonNull(endsAt, "endsAt"),
          professionalId,
          resourceId,
          reason,
          makeups);
    }
  }
}
