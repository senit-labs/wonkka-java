// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param details How to find or enter it: the floor, the doorbell.
 */
public record BookingVisit(
    @SerializedName("address") String address,
    @SerializedName("details") String details,
    @SerializedName("latitude") Double latitude,
    @SerializedName("longitude") Double longitude) {}
