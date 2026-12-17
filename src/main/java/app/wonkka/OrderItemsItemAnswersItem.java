// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param answerId The answer of the product's option. Null when the business deleted it since.
 * @param question What was asked, as it read when the order was placed.
 * @param answer What was answered, as it read then.
 * @param quantity How many units of the line took it.
 * @param surcharge What it added to each unit, already inside {@code unit_price}.
 */
public record OrderItemsItemAnswersItem(
    @SerializedName("answer_id") String answerId,
    @SerializedName("question") String question,
    @SerializedName("answer") String answer,
    @SerializedName("quantity") long quantity,
    @SerializedName("surcharge") Money surcharge) {}
