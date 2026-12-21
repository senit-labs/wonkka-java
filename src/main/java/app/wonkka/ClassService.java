// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A group class of the catalog, with what a seat costs.
 *
 * @param object Always {@code class_service}.
 * @param alternateNames Other names customers use for it; the WhatsApp assistant understands them
 *     and its search finds it by them. Up to 8, 40 characters each.
 * @param capacity How many people a session takes, unless one says otherwise.
 * @param price What a single class costs today.
 * @param trialPrice What a trial class costs. Null when the class offers none.
 * @param scheduledPrice The next list price the business scheduled, which a class for that day or
 *     later already costs. Null when none is scheduled.
 * @param requiresProfessional Whether a session must have someone assigned to give it.
 * @param professionals Who can give the class.
 * @param active Whether the business still offers it.
 */
public record ClassService(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("name") String name,
    @SerializedName("alternate_names") List<String> alternateNames,
    @SerializedName("description") String description,
    @SerializedName("duration_minutes") Long durationMinutes,
    @SerializedName("capacity") Long capacity,
    @SerializedName("price") Money price,
    @SerializedName("trial_price") Money trialPrice,
    @SerializedName("scheduled_price") ClassServiceScheduledPrice scheduledPrice,
    @SerializedName("requires_professional") boolean requiresProfessional,
    @SerializedName("professionals") List<ClassServiceProfessionalsItem> professionals,
    @SerializedName("active") boolean active) {}
