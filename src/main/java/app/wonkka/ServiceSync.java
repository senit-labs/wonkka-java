// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * What a sync changed.
 *
 * @param object Always {@code service_sync}.
 * @param created Services that did not exist.
 * @param updated Services that were changed.
 * @param skipped Services left as they were; each result says why.
 * @param results One per service sent, in the order they were sent.
 */
public record ServiceSync(
    @SerializedName("object") String object,
    @SerializedName("created") long created,
    @SerializedName("updated") long updated,
    @SerializedName("skipped") long skipped,
    @SerializedName("results") List<ServiceSyncResult> results) {}
