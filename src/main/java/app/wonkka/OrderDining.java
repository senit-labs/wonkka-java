// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param table The table it is taken to. Null until they sit down, and on a bill at no table.
 * @param billId The table bill it is on. Null until they sit down.
 * @param reservationId The table reservation it was ordered ahead for.
 */
public record OrderDining(
    @SerializedName("table") OrderDiningTable table,
    @SerializedName("bill_id") String billId,
    @SerializedName("reservation_id") String reservationId) {}
