// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Something the business asks about a product when it is ordered.
 *
 * @param externalId Your own id for the option, when you gave it one with {@code PUT
 *     /products/{id}/options}.
 * @param name The option's short name, as the business calls it.
 * @param question What the customer is asked.
 * @param required Whether an order must answer it. One with a default answer takes it when the
 *     order sends none.
 * @param maxChoices How many answers a line may take. With 1, each unit takes one answer and the
 *     units of a line may answer differently.
 */
public record ProductOption(
    @SerializedName("id") String id,
    @SerializedName("external_id") String externalId,
    @SerializedName("name") String name,
    @SerializedName("question") String question,
    @SerializedName("required") boolean required,
    @SerializedName("max_choices") long maxChoices,
    @SerializedName("answers") List<ProductOptionAnswersItem> answers) {}
