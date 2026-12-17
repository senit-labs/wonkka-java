// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param index The position of the booking in {@code items}, from 0.
 * @param detail Why it was not made, in the workspace's language.
 */
public record BookingGroupRejectedItem(
    @SerializedName("index") long index,
    @SerializedName("detail") String detail) {}
