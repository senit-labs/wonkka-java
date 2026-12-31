// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * What the people at a table owe, from when they sit until they leave.
 *
 * @param object Always {@code table_bill}.
 * @param status {@code open} while people are at the table; {@code closed} once it was freed. One
 *     of {@code open}, {@code closed}.
 * @param table Where they sit. Null for a bill at no table, as one kept at the bar.
 * @param name Who it is for, when it was opened at no table. It stays once they sit down.
 * @param guests People at the table. Null until someone says.
 * @param exemptGuests Of them, those who pay no cover charge, such as children.
 * @param waiters Who serves it, the first one first.
 * @param orders The orders on it, oldest first, without the cancelled ones. Read one's items with
 *     {@code GET /orders/{id}}.
 * @param discountCode The discount code all its orders are priced with.
 * @param total What its orders add up to, cover charge included.
 * @param paid What was collected of it, less what was given back.
 * @param balance What is still owed.
 * @param tips What was left as a tip. It is never part of {@code total}.
 * @param call They asked for someone at the table, and for what. Null once attended.
 * @param billRequestedAt When they asked for the bill.
 * @param openedAt A moment in UTC, in ISO 8601.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt When the bill itself last changed. Its orders and their payments keep their own.
 */
public record TableBill(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("table") TableBillTable table,
    @SerializedName("name") String name,
    @SerializedName("guests") Long guests,
    @SerializedName("exempt_guests") long exemptGuests,
    @SerializedName("waiters") List<TableBillWaitersItem> waiters,
    @SerializedName("orders") List<TableBillOrdersItem> orders,
    @SerializedName("discount_code") String discountCode,
    @SerializedName("total") Money total,
    @SerializedName("paid") Money paid,
    @SerializedName("balance") Money balance,
    @SerializedName("tips") Money tips,
    @SerializedName("call") TableBillCall call,
    @SerializedName("bill_requested_at") String billRequestedAt,
    @SerializedName("opened_at") String openedAt,
    @SerializedName("closed_at") String closedAt,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
