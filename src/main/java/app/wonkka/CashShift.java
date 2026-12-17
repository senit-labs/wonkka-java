// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A shift of the counter's till, from the cash it opened with to the cash counted at its close.
 *
 * @param object Always {@code cash_shift}.
 * @param status {@code open} while the till is taking money, {@code closed} once its cash was
 *     counted. One of {@code open}, {@code closed}.
 * @param openedAt A moment in UTC, in ISO 8601.
 * @param openedBy Who opened the till, by their name in the workspace.
 * @param openingCash The cash the till started with.
 * @param salesCount What the location was paid during the shift, one per thing paid: the counter's
 *     sales and charges, and the fees, bookings or classes recorded in cash, by card or otherwise,
 *     from the panel or through this API. A transfer recorded outside the counter is not in it: it
 *     is in the bank, not the drawer.
 * @param salesTotal What those payments took, every way of paying together.
 * @param expectedCash The cash there should be: opening cash, cash taken and cash added, less cash
 *     taken out. While open, as it is now.
 * @param countedCash The cash counted when the till was closed.
 * @param difference Counted less expected: above zero there was more cash than there should be,
 *     below zero less.
 * @param notes What the team wrote when closing, such as why cash was missing.
 */
public record CashShift(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("opened_at") String openedAt,
    @SerializedName("opened_by") String openedBy,
    @SerializedName("closed_at") String closedAt,
    @SerializedName("closed_by") String closedBy,
    @SerializedName("opening_cash") Money openingCash,
    @SerializedName("sales_count") long salesCount,
    @SerializedName("sales_total") Money salesTotal,
    @SerializedName("expected_cash") Money expectedCash,
    @SerializedName("counted_cash") Money countedCash,
    @SerializedName("difference") Money difference,
    @SerializedName("notes") String notes) {}
