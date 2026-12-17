// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * An electronic invoice or credit note the business issued for a payment.
 *
 * @param object Always {@code invoice}.
 * @param kind An {@code invoice} for a payment, or a {@code credit_note} that takes back an invoice
 *     or part of it. One of {@code invoice}, {@code credit_note}.
 * @param letter The voucher's letter, as the tax agency classes it.
 * @param number The sales point and the number, as the voucher prints.
 * @param cae The authorization code the tax agency gave it.
 * @param caeExpiresOn The day the authorization code expires.
 * @param issuedOn The day the voucher is dated.
 * @param paymentId The payment it invoices.
 * @param creditsInvoiceId For a credit note, the invoice it takes back.
 * @param test Whether it was issued in the tax agency's test environment, with no fiscal value.
 * @param url The voucher's public page, as the customer opens it.
 * @param pdfUrl The voucher as a PDF. Anyone with the link can open it.
 * @param issuedAt When the tax agency authorized it.
 */
public record Invoice(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("kind") String kind,
    @SerializedName("letter") String letter,
    @SerializedName("number") String number,
    @SerializedName("cae") String cae,
    @SerializedName("cae_expires_on") String caeExpiresOn,
    @SerializedName("issued_on") String issuedOn,
    @SerializedName("amount") Money amount,
    @SerializedName("payment_id") String paymentId,
    @SerializedName("customer_id") String customerId,
    @SerializedName("credits_invoice_id") String creditsInvoiceId,
    @SerializedName("test") boolean test,
    @SerializedName("url") String url,
    @SerializedName("pdf_url") String pdfUrl,
    @SerializedName("issued_at") String issuedAt) {}
