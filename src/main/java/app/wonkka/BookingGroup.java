// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Several bookings made in one request.
 *
 * @param object Always {@code booking_group}.
 * @param bookings The bookings made, in the order they were sent.
 * @param rejected The bookings that were not made while others of the group were: one that lost its
 *     time to someone else just then, or that a rule checked only when it is made refused (its
 *     discount code, its payment ahead). The answer is still a 200. Empty almost always.
 */
public record BookingGroup(
    @SerializedName("object") String object,
    @SerializedName("bookings") List<Booking> bookings,
    @SerializedName("rejected") List<BookingGroupRejectedItem> rejected) {}
