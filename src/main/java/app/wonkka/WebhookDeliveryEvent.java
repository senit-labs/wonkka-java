// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/** The event it carries. Read it whole from the events feed by its {@code id}. */
public record WebhookDeliveryEvent(
    @SerializedName("id") String id,
    @SerializedName("type") String type) {}
