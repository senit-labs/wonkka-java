// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param origin What was paid: {@code sale} a counter sale, {@code order} an order placed
 *     elsewhere, {@code appointment} a booking, {@code rental} a rented resource, {@code class} a
 *     class, {@code membership} a membership fee, {@code other} a payment asked for on its own. One
 *     of {@code sale}, {@code order}, {@code appointment}, {@code rental}, {@code class}, {@code
 *     membership}, {@code other}.
 * @param count How many things were paid.
 */
public record CashShiftDetailByOriginItem(
    @SerializedName("origin") String origin,
    @SerializedName("amount") Money amount,
    @SerializedName("count") long count) {}
