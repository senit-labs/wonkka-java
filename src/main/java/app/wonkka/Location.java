// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A place the business sells or works from.
 *
 * @param object Always {@code location}.
 * @param timezone IANA time zone of the location.
 * @param coordinates Where the location is on the map. Null when the business did not pick its
 *     address from the map.
 * @param paymentMethods The ways a customer can pay ahead here, as a write takes them in {@code
 *     payment_method}. {@code online} is a Mercado Pago checkout, {@code online_transfer} a bank
 *     transfer Wonkka confirms by itself, {@code bank_transfer} a transfer the team confirms, and
 *     {@code cash} an order paid when it is picked up or delivered. Empty when nothing is paid
 *     ahead. One of {@code online}, {@code online_transfer}, {@code bank_transfer}, {@code cash}.
 * @param paymentWindowMinutes How long a customer has to pay ahead for a booking, a class or an
 *     order before what was held for them is freed. Null when the location does not collect
 *     payments.
 * @param modules What the location has switched on that the owner's plan includes. An endpoint of a
 *     module that is off here answers with its {@code *.not_enabled} error. One of {@code
 *     reservations}, {@code rentals}, {@code classes}, {@code memberships}, {@code access}, {@code
 *     commerce}, {@code counter}, {@code dining}, {@code work_orders}, {@code records}, {@code
 *     payments}, {@code staff}, {@code resources}, {@code analytics}, {@code advanced_catalog},
 *     {@code satisfaction_surveys}, {@code automatic_printing}, {@code electronic_invoicing}.
 * @param createdAt A moment in UTC, in ISO 8601.
 */
public record Location(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("name") String name,
    @SerializedName("address") String address,
    @SerializedName("timezone") String timezone,
    @SerializedName("coordinates") LocationCoordinates coordinates,
    @SerializedName("payment_methods") List<String> paymentMethods,
    @SerializedName("payment_window_minutes") Long paymentWindowMinutes,
    @SerializedName("modules") List<String> modules,
    @SerializedName("created_at") String createdAt) {}
