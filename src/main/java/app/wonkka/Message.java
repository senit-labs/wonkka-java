// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * One WhatsApp message of a conversation.
 *
 * @param object Always {@code message}.
 * @param direction {@code inbound} came from the customer, {@code outbound} went to them. One of
 *     {@code inbound}, {@code outbound}.
 * @param sender Who wrote it. One of {@code customer}, {@code assistant}, {@code team}.
 * @param author The person of the team who wrote it, when one did from the panel.
 * @param type WhatsApp's kind of message: {@code text}, {@code image}, {@code audio}, {@code
 *     video}, {@code document}, {@code interactive}, {@code template}, {@code reaction} and others.
 * @param text What it says, as the panel shows it: the text, a media file's caption, a reaction's
 *     emoji. Empty for media sent alone.
 * @param media The file it carries. Null for a text.
 * @param status How far it got, as WhatsApp reports it: {@code received} for an inbound one; {@code
 *     accepted}, {@code sent}, {@code delivered}, {@code read} or {@code failed} for an outbound
 *     one.
 * @param createdAt A moment in UTC, in ISO 8601.
 */
public record Message(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("conversation_id") String conversationId,
    @SerializedName("direction") String direction,
    @SerializedName("sender") String sender,
    @SerializedName("author") String author,
    @SerializedName("type") String type,
    @SerializedName("text") String text,
    @SerializedName("media") MessageMedia media,
    @SerializedName("status") String status,
    @SerializedName("created_at") String createdAt) {}
