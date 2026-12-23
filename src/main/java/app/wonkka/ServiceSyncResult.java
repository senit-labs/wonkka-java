// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param id The service's id in Wonkka; null when it was skipped.
 * @param status One of {@code created}, {@code updated}, {@code skipped}.
 * @param reason Why it was skipped. {@code name_duration_and_price_required}: the code is new and a
 *     service cannot be created without the three (a rental by dates needs no duration). {@code
 *     kind_cannot_change}: the {@code kind} sent is not the service's own. {@code
 *     external_id_taken}: something else of the location's catalog (a product, a class or a plan)
 *     already has that code. {@code rejected}: the business's own rules refused it; {@code detail}
 *     says why. One of {@code name_duration_and_price_required}, {@code kind_cannot_change}, {@code
 *     external_id_taken}, {@code rejected}.
 * @param detail With {@code rejected}, why, in the workspace's language and as the panel says it.
 *     With {@code created} or {@code updated}, set only when the service was saved but could not be
 *     withdrawn or brought back: why {@code active} was left as it was. Null otherwise.
 */
public record ServiceSyncResult(
    @SerializedName("external_id") String externalId,
    @SerializedName("id") String id,
    @SerializedName("status") String status,
    @SerializedName("reason") String reason,
    @SerializedName("detail") String detail) {}
