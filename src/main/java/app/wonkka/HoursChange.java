// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A week of hours the location, or one professional, keeps from one date until another, or for
 * good, in place of the usual week (summer hours). On a date two of the same owner cover, the one
 * that starts last holds. On the dates of one of the location's, professionals and units work only
 * what it leaves open of their own hours.
 *
 * @param object Always {@code hours_change}.
 * @param scope Whose hours it changes: the location's or one professional's. One of {@code
 *     location}, {@code professional}.
 * @param startsOn The first day it holds, as {@code YYYY-MM-DD} in the location's time zone.
 * @param hours The week it keeps on those days, in place of the usual one. A day of the week with
 *     no stretch is closed.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record HoursChange(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("scope") String scope,
    @SerializedName("professional") HoursChangeProfessional professional,
    @SerializedName("starts_on") String startsOn,
    @SerializedName("ends_on") String endsOn,
    @SerializedName("name") String name,
    @SerializedName("hours") List<HoursChangeHoursItem> hours,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
