// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * How an endpoint answered a test event.
 *
 * @param object Always {@code webhook_test}.
 * @param delivered Whether your endpoint answered with a 2xx.
 * @param status The HTTP status your endpoint answered. Null when it could not be reached in time.
 */
public record WebhookTest(
    @SerializedName("object") String object,
    @SerializedName("delivered") boolean delivered,
    @SerializedName("status") Long status) {}
