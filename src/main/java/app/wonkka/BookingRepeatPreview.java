// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * The dates a booking can be repeated on. Nothing is booked.
 *
 * @param object Always {@code booking_repeat_preview}.
 * @param bookingId The booking repeated.
 * @param dates Each date asked for, in order.
 */
public record BookingRepeatPreview(
    @SerializedName("object") String object,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("dates") List<BookingRepeatPreviewDatesItem> dates) {}
