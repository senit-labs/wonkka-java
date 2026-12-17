// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt A moment in UTC, in ISO 8601.
 * @param professionalIds Who is free at that time, for a service that needs a professional; empty
 *     otherwise.
 * @param resourceIds The units free at that time, for a service booked by unit; empty otherwise.
 */
public record AvailabilitySlotsItem(
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("professional_ids") List<String> professionalIds,
    @SerializedName("resource_ids") List<String> resourceIds) {}
