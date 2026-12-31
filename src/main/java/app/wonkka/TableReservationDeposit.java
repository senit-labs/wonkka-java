// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param paid What the business collected and still keeps, online or by hand: everything collected
 *     less {@code refunded}.
 * @param refunded What was given back to the customer, of what they had paid.
 * @param balance What is still owed: {@code total} less everything collected, which is {@code paid}
 *     plus {@code refunded}, and never below 0. A refund does not reopen the debt: paid in full and
 *     then refunded in full, it reads {@code paid} 0, {@code refunded} the total and {@code
 *     balance} 0.
 */
public record TableReservationDeposit(
    @SerializedName("total") Money total,
    @SerializedName("paid") Money paid,
    @SerializedName("refunded") Money refunded,
    @SerializedName("balance") Money balance) {}
