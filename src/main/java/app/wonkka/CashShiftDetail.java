// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A till shift with what it took by each way of paying and by what it paid, and the cash moved by
 * hand.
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
 * @param byMethod What the shift took by each way of paying: as it was counted once closed, as it
 *     is now while open. {@code mercado_pago}, {@code cresium} and {@code stripe} are payments the
 *     buyer made live on screen through the business's Mercado Pago, Cresium or Stripe account (QR,
 *     checkout link, CVU transfer); they never count as cash in the drawer.
 * @param byOrigin What the shift took by what it paid: as it was counted once closed, as it is now
 *     while open.
 * @param cashIn Cash the team added by hand.
 * @param cashOut Cash the team took out by hand.
 * @param movements Cash added or taken out by hand, newest first.
 */
public record CashShiftDetail(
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
    @SerializedName("notes") String notes,
    @SerializedName("by_method") List<CashShiftDetailByMethodItem> byMethod,
    @SerializedName("by_origin") List<CashShiftDetailByOriginItem> byOrigin,
    @SerializedName("cash_in") Money cashIn,
    @SerializedName("cash_out") Money cashOut,
    @SerializedName("movements") List<CashShiftDetailMovementsItem> movements) {}
