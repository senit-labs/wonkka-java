// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param until When it comes back by itself. Null: once someone says it is back.
 */
public record ProductSoldOut(
    @SerializedName("until") String until) {}
