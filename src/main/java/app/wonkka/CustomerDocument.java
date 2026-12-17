// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

public record CustomerDocument(
    @SerializedName("type") String type,
    @SerializedName("number") String number) {}
