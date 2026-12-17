// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Who the business is talking to.
 *
 * @param name How the panel names the chat: the name the business saved the contact under, else the
 *     customer's name, their WhatsApp profile name or their number.
 * @param phone In E.164 format. Null when WhatsApp hides it.
 */
public record ConversationContact(
    @SerializedName("name") String name,
    @SerializedName("phone") String phone) {}
