// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A table of the dining room.
 *
 * @param object Always {@code table}.
 * @param name Its name or number, as the team and its QR say it.
 * @param seats How many people it sits.
 * @param area The part of the room it is in: a zone, the bar, or its floor when it is in none. Null
 *     when nothing says.
 * @param status What it needs now, the most urgent first: {@code new_order} has an order nobody
 *     accepted, {@code calling} asked for someone, {@code bill_requested} asked for the bill,
 *     {@code ready} has dishes to bring, {@code taken} is in use and needs nothing, and {@code
 *     free} has no open bill. One of {@code free}, {@code taken}, {@code new_order}, {@code
 *     calling}, {@code bill_requested}, {@code ready}.
 * @param billId Its open bill. Null while it is free.
 * @param nextReservationId The next reservation the team gave this table, when it is within three
 *     hours.
 * @param menuUrl The digital menu for this table, which its QR opens: an order sent from it goes on
 *     the table's bill. Null when the business has no site.
 */
public record DiningTable(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("name") String name,
    @SerializedName("seats") long seats,
    @SerializedName("floor") DiningTableFloor floor,
    @SerializedName("area") DiningTableArea area,
    @SerializedName("status") String status,
    @SerializedName("bill_id") String billId,
    @SerializedName("next_reservation_id") String nextReservationId,
    @SerializedName("menu_url") String menuUrl) {}
