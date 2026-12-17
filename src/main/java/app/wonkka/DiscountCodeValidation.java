// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Whether a customer can use a discount code on some products.
 *
 * @param object Always {@code discount_code_validation}.
 * @param reason Why it cannot be used, when {@code valid} is false. {@code not_found}: no such
 *     code. {@code inactive}: switched off. {@code not_started} and {@code expired}: outside its
 *     dates. {@code minimum_not_reached}: the products add up to too little. {@code
 *     payment_method}: not for that way of paying. {@code not_eligible}: not for this customer.
 *     {@code limit_reached}: used up. {@code not_applicable}: none of the products take it. One of
 *     {@code not_found}, {@code inactive}, {@code not_started}, {@code expired}, {@code
 *     minimum_not_reached}, {@code payment_method}, {@code not_eligible}, {@code limit_reached},
 *     {@code not_applicable}, {@code gift_card_used}.
 * @param message The reason as the customer is told, in the business's language.
 * @param subtotal What the products add up to at their list prices.
 * @param discount What the code would take off these products; 0 when it is not valid. An order's
 *     promotions may save more, and then the code is set aside: {@code POST /orders/quote} says
 *     what an order really pays.
 */
public record DiscountCodeValidation(
    @SerializedName("object") String object,
    @SerializedName("code") String code,
    @SerializedName("valid") boolean valid,
    @SerializedName("reason") String reason,
    @SerializedName("message") String message,
    @SerializedName("subtotal") Money subtotal,
    @SerializedName("discount") Money discount) {}
