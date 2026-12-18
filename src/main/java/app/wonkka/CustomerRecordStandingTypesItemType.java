// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * The record type.
 *
 * @param name What the business calls it. Null when the type is {@code restricted}.
 * @param restricted Whether only some of the team may read its records. Its name then stays out of
 *     the API.
 */
public record CustomerRecordStandingTypesItemType(
    @SerializedName("id") String id,
    @SerializedName("name") String name,
    @SerializedName("restricted") boolean restricted) {}
