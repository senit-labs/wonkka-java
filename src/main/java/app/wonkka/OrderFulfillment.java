// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param mode How it reaches the customer; {@code dine_in} is eaten at a table of the location. One
 *     of {@code pickup}, {@code delivery}, {@code shipping}, {@code dine_in}.
 * @param status Where the order is on its way to the customer. One of {@code pending}, {@code
 *     accepted}, {@code preparing}, {@code ready}, {@code delivering}, {@code delivered}, {@code
 *     canceled}.
 * @param scheduledFor When the customer asked for it; null is as soon as possible.
 * @param coordinates Where it goes on the map, when the customer shared their location on WhatsApp.
 *     Null when only an address was written.
 * @param notes Floor, apartment and what the courier needs to know.
 * @param deliveryWindow The window the delivery goes in, for a business that delivers at set times.
 *     Null for any other order.
 */
public record OrderFulfillment(
    @SerializedName("mode") String mode,
    @SerializedName("status") String status,
    @SerializedName("scheduled_for") String scheduledFor,
    @SerializedName("address") String address,
    @SerializedName("coordinates") OrderFulfillmentCoordinates coordinates,
    @SerializedName("notes") String notes,
    @SerializedName("delivery_window") OrderFulfillmentDeliveryWindow deliveryWindow) {}
