// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Someone of the team who attends bookings.
 *
 * @param object Always {@code professional}.
 * @param alternateNames Other names customers call this person by; the WhatsApp assistant
 *     understands them and its search finds the person by any of them. Up to 8, 40 characters each.
 * @param avatarUrl Their photo, when they have one.
 * @param status {@code active} takes bookings; {@code inactive} is on leave and takes none for now;
 *     {@code archived} no longer works there. One of {@code active}, {@code inactive}, {@code
 *     archived}.
 * @param serviceIds The services this person attends.
 * @param workingHours The hours they usually work each week, in the location's time zone: their own
 *     when they have any, else the location's. Their hours changes ({@code GET /hours-changes})
 *     replace them on their dates, and on the dates of one of the location's they work only what it
 *     leaves open. {@code GET /services/{id}/availability} reads all of it.
 */
public record Professional(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("name") String name,
    @SerializedName("alternate_names") List<String> alternateNames,
    @SerializedName("avatar_url") String avatarUrl,
    @SerializedName("status") String status,
    @SerializedName("service_ids") List<String> serviceIds,
    @SerializedName("working_hours") List<ProfessionalWorkingHoursItem> workingHours) {}
