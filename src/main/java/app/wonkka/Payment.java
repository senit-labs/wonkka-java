// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Money asked of a customer, or collected from them.
 *
 * @param object Always {@code payment}.
 * @param status {@code pending} waits for the customer to pay; {@code pending_review} waits for the
 *     team: a transfer the customer reported, or a charge to check with the provider (it came for
 *     another amount, or twice); {@code paid} was collected; {@code refund_processing} is being
 *     given back; {@code refunded} was given back in full; {@code disputed} is a charge the
 *     customer contested; {@code failed}, {@code canceled} and {@code expired} collected nothing.
 *     One of {@code pending}, {@code pending_review}, {@code paid}, {@code refund_processing},
 *     {@code refunded}, {@code disputed}, {@code failed}, {@code canceled}, {@code expired}.
 * @param method How it was paid: for a payment the team recorded, and for a live charge the team
 *     took at the counter or in the panel ({@code card}, or {@code bank_transfer} for a QR or CVU
 *     transfer). Null for one the customer paid online from a link. One of {@code cash}, {@code
 *     bank_transfer}, {@code card}, {@code other}.
 * @param provider Who handled the money: {@code manual} was recorded by the team or by your system,
 *     {@code cresium}, {@code mercado_pago} and {@code stripe} collected it into the business's own
 *     account with them (a link the customer paid, or a live charge at the counter), and {@code
 *     other} is a provider the business used before. One of {@code manual}, {@code cresium}, {@code
 *     mercado_pago}, {@code stripe}, {@code other}.
 * @param kind What part it pays: a {@code deposit} to hold a booking, the {@code full} amount, a
 *     {@code recurring} fee of a membership, or an {@code adjustment} after a change. One of {@code
 *     deposit}, {@code full}, {@code recurring}, {@code adjustment}.
 * @param refunded How much of it was given back to the customer.
 * @param net What reached the business after the provider's fee. Null until the provider settles
 *     it, and for a manual payment.
 * @param fee What the provider kept. Null while {@code net} is.
 * @param settledAt When the provider said the money was settled.
 * @param providerDetails What the provider says of how the customer paid, once it has it. Null for
 *     a manual payment and while the provider has said nothing.
 * @param settlement What the payment left the business, as its provider tells it. Null for a manual
 *     payment and until the provider does.
 * @param reference Wonkka's own reference for the payment, the one the provider's records carry.
 * @param externalId Your id for the payment, when your system recorded it. Use it to address the
 *     payment as {@code ext:&lt;external_id&gt;}.
 * @param pays What it pays for: an order, a booking, an enrollment, a membership, a work order or
 *     the deposit of a table reservation, by its {@code id}. Null for a payment asked for on its
 *     own.
 * @param invoiceId The invoice issued for it, when there is one.
 * @param checkoutUrl Where the customer pays, while the payment is {@code pending} and was asked
 *     for online. Null otherwise, and for a transfer: see {@code transfer}.
 * @param transfer How the customer pays a transfer to the business's CVU at Cresium, while the
 *     payment is {@code pending}: the alias and CVU to give them as they are. Null otherwise.
 * @param expiresAt Until when it can be paid.
 * @param createdAt A moment in UTC, in ISO 8601.
 * @param updatedAt A moment in UTC, in ISO 8601.
 */
public record Payment(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("status") String status,
    @SerializedName("method") String method,
    @SerializedName("provider") String provider,
    @SerializedName("kind") String kind,
    @SerializedName("amount") Money amount,
    @SerializedName("refunded") Money refunded,
    @SerializedName("net") Money net,
    @SerializedName("fee") Money fee,
    @SerializedName("settled_at") String settledAt,
    @SerializedName("provider_details") PaymentProviderDetails providerDetails,
    @SerializedName("settlement") PaymentSettlement settlement,
    @SerializedName("reference") String reference,
    @SerializedName("external_id") String externalId,
    @SerializedName("pays") PaymentPays pays,
    @SerializedName("customer_id") String customerId,
    @SerializedName("invoice_id") String invoiceId,
    @SerializedName("checkout_url") String checkoutUrl,
    @SerializedName("transfer") PaymentTransfer transfer,
    @SerializedName("expires_at") String expiresAt,
    @SerializedName("paid_at") String paidAt,
    @SerializedName("created_at") String createdAt,
    @SerializedName("updated_at") String updatedAt) {}
