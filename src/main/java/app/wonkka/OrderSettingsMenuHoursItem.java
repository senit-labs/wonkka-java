// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param weekdays The days it runs on in the location's week, 0 being Sunday.
 */
public record OrderSettingsMenuHoursItem(
    @SerializedName("name") String name,
    @SerializedName("weekdays") List<Long> weekdays,
    @SerializedName("hours") OrderSettingsMenuHoursItemHours hours,
    @SerializedName("product_ids") List<String> productIds,
    @SerializedName("category_ids") List<String> categoryIds) {}
