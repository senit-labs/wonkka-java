// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param everyReading Needs {@code every_months} too.
 */
public record AssetMaintenance(
    @SerializedName("every_months") Long everyMonths,
    @SerializedName("every_reading") Long everyReading) {}
