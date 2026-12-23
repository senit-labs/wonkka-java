// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param externalId Your own code for the service. It decides which service is updated; a new code
 *     creates one.
 * @param kind What a new service is: an appointment (the default) or something rented out, which
 *     one sent with {@code rental_terms} always is. A service never changes kind. One of {@code
 *     appointment}, {@code rental}.
 * @param name Required to create a service.
 * @param alternateNames Other names customers use for it; the WhatsApp assistant understands them
 *     and its search finds it by them. Up to 8, 40 characters each. The list replaces the one
 *     stored, without repeats or the name itself; send it empty to clear them. Left out, they stay
 *     as they are.
 * @param durationMinutes How long a booking of it lasts. Required to create a service. A rental by
 *     dates ({@code rental_terms}) does not need it.
 * @param price The list price, in the minor unit. Required to create a service. With {@code
 *     rental_terms}, it is the price of one period of its {@code unit}; the ones in {@code
 *     other_rates} have their own.
 * @param rentalTerms Set to rent it by dates instead of by the hour: a cabin, a car. The object
 *     replaces the terms the rental had, except {@code other_rates}, which stay when they are left
 *     out. {@code null} goes back to renting it by the hour and needs {@code duration_minutes}.
 *     Left out, nothing changes. Bookings already made stay as they are.
 * @param active {@code false} withdraws the service: it can no longer be booked, and its history
 *     stays. {@code true} brings it back.
 * @param requiresProfessional Whether a booking must say who attends it. The location needs at
 *     least one professional for it.
 * @param prepayment What the business asks ahead to hold a time of this service.
 */
public record ServiceWrite(
    @SerializedName("external_id") String externalId,
    @SerializedName("kind") String kind,
    @SerializedName("name") String name,
    @SerializedName("alternate_names") List<String> alternateNames,
    @SerializedName("description") String description,
    @SerializedName("duration_minutes") Long durationMinutes,
    @SerializedName("price") ServiceWritePrice price,
    @SerializedName("rental_terms") RentalTermsWrite rentalTerms,
    @SerializedName("active") Boolean active,
    @SerializedName("requires_professional") Boolean requiresProfessional,
    @SerializedName("prepayment") ServiceWritePrepayment prepayment) {
  /** A {@code ServiceWrite} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String externalId;
    private String kind;
    private String name;
    private List<String> alternateNames;
    private String description;
    private Long durationMinutes;
    private ServiceWritePrice price;
    private RentalTermsWrite rentalTerms;
    private Boolean active;
    private Boolean requiresProfessional;
    private ServiceWritePrepayment prepayment;

    private Builder() {}

    /**
     * Your own code for the service. It decides which service is updated; a new code creates one.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /**
     * What a new service is: an appointment (the default) or something rented out, which one sent
     * with {@code rental_terms} always is. A service never changes kind. One of {@code
     * appointment}, {@code rental}.
     */
    public Builder kind(String kind) {
      this.kind = kind;
      return this;
    }

    /** Required to create a service. */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Other names customers use for it; the WhatsApp assistant understands them and its search
     * finds it by them. Up to 8, 40 characters each. The list replaces the one stored, without
     * repeats or the name itself; send it empty to clear them. Left out, they stay as they are.
     */
    public Builder alternateNames(List<String> alternateNames) {
      this.alternateNames = alternateNames;
      return this;
    }

    public Builder description(String description) {
      this.description = description;
      return this;
    }

    /**
     * How long a booking of it lasts. Required to create a service. A rental by dates ({@code
     * rental_terms}) does not need it.
     */
    public Builder durationMinutes(long durationMinutes) {
      this.durationMinutes = durationMinutes;
      return this;
    }

    /**
     * The list price, in the minor unit. Required to create a service. With {@code rental_terms},
     * it is the price of one period of its {@code unit}; the ones in {@code other_rates} have their
     * own.
     */
    public Builder price(ServiceWritePrice price) {
      this.price = price;
      return this;
    }

    /**
     * Set to rent it by dates instead of by the hour: a cabin, a car. The object replaces the terms
     * the rental had, except {@code other_rates}, which stay when they are left out. {@code null}
     * goes back to renting it by the hour and needs {@code duration_minutes}. Left out, nothing
     * changes. Bookings already made stay as they are.
     */
    public Builder rentalTerms(RentalTermsWrite rentalTerms) {
      this.rentalTerms = rentalTerms;
      return this;
    }

    /**
     * {@code false} withdraws the service: it can no longer be booked, and its history stays.
     * {@code true} brings it back.
     */
    public Builder active(boolean active) {
      this.active = active;
      return this;
    }

    /**
     * Whether a booking must say who attends it. The location needs at least one professional for
     * it.
     */
    public Builder requiresProfessional(boolean requiresProfessional) {
      this.requiresProfessional = requiresProfessional;
      return this;
    }

    /** What the business asks ahead to hold a time of this service. */
    public Builder prepayment(ServiceWritePrepayment prepayment) {
      this.prepayment = prepayment;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ServiceWrite build() {
      return new ServiceWrite(
          Objects.requireNonNull(externalId, "externalId"),
          kind,
          name,
          alternateNames,
          description,
          durationMinutes,
          price,
          rentalTerms,
          active,
          requiresProfessional,
          prepayment);
    }
  }
}
