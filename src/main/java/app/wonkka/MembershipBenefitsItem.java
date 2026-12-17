// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param kind One of {@code service}, {@code access}.
 * @param granted Uses given for the stretch. Null is unlimited.
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt A moment in UTC, in ISO 8601.
 */
public record MembershipBenefitsItem(
    @SerializedName("name") String name,
    @SerializedName("kind") String kind,
    @SerializedName("service_id") String serviceId,
    @SerializedName("granted") Long granted,
    @SerializedName("used") long used,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt) {}
