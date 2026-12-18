// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * That a customer has a record: which, from when and until when. What it says, its files and its
 * signature are never part of the API.
 *
 * @param object Always {@code customer_record}.
 * @param customer Whose it is. Their name and phone are read from {@code GET /customers/{id}}, with
 *     its own scope.
 * @param attendeeName Who it is about, when it is someone the customer books for, such as their
 *     son. Null: the customer themselves.
 * @param type The record type.
 * @param bookingId The visit it was written for, when there is one.
 * @param standing One of {@code valid}, {@code expiring}, {@code expired}.
 * @param signed Whether it was signed. A signed record never changes.
 * @param filledByCustomer Whether the customer filled it in from a link.
 * @param recordedAt The date on the record.
 * @param expiresAt When it stops being valid. Null: never.
 * @param createdAt A moment in UTC, in ISO 8601.
 */
public record CustomerRecord(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("customer") CustomerRecordCustomer customer,
    @SerializedName("attendee_name") String attendeeName,
    @SerializedName("type") CustomerRecordType type,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("standing") String standing,
    @SerializedName("signed") boolean signed,
    @SerializedName("filled_by_customer") boolean filledByCustomer,
    @SerializedName("recorded_at") String recordedAt,
    @SerializedName("expires_at") String expiresAt,
    @SerializedName("created_at") String createdAt) {}
