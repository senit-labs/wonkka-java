// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param object Always {@code block}.
 */
public record BlockDeleted(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("deleted") boolean deleted) {}
