// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Whether orders are being taken right now.
 *
 * @param paused Whether the business stopped taking orders for now. Meanwhile the assistant takes
 *     none and {@code POST /orders} answers {@code order.rejected}, unless the order is sent with
 *     {@code override_rules}.
 * @param pausedUntil When the pause lifts by itself; null while not paused, or until someone
 *     resumes it.
 */
public record OrderSettingsIntake(
    @SerializedName("paused") boolean paused,
    @SerializedName("paused_until") String pausedUntil) {}
