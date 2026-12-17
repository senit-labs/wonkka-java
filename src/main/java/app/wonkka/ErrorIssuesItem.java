// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param path The parameter or field that is wrong.
 */
public record ErrorIssuesItem(
    @SerializedName("path") String path,
    @SerializedName("message") String message) {}
