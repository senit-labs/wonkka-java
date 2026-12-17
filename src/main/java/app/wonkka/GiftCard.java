// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param object Always {@code gift_card}.
 * @param code What the holder types or shows when paying: send it as {@code discount_code} when
 *     quoting or creating an order, a booking or an enrollment. It pays up to its balance on top of
 *     the promotions, and what it does not use stays on it.
 * @param state {@code pending} waits for its payment and works once it is paid; {@code used} has no
 *     balance left; {@code expired} passed {@code expires_at}; {@code canceled} was taken back by
 *     the business. One of {@code pending}, {@code active}, {@code used}, {@code expired}, {@code
 *     canceled}.
 * @param value What it was sold for.
 * @param balance What is left to spend.
 * @param buyer Who bought it. Null when that customer was deleted.
 * @param operationReference The sale, as payments name it.
 * @param url The card's page: its value, balance, code and QR, for whoever holds it.
 * @param createdAt A moment in UTC, in ISO 8601.
 */
public record GiftCard(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("code") String code,
    @SerializedName("state") String state,
    @SerializedName("value") Money value,
    @SerializedName("balance") Money balance,
    @SerializedName("recipient_name") String recipientName,
    @SerializedName("message") String message,
    @SerializedName("buyer") GiftCardBuyer buyer,
    @SerializedName("operation_reference") String operationReference,
    @SerializedName("url") String url,
    @SerializedName("expires_at") String expiresAt,
    @SerializedName("activated_at") String activatedAt,
    @SerializedName("created_at") String createdAt) {}
