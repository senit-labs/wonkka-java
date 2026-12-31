// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param startsAt When they come now, in ISO 8601.
 * @param tableId Another table for them; {@code null} leaves it for when they come.
 * @param areaId Another part of the room; {@code null} is any.
 * @param notes What they asked for; {@code null} clears it.
 * @param notifyCustomer Whether a customer whose time changed is told on WhatsApp. Left out, they
 *     are.
 * @param overrideRules For a system the team operates: {@code true} reserves as the team can, over
 *     a full room, outside the hours and past what customers may reserve on their own. Left out,
 *     {@code false}.
 */
public record TableReservationUpdate(
    @SerializedName("starts_at") String startsAt,
    @SerializedName("guests") Long guests,
    @SerializedName("table_id") String tableId,
    @SerializedName("area_id") String areaId,
    @SerializedName("notes") String notes,
    @SerializedName("notify_customer") Boolean notifyCustomer,
    @SerializedName("override_rules") Boolean overrideRules) {
  /** A {@code TableReservationUpdate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String startsAt;
    private Long guests;
    private String tableId;
    private String areaId;
    private String notes;
    private Boolean notifyCustomer;
    private Boolean overrideRules;

    private Builder() {}

    /** When they come now, in ISO 8601. */
    public Builder startsAt(String startsAt) {
      this.startsAt = startsAt;
      return this;
    }

    public Builder guests(long guests) {
      this.guests = guests;
      return this;
    }

    /** Another table for them; {@code null} leaves it for when they come. */
    public Builder tableId(String tableId) {
      this.tableId = tableId;
      return this;
    }

    /** Another part of the room; {@code null} is any. */
    public Builder areaId(String areaId) {
      this.areaId = areaId;
      return this;
    }

    /** What they asked for; {@code null} clears it. */
    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    /** Whether a customer whose time changed is told on WhatsApp. Left out, they are. */
    public Builder notifyCustomer(boolean notifyCustomer) {
      this.notifyCustomer = notifyCustomer;
      return this;
    }

    /**
     * For a system the team operates: {@code true} reserves as the team can, over a full room,
     * outside the hours and past what customers may reserve on their own. Left out, {@code false}.
     */
    public Builder overrideRules(boolean overrideRules) {
      this.overrideRules = overrideRules;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableReservationUpdate build() {
      return new TableReservationUpdate(
          startsAt,
          guests,
          tableId,
          areaId,
          notes,
          notifyCustomer,
          overrideRules);
    }
  }
}
