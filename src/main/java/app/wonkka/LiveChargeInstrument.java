// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param kind {@code qr}: show {@code qr_payload} as a QR; {@code link}: a page to open, or to show
 *     as a QR; {@code cvu}: the business's CVU at Cresium. One of {@code qr}, {@code link}, {@code
 *     cvu}.
 * @param qrPayload What the QR encodes, for {@code qr}.
 * @param url The page, for {@code link}.
 * @param account The CVU, for {@code cvu}.
 * @param alias The CVU's alias.
 * @param holder Who the account belongs to: the business.
 */
public record LiveChargeInstrument(
    @SerializedName("kind") String kind,
    @SerializedName("qr_payload") String qrPayload,
    @SerializedName("url") String url,
    @SerializedName("account") String account,
    @SerializedName("alias") String alias,
    @SerializedName("holder") String holder) {}
