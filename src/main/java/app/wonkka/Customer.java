// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Someone the business serves.
 *
 * @param object Always {@code customer}.
 * @param externalId Your own id for the customer. Unique in the workspace. Use it to address the
 *     customer as {@code ext:&lt;external_id&gt;}.
 * @param phone In E.164 format.
 * @param document The customer's identity document, when known.
 * @param whatsappOptedOut Whether the customer asked to stop receiving automated WhatsApp messages.
 * @param source Where the customer came from: they wrote on WhatsApp, the team added them in the
 *     panel ({@code dashboard}) or at the counter for a delivery, a spreadsheet import, this API,
 *     or Wonkka itself. One of {@code whatsapp}, {@code dashboard}, {@code counter}, {@code
 *     import}, {@code api}, {@code system}.
 * @param trialClassAvailable Whether the customer can still take a trial class ({@code kind:
 *     trial}), where a class offers one: they have not taken theirs and were never a member.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Customer(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("external_id") String externalId,
    @SerializedName("name") String name,
    @SerializedName("phone") String phone,
    @SerializedName("email") String email,
    @SerializedName("document") CustomerDocument document,
    @SerializedName("default_address") String defaultAddress,
    @SerializedName("whatsapp_opted_out") boolean whatsappOptedOut,
    @SerializedName("source") String source,
    @SerializedName("trial_class_available") boolean trialClassAvailable,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
