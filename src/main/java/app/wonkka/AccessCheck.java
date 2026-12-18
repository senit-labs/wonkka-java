// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * The door's answer for one person, at one moment.
 *
 * @param id Send it as {@code access_check_id} to register the check-in.
 * @param object Always {@code access_check}.
 * @param allowed Whether the door opens for them now.
 * @param reasonCode Why. {@code membership_current} lets them in. {@code no_subscription}: not a
 *     member. {@code access_not_included}: their plan does not cover visits. {@code
 *     membership_not_started}: it starts later. {@code expired_membership}: the paid period ended,
 *     even while the plan's days to pay still run. {@code benefit_exhausted}: no visits left.
 *     {@code record_required}: the business asks for a record (a medical clearance, for example)
 *     they have not given or that expired. {@code inactive_subscription}: {@code past_due}, paused,
 *     cancelled, or held by a payment dispute. {@code customer_not_found}: nobody with that
 *     document or code. {@code ambiguous_document}: several customers share the document, so nobody
 *     is named. One of {@code membership_current}, {@code no_subscription}, {@code
 *     access_not_included}, {@code membership_not_started}, {@code expired_membership}, {@code
 *     benefit_exhausted}, {@code record_required}, {@code inactive_subscription}, {@code
 *     customer_not_found}, {@code ambiguous_document}.
 * @param customer Who it is. Null when nobody was found.
 * @param membership The membership that decided it. Null when the customer has none.
 * @param checkedAt A moment in UTC, in ISO 8601.
 */
public record AccessCheck(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("allowed") boolean allowed,
    @SerializedName("reason_code") String reasonCode,
    @SerializedName("customer") AccessCheckCustomer customer,
    @SerializedName("membership") Membership membership,
    @SerializedName("checked_at") String checkedAt) {}
