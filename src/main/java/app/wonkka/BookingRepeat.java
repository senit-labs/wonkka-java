// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A booking repeated on other dates, date by date.
 *
 * @param object Always {@code booking_repeat}.
 * @param bookingId The booking repeated.
 * @param dates Each date asked for, in order.
 */
public record BookingRepeat(
    @SerializedName("object") String object,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("dates") List<BookingRepeatDatesItem> dates) {}
