// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param object Always {@code hours_change}.
 */
public record HoursChangeDeleted(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("deleted") boolean deleted) {}
