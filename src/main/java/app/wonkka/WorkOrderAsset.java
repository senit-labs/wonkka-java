// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

public record WorkOrderAsset(
    @SerializedName("id") String id,
    @SerializedName("title") String title,
    @SerializedName("kind") String kind) {}
