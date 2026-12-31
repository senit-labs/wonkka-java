// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * What the business does to a customer's asset, from drop-off to pick-up: its stage on the board,
 * its parts and labour, the customer's answers to its quote and what is paid.
 *
 * @param object Always {@code work_order}.
 * @param status {@code open} until it enters a {@code delivered} or {@code canceled} stage. One of
 *     {@code open}, {@code delivered}, {@code canceled}.
 * @param stage The board column it is in.
 * @param revision Goes up by one on every stage move. Send it to {@code POST
 *     /work-orders/{id}/move} so a move never overwrites a newer one.
 * @param bookingId The booking it came with: the drop-off, or the visit to the customer.
 * @param reading The asset's reading at this visit.
 * @param problem What the customer said is wrong.
 * @param promisedAt When the business promised it would be ready.
 * @param quote Where its quote stands.
 * @param totals Its money. It is collected and invoiced like an order: its payments name it in
 *     {@code pays}.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 * @param stageChangedAt A moment in UTC, in ISO 8601.
 */
public record WorkOrder(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("reference") String reference,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("stage") WorkOrderStage stage,
    @SerializedName("revision") long revision,
    @SerializedName("customer") WorkOrderCustomer customer,
    @SerializedName("asset") WorkOrderAsset asset,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("reading") Long reading,
    @SerializedName("problem") String problem,
    @SerializedName("diagnosis") String diagnosis,
    @SerializedName("promised_at") String promisedAt,
    @SerializedName("quote") WorkOrderQuote quote,
    @SerializedName("items") List<WorkOrderItem> items,
    @SerializedName("totals") WorkOrderTotals totals,
    @SerializedName("operation_id") String operationId,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt,
    @SerializedName("stage_changed_at") String stageChangedAt,
    @SerializedName("delivered_at") String deliveredAt,
    @SerializedName("canceled_at") String canceledAt) {}
