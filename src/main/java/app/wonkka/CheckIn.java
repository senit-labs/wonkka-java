// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * One entry of a customer to a location.
 *
 * @param object Always {@code check_in}.
 * @param status {@code valid} came in with their membership; {@code override} was let in by the
 *     team though the door refused; {@code voided} was set aside and never counted. One of {@code
 *     valid}, {@code override}, {@code voided}.
 * @param membershipId The membership the visit counts on, when there is one.
 * @param checkedInAt A moment in UTC, in ISO 8601.
 */
public record CheckIn(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("customer") CheckInCustomer customer,
    @SerializedName("membership_id") String membershipId,
    @SerializedName("access_check_id") String accessCheckId,
    @SerializedName("override_reason") String overrideReason,
    @SerializedName("checked_in_at") String checkedInAt) {}
