// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * How a customer stands with each record the business keeps.
 *
 * @param object Always {@code customer_record_standing}.
 * @param attendeeName Who it is about, when it is someone the customer books for, such as their
 *     son. Null: the customer themselves.
 */
public record CustomerRecordStanding(
    @SerializedName("object") String object,
    @SerializedName("customer_id") String customerId,
    @SerializedName("attendee_name") String attendeeName,
    @SerializedName("location_id") String locationId,
    @SerializedName("types") List<CustomerRecordStandingTypesItem> types) {}
