// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param type One of {@code order}, {@code booking}, {@code enrollment}, {@code membership}, {@code
 *     work_order}, {@code table_reservation}.
 */
public record LiveChargePays(
    @SerializedName("type") String type,
    @SerializedName("id") String id) {}
