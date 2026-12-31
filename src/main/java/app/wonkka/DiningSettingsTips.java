// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param suggested Whether a tip is suggested when a table is charged.
 * @param percents The percentages suggested, none of them chosen.
 * @param minimumPercent The least a tip must be, where the country's law sets one: a payment with
 *     less is refused. Null elsewhere.
 */
public record DiningSettingsTips(
    @SerializedName("suggested") boolean suggested,
    @SerializedName("percents") List<Long> percents,
    @SerializedName("minimum_percent") Long minimumPercent) {}
