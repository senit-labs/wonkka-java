// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param effectiveOn The day it holds from, as {@code YYYY-MM-DD} in the location's time zone.
 */
public record ClassServiceScheduledPrice(
    @SerializedName("price") Money price,
    @SerializedName("effective_on") String effectiveOn) {}
