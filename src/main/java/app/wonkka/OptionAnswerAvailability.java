// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * Whether an answer of a product option can be ordered now.
 *
 * @param object Always {@code option_answer}.
 * @param optionId The option the answer belongs to.
 */
public record OptionAnswerAvailability(
    @SerializedName("id") String id,
    @SerializedName("object") String object,
    @SerializedName("option_id") String optionId,
    @SerializedName("label") String label,
    @SerializedName("available") boolean available) {}
