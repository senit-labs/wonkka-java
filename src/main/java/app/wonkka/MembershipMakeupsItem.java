// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param classSessionId The class they missed: one they skipped, or one the business closed or
 *     cancelled. Send it as {@code makeup_of_class_session_id} when enrolling them in another.
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param makeupUntil They have to take another class before then.
 */
public record MembershipMakeupsItem(
    @SerializedName("class_session_id") String classSessionId,
    @SerializedName("service") MembershipMakeupsItemService service,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("makeup_until") String makeupUntil) {}
