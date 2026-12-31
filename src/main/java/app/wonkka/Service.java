// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Something customers book a time for.
 *
 * @param object Always {@code service}.
 * @param externalId Your own code for the service, when it has one. Unique in the location. Use it
 *     to address the service as {@code ext:&lt;external_id&gt;}.
 * @param kind An appointment with the business, or something it rents out. One of {@code
 *     appointment}, {@code rental}.
 * @param alternateNames Other names customers use for it; the WhatsApp assistant understands them
 *     and its search finds it by them. Up to 8, 40 characters each.
 * @param place Where it is given: {@code business}, the customer comes; {@code customer}, the
 *     business goes to the customer's address, which {@code createBooking} then asks for in {@code
 *     visit}. One of {@code business}, {@code customer}.
 * @param bookable Whether customers can book it now: false once it is switched off or left without
 *     a price. Lists return only bookable services; an event's data may carry one that is not.
 * @param imageUrl The service's photo, when it has one.
 * @param durationMinutes How long a booking of it lasts. 1440 for a rental by dates: {@code
 *     rental_terms} says how it is sold.
 * @param rentalTerms Set when it is rented by dates: it is booked by dates ({@code rental_starts}
 *     of its availability, {@code stay_units} of a booking) and not by the hour. Null for an
 *     appointment or a rental by the hour.
 * @param price What it costs. With {@code rental_terms}, what one period of its {@code unit} costs;
 *     the ones in {@code other_rates} have their own price.
 * @param scheduledPrice The next list price the business scheduled, which a booking for that day or
 *     later already pays. Null when none is scheduled.
 * @param prepayment What the business asks ahead to hold a time of this service.
 * @param paymentMethods The ways a customer can pay ahead at this location: what {@code
 *     payment_method} takes when creating a booking. Empty when the location takes no payment
 *     ahead. One of {@code online}, {@code online_transfer}, {@code bank_transfer}.
 * @param cancellation The service's cancellation policy.
 * @param requiresProfessional Whether a booking must say who attends it: send a {@code
 *     professional_id} when creating one.
 * @param requiresResource Whether a booking takes one of the service's units. Send a {@code
 *     resource_id} to choose it; left out, the first free one is given.
 * @param resources The units of the service that can be booked (courts, rooms); empty when it has
 *     none.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Service(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("external_id") String externalId,
    @SerializedName("kind") String kind,
    @SerializedName("name") String name,
    @SerializedName("alternate_names") List<String> alternateNames,
    @SerializedName("place") String place,
    @SerializedName("bookable") boolean bookable,
    @SerializedName("description") String description,
    @SerializedName("image_url") String imageUrl,
    @SerializedName("category") ServiceCategory category,
    @SerializedName("duration_minutes") Long durationMinutes,
    @SerializedName("rental_terms") RentalTerms rentalTerms,
    @SerializedName("price") Money price,
    @SerializedName("scheduled_price") ServiceScheduledPrice scheduledPrice,
    @SerializedName("prepayment") ServicePrepayment prepayment,
    @SerializedName("payment_methods") List<String> paymentMethods,
    @SerializedName("cancellation") ServiceCancellation cancellation,
    @SerializedName("requires_professional") boolean requiresProfessional,
    @SerializedName("requires_resource") boolean requiresResource,
    @SerializedName("resources") List<ServiceResourcesItem> resources,
    @SerializedName("updated_at") String updatedAt) {}
