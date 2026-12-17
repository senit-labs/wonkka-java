// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * What a sync changed.
 *
 * @param object Always {@code product_sync}.
 * @param created Products that did not exist.
 * @param updated Products that were changed.
 * @param skipped Products left as they were; each result says why.
 * @param imagesQueued Images Wonkka is copying in the background.
 * @param results One per product sent, in the order they were sent.
 */
public record ProductSync(
    @SerializedName("object") String object,
    @SerializedName("created") long created,
    @SerializedName("updated") long updated,
    @SerializedName("skipped") long skipped,
    @SerializedName("images_queued") long imagesQueued,
    @SerializedName("results") List<ProductSyncResult> results) {}
