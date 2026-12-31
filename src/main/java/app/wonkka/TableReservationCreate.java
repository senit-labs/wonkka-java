// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param externalId Your own id for the reservation. Sending the same one again makes nothing new
 *     and answers with the one already made, so a retry is safe.
 * @param customerId Who it is for: the customer's {@code id}, or {@code ext:} followed by your
 *     {@code external_id}. Create the customer first with {@code PUT /customers/{id}}.
 * @param startsAt When they come, in ISO 8601: one of the times of {@code GET /table-availability}.
 * @param tableId A table for them, from {@code GET /tables}. Left out, any that is free when they
 *     come.
 * @param areaId The part of the room they asked for, from {@code areas} of {@code GET
 *     /dining-settings}. Left out, any.
 * @param notes What they asked for.
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are.
 * @param overrideRules For a system the team operates: {@code true} reserves as the team can, over
 *     a full room, outside the hours and past what customers may reserve on their own. Left out,
 *     {@code false}.
 */
public record TableReservationCreate(
    @SerializedName("external_id") String externalId,
    @SerializedName("customer_id") String customerId,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("guests") long guests,
    @SerializedName("table_id") String tableId,
    @SerializedName("area_id") String areaId,
    @SerializedName("notes") String notes,
    @SerializedName("notify_customer") Boolean notifyCustomer,
    @SerializedName("override_rules") Boolean overrideRules) {
  /** A {@code TableReservationCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String externalId;
    private String customerId;
    private String startsAt;
    private Long guests;
    private String tableId;
    private String areaId;
    private String notes;
    private Boolean notifyCustomer;
    private Boolean overrideRules;

    private Builder() {}

    /**
     * Your own id for the reservation. Sending the same one again makes nothing new and answers
     * with the one already made, so a retry is safe.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /**
     * Who it is for: the customer's {@code id}, or {@code ext:} followed by your {@code
     * external_id}. Create the customer first with {@code PUT /customers/{id}}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    /** When they come, in ISO 8601: one of the times of {@code GET /table-availability}. */
    public Builder startsAt(String startsAt) {
      this.startsAt = startsAt;
      return this;
    }

    public Builder guests(long guests) {
      this.guests = guests;
      return this;
    }

    /** A table for them, from {@code GET /tables}. Left out, any that is free when they come. */
    public Builder tableId(String tableId) {
      this.tableId = tableId;
      return this;
    }

    /**
     * The part of the room they asked for, from {@code areas} of {@code GET /dining-settings}. Left
     * out, any.
     */
    public Builder areaId(String areaId) {
      this.areaId = areaId;
      return this;
    }

    /** What they asked for. */
    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    /** Whether the customer is told on WhatsApp. Left out, they are. */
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
    public TableReservationCreate build() {
      return new TableReservationCreate(
          externalId,
          Objects.requireNonNull(customerId, "customerId"),
          Objects.requireNonNull(startsAt, "startsAt"),
          Objects.requireNonNull(guests, "guests"),
          tableId,
          areaId,
          notes,
          notifyCustomer,
          overrideRules);
    }
  }
}
