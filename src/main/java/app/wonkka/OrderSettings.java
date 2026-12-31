// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * How a location takes orders.
 *
 * @param object Always {@code order_settings}.
 * @param fulfillmentModes The ways an order reaches the customer here. One of {@code pickup},
 *     {@code delivery}, {@code shipping}.
 * @param defaultFulfillmentMode The one an order takes when it names none. One of {@code pickup},
 *     {@code delivery}, {@code shipping}.
 * @param sameDayOnly Whether orders are only taken for today; otherwise they can be scheduled for a
 *     later day.
 * @param deliveryFee What a delivery costs where a zone or a slot does not say otherwise.
 * @param minimumOrder What a delivery's products must add up to; null is no minimum. A zone may set
 *     its own.
 * @param freeDeliveryFrom From what amount of products the delivery is free; null is never.
 * @param paymentMethods The ways an order can be paid here. {@code cash} is paid when it is picked
 *     up or delivered, never for a shipment. One of {@code online}, {@code online_transfer}, {@code
 *     bank_transfer}, {@code cash}.
 * @param menuHours Parts of the catalog only sold at some hours, on the location's clock. A product
 *     in several is sold during each; one in none, at any time.
 * @param intake Whether orders are being taken right now.
 */
public record OrderSettings(
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("fulfillment_modes") List<String> fulfillmentModes,
    @SerializedName("default_fulfillment_mode") String defaultFulfillmentMode,
    @SerializedName("same_day_only") boolean sameDayOnly,
    @SerializedName("delivery_fee") Money deliveryFee,
    @SerializedName("minimum_order") Money minimumOrder,
    @SerializedName("free_delivery_from") Money freeDeliveryFrom,
    @SerializedName("payment_methods") List<String> paymentMethods,
    @SerializedName("menu_hours") List<OrderSettingsMenuHoursItem> menuHours,
    @SerializedName("intake") OrderSettingsIntake intake) {}
