// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

public record TableReservationCustomer(
    @SerializedName("id") String id,
    @SerializedName("external_id") String externalId,
    @SerializedName("name") String name,
    @SerializedName("phone") String phone) {}
