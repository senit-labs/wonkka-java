// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A link a customer fills in a record from.
 *
 * @param object Always {@code record_request}.
 * @param customer Whose it is. Their name and phone are read from {@code GET /customers/{id}}, with
 *     its own scope.
 * @param attendeeName Who it is about, when it is someone the customer books for, such as their
 *     son. Null: the customer themselves.
 * @param type The record type.
 * @param status {@code open} waits for the customer; {@code completed} was answered; {@code
 *     expired} ran past {@code expires_at}; {@code canceled} was called off. One of {@code open},
 *     {@code completed}, {@code expired}, {@code canceled}.
 * @param url The page where the customer fills in and signs the record. Whoever has it can answer
 *     for them: give it to the customer alone. Null once it is not {@code open}.
 * @param delivery With {@code send}: {@code queued} is on its way on WhatsApp; {@code not_sent}
 *     could not go (the customer has no WhatsApp here or opted out, or the business turned that
 *     message off), so give them the {@code url} yourself. Null when it was not asked to be sent.
 *     One of {@code queued}, {@code not_sent}.
 * @param expiresAt A moment in UTC, in ISO 8601.
 * @param createdAt A moment in UTC, in ISO 8601.
 */
public record RecordRequest(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("customer") RecordRequestCustomer customer,
    @SerializedName("attendee_name") String attendeeName,
    @SerializedName("type") RecordRequestType type,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("status") String status,
    @SerializedName("url") String url,
    @SerializedName("delivery") String delivery,
    @SerializedName("expires_at") String expiresAt,
    @SerializedName("created_at") String createdAt) {}
