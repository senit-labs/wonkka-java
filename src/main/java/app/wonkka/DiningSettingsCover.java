// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

public record DiningSettingsCover(
    @SerializedName("name") String name,
    @SerializedName("price") Money price,
    @SerializedName("note") String note) {}
