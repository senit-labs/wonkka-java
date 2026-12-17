// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A contact's WhatsApp chat with the business as the panel's inbox lists it: who has it and whether
 * it waits for a person. What was said is under its messages.
 *
 * @param object Always {@code conversation}.
 * @param customer The customer the contact is. Null while they are not one yet.
 * @param contact Who the business is talking to.
 * @param status {@code automated} while the assistant answers, {@code handoff} once it is the
 *     team's (the assistant asked for a person, or someone took it), and {@code resolved} after the
 *     team closed it. A resolved conversation the customer writes to again is {@code automated}
 *     again. One of {@code automated}, {@code handoff}, {@code resolved}.
 * @param handledBy Who answers the customer right now. {@code team} while a person holds the
 *     conversation, and always where the assistant is switched off. One of {@code assistant},
 *     {@code team}.
 * @param heldBy The person of the team who took the conversation in the panel. Null when nobody
 *     did.
 * @param holdUntil Until when the assistant stays out of the conversation; it moves on with each
 *     reply of the team. Null when there is no hold.
 * @param handoffReason Why the conversation waits for a person nobody has taken yet: the customer
 *     {@code requested} one, a {@code failure} on our side, they tapped to {@code reschedule} or
 *     {@code cancel} while a person had the chat, or what they asked went {@code unanswered}. Null
 *     otherwise. One of {@code requested}, {@code failure}, {@code reschedule}, {@code cancel},
 *     {@code unanswered}.
 * @param responsible Who follows the case until it is resolved. Unlike {@code held_by}, it does not
 *     end with the hold.
 * @param labels The labels the team put on the contact.
 * @param unread How many of the customer's messages the person who created the API key has not read
 *     in the panel yet, up to 100. Null inside an event, which nobody in particular reads.
 * @param serviceWindowOpen Whether the customer wrote in the last 24 hours. Only then does WhatsApp
 *     take a free-text message, so only then can one be sent here.
 * @param serviceWindowClosesAt When that window closes. Null when it is closed.
 * @param lastMessageAt When the conversation last moved.
 * @param lastMessageFrom Who sent the last message, when it is known. One of {@code customer},
 *     {@code assistant}, {@code team}.
 */
public record Conversation(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("customer") ConversationCustomer customer,
    @SerializedName("contact") ConversationContact contact,
    @SerializedName("status") String status,
    @SerializedName("handled_by") String handledBy,
    @SerializedName("held_by") ConversationHeldBy heldBy,
    @SerializedName("hold_until") String holdUntil,
    @SerializedName("handoff_reason") String handoffReason,
    @SerializedName("responsible") ConversationResponsible responsible,
    @SerializedName("labels") List<ConversationLabelsItem> labels,
    @SerializedName("unread") Long unread,
    @SerializedName("service_window_open") boolean serviceWindowOpen,
    @SerializedName("service_window_closes_at") String serviceWindowClosesAt,
    @SerializedName("last_message_at") String lastMessageAt,
    @SerializedName("last_message_from") String lastMessageFrom) {}
