// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param time The same, on the location's clock.
 * @param available Whether a table for them is free and a customer may still reserve that time.
 */
public record TableAvailabilityTimesItem(
    @SerializedName("starts_at") String startsAt,
    @SerializedName("time") String time,
    @SerializedName("available") boolean available) {}
