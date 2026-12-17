// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * What the assistant quoted a customer before their order, kept as the PDF it sent.
 *
 * @param object Always {@code quote}.
 * @param reference What the quote is called, as its PDF prints it.
 * @param customer Who it was quoted for. Null for someone who was not a customer of the business
 *     yet and never confirmed it.
 * @param total What the quote adds up to. Before delivery when it was sent ahead of the customer
 *     saying how they get their order.
 * @param orderId The order it became, once the customer confirmed it. Null until then.
 * @param pdfUrl The quote as a PDF, as the customer received it. A public link: anyone who has it
 *     opens it, without the API key.
 * @param createdAt A moment in UTC, in ISO 8601.
 */
public record Quote(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("reference") String reference,
    @SerializedName("location_id") String locationId,
    @SerializedName("customer") QuoteCustomer customer,
    @SerializedName("total") Money total,
    @SerializedName("order_id") String orderId,
    @SerializedName("pdf_url") String pdfUrl,
    @SerializedName("created_at") String createdAt) {}
