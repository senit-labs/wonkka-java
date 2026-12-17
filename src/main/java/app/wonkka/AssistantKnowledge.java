// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * What a location's assistant knows about the business beyond its catalog and agenda: its policies
 * and frequent questions. An answer left empty is one the business did not write.
 *
 * @param object Always {@code assistant_knowledge}.
 * @param businessDescription What the business is and does, in its own words.
 * @param cancellationPolicy What happens when a customer cancels or does not come.
 * @param returnsPolicy How returns and exchanges of products work.
 * @param arrivalInstructions How to get there and what to bring.
 * @param alternateContact Where else the business can be reached.
 * @param businessHours The opening hours as the business tells them, beside the ones it set in
 *     Wonkka.
 * @param escalationRules When the assistant should leave the conversation to a person.
 * @param productChoice How the business picks a product the customer did not name exactly.
 * @param faqs The questions customers ask most, each answered.
 */
public record AssistantKnowledge(
    @SerializedName("object") String object,
    @SerializedName("location_id") String locationId,
    @SerializedName("business_description") String businessDescription,
    @SerializedName("cancellation_policy") String cancellationPolicy,
    @SerializedName("returns_policy") String returnsPolicy,
    @SerializedName("arrival_instructions") String arrivalInstructions,
    @SerializedName("alternate_contact") String alternateContact,
    @SerializedName("business_hours") String businessHours,
    @SerializedName("escalation_rules") String escalationRules,
    @SerializedName("product_choice") String productChoice,
    @SerializedName("faqs") List<AssistantKnowledgeFaqsItem> faqs) {}
