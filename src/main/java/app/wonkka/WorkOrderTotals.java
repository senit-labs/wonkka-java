// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Its money. It is collected and invoiced like an order: its payments name it in {@code pays}.
 *
 * @param approved What the customer approved: what is charged.
 * @param balance What is left to pay of {@code approved}.
 */
public record WorkOrderTotals(
    @SerializedName("approved") Money approved,
    @SerializedName("pending") Money pending,
    @SerializedName("declined") Money declined,
    @SerializedName("paid") Money paid,
    @SerializedName("balance") Money balance) {}
