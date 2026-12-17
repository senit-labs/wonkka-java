// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * How often the plan is paid: every {@code count} {@code unit}s.
 *
 * @param unit One of {@code day}, {@code week}, {@code month}, {@code year}.
 */
public record MembershipInterval(
    @SerializedName("unit") String unit,
    @SerializedName("count") long count) {}
