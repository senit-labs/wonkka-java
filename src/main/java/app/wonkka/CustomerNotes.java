// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * What the team keeps written about a customer. Private to the team: never shown to the customer or
 * to the assistant.
 *
 * @param object Always {@code customer_notes}.
 * @param notes Null when the team keeps none.
 */
public record CustomerNotes(
    @SerializedName("object") String object,
    @SerializedName("customer_id") String customerId,
    @SerializedName("notes") String notes) {}
