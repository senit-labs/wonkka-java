// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param type One of {@code booking}, {@code rental}, {@code class}, {@code order}.
 * @param bookingId The booking or rental it is about.
 * @param enrollmentId The class enrollment it is about.
 * @param orderId The order it is about.
 * @param endedAt When the visit ended or the order was delivered.
 */
public record SurveyResponseAboutItem(
    @SerializedName("type") String type,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("enrollment_id") String enrollmentId,
    @SerializedName("order_id") String orderId,
    @SerializedName("service") SurveyResponseAboutItemService service,
    @SerializedName("professional") SurveyResponseAboutItemProfessional professional,
    @SerializedName("ended_at") String endedAt) {}
