// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * The service's cancellation policy.
 *
 * @param deadlineMinutes How long before the start a customer may still cancel and get money back.
 *     0: no deadline.
 * @param refundPercent How much of what was paid goes back when they cancel in time, from 0 to 100.
 */
public record ServiceCancellation(
    @SerializedName("deadline_minutes") long deadlineMinutes,
    @SerializedName("refund_percent") long refundPercent) {}
