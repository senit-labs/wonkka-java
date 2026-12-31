// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * A table kept for a customer.
 *
 * @param object Always {@code table_reservation}.
 * @param reference Its number, as the business and the customer read it.
 * @param externalId Your own id for it, when your system made it. Use it to address the reservation
 *     as {@code ext:&lt;external_id&gt;}.
 * @param status {@code awaiting_deposit} waits for the customer to pay to keep the table, until
 *     {@code expires_at}; {@code confirmed} keeps it; {@code seated} arrived; {@code no_show} did
 *     not come; {@code canceled} will not happen. One of {@code awaiting_deposit}, {@code
 *     confirmed}, {@code seated}, {@code no_show}, {@code canceled}.
 * @param startsAt A moment in UTC, in ISO 8601.
 * @param endsAt Until when the table is kept for them.
 * @param table The table the team gave them. Null: any that is free when they come.
 * @param area The part of the room they asked for. Null: any.
 * @param deposit What they pay to keep the table, taken off their bill. Null when nothing was
 *     asked.
 * @param billId The table bill opened when they sat down.
 * @param source Where it came from: WhatsApp, the panel ({@code dashboard}) or this API, mostly.
 *     One of {@code whatsapp}, {@code dashboard}, {@code counter}, {@code import}, {@code api},
 *     {@code system}.
 * @param expiresAt Until when the deposit can be paid.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record TableReservation(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("reference") String reference,
    @SerializedName("external_id") String externalId,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("customer") TableReservationCustomer customer,
    @SerializedName("guests") long guests,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("table") TableReservationTable table,
    @SerializedName("area") TableReservationArea area,
    @SerializedName("notes") String notes,
    @SerializedName("deposit") TableReservationDeposit deposit,
    @SerializedName("bill_id") String billId,
    @SerializedName("source") String source,
    @SerializedName("expires_at") String expiresAt,
    @SerializedName("seated_at") String seatedAt,
    @SerializedName("no_show_at") String noShowAt,
    @SerializedName("canceled_at") String canceledAt,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
