// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param reason {@code intake_paused}: the business is not taking orders now. {@code
 *     below_minimum}: what goes to an address adds up to less than the minimum. {@code off_menu}:
 *     something in it is only sold at other hours ({@code menu_hours} in the order settings). One
 *     of {@code intake_paused}, {@code below_minimum}, {@code off_menu}.
 * @param detail The reason as {@code order.rejected} would say it, in the workspace's language.
 */
public record OrderQuoteBlockedByItem(
    @SerializedName("reason") String reason,
    @SerializedName("detail") String detail) {}
