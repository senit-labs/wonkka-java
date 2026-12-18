// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param type The record type.
 * @param required Whether a booking or the door asks for it.
 * @param standing {@code missing}: never given. {@code valid}. {@code expiring}: valid, with 15
 *     days or less left. {@code expired}. Null for a type written on each visit, which nobody owes.
 *     One of {@code missing}, {@code valid}, {@code expiring}, {@code expired}.
 * @param expiresAt When the one that lasts longest stops being valid, or stopped. Null when there
 *     is none or it never expires.
 * @param openRequest The link the customer has and did not answer yet, if any. {@code POST
 *     /record-requests} gives its {@code url} again.
 */
public record CustomerRecordStandingTypesItem(
    @SerializedName("type") CustomerRecordStandingTypesItemType type,
    @SerializedName("required") boolean required,
    @SerializedName("standing") String standing,
    @SerializedName("expires_at") String expiresAt,
    @SerializedName("open_request") CustomerRecordStandingTypesItemOpenRequest openRequest) {}
