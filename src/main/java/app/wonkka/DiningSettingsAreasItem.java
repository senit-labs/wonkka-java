// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param bookable Whether a customer may ask to sit there.
 */
public record DiningSettingsAreasItem(
    @SerializedName("id") String id,
    @SerializedName("name") String name,
    @SerializedName("outdoors") boolean outdoors,
    @SerializedName("covered") boolean covered,
    @SerializedName("heated") boolean heated,
    @SerializedName("bookable") boolean bookable) {}
