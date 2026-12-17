// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A customer's answer to a satisfaction survey.
 *
 * @param object Always {@code survey_response}.
 * @param kind {@code service} asks how a visit or an order went; {@code agent} asks whether
 *     chatting with the assistant helped. One of {@code service}, {@code agent}.
 * @param rating What the customer tapped: {@code great}, {@code good} or {@code poor} for a {@code
 *     service} survey; {@code helpful} or {@code unhelpful} for an {@code agent} one. One of {@code
 *     great}, {@code good}, {@code poor}, {@code helpful}, {@code unhelpful}.
 * @param comment What they wrote after rating, when they did.
 * @param subject What the question named, as the customer read it.
 * @param about What the survey asked about: one entry per visit or order it covered. Empty for an
 *     {@code agent} survey.
 * @param conversationId The conversation the customer answered in.
 * @param askedAt A moment in UTC, in ISO 8601.
 * @param respondedAt A moment in UTC, in ISO 8601.
 */
public record SurveyResponse(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("kind") String kind,
    @SerializedName("rating") String rating,
    @SerializedName("comment") String comment,
    @SerializedName("subject") String subject,
    @SerializedName("customer") SurveyResponseCustomer customer,
    @SerializedName("about") List<SurveyResponseAboutItem> about,
    @SerializedName("conversation_id") String conversationId,
    @SerializedName("asked_at") String askedAt,
    @SerializedName("responded_at") String respondedAt) {}
