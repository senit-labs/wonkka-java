// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * One event on its way to one of your endpoints.
 *
 * @param object Always {@code webhook_delivery}.
 * @param event The event it carries. Read it whole from the events feed by its {@code id}.
 * @param status {@code delivered} once your endpoint answered with a 2xx; {@code pending} while it
 *     waits for its first try or for the next one after a failure; {@code failed} when every try
 *     failed and Wonkka gave up. One of {@code pending}, {@code delivered}, {@code failed}.
 * @param attempts How many times it was sent, the ones you asked for included. Wonkka tries at once
 *     and then, while the endpoint does not answer 2xx, after 1, 5 and 30 minutes and 2, 6 and 24
 *     hours; a try you ask for uses none of those up.
 * @param responseStatus The HTTP status your endpoint answered the last try with. Null before the
 *     first try and when it could not be reached.
 * @param error Why the last try failed: {@code timeout} (no answer in 10 seconds), {@code
 *     unreachable}, {@code http_&lt;status&gt;}, {@code endpoint_disabled} or {@code event_gone}
 *     (there was nothing left to send). Null when it has not failed.
 * @param nextAttemptAt When it is tried next. Null once it was delivered or given up.
 * @param createdAt A moment in UTC, in ISO 8601.
 */
public record WebhookDelivery(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("event") WebhookDeliveryEvent event,
    @SerializedName("status") String status,
    @SerializedName("attempts") long attempts,
    @SerializedName("response_status") Long responseStatus,
    @SerializedName("error") String error,
    @SerializedName("next_attempt_at") String nextAttemptAt,
    @SerializedName("delivered_at") String deliveredAt,
    @SerializedName("created_at") String createdAt) {}
