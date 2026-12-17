// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param businessDescription What the business is and does, in its own words.
 * @param cancellationPolicy What happens when a customer cancels or does not come.
 * @param returnsPolicy How returns and exchanges of products work.
 * @param arrivalInstructions How to get there and what to bring.
 * @param alternateContact Where else the business can be reached.
 * @param businessHours The opening hours as the business tells them, beside the ones it set in
 *     Wonkka.
 * @param escalationRules When the assistant should leave the conversation to a person.
 * @param productChoice How the business picks a product the customer did not name exactly.
 * @param faqs The whole list of frequent questions: it replaces the one there was.
 */
public record AssistantKnowledgeWrite(
    @SerializedName("business_description") String businessDescription,
    @SerializedName("cancellation_policy") String cancellationPolicy,
    @SerializedName("returns_policy") String returnsPolicy,
    @SerializedName("arrival_instructions") String arrivalInstructions,
    @SerializedName("alternate_contact") String alternateContact,
    @SerializedName("business_hours") String businessHours,
    @SerializedName("escalation_rules") String escalationRules,
    @SerializedName("product_choice") String productChoice,
    @SerializedName("faqs") List<AssistantKnowledgeWriteFaqsItem> faqs) {
  /** A {@code AssistantKnowledgeWrite} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String businessDescription;
    private String cancellationPolicy;
    private String returnsPolicy;
    private String arrivalInstructions;
    private String alternateContact;
    private String businessHours;
    private String escalationRules;
    private String productChoice;
    private List<AssistantKnowledgeWriteFaqsItem> faqs;

    private Builder() {}

    /** What the business is and does, in its own words. */
    public Builder businessDescription(String businessDescription) {
      this.businessDescription = businessDescription;
      return this;
    }

    /** What happens when a customer cancels or does not come. */
    public Builder cancellationPolicy(String cancellationPolicy) {
      this.cancellationPolicy = cancellationPolicy;
      return this;
    }

    /** How returns and exchanges of products work. */
    public Builder returnsPolicy(String returnsPolicy) {
      this.returnsPolicy = returnsPolicy;
      return this;
    }

    /** How to get there and what to bring. */
    public Builder arrivalInstructions(String arrivalInstructions) {
      this.arrivalInstructions = arrivalInstructions;
      return this;
    }

    /** Where else the business can be reached. */
    public Builder alternateContact(String alternateContact) {
      this.alternateContact = alternateContact;
      return this;
    }

    /** The opening hours as the business tells them, beside the ones it set in Wonkka. */
    public Builder businessHours(String businessHours) {
      this.businessHours = businessHours;
      return this;
    }

    /** When the assistant should leave the conversation to a person. */
    public Builder escalationRules(String escalationRules) {
      this.escalationRules = escalationRules;
      return this;
    }

    /** How the business picks a product the customer did not name exactly. */
    public Builder productChoice(String productChoice) {
      this.productChoice = productChoice;
      return this;
    }

    /** The whole list of frequent questions: it replaces the one there was. */
    public Builder faqs(List<AssistantKnowledgeWriteFaqsItem> faqs) {
      this.faqs = faqs;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public AssistantKnowledgeWrite build() {
      return new AssistantKnowledgeWrite(
          businessDescription,
          cancellationPolicy,
          returnsPolicy,
          arrivalInstructions,
          alternateContact,
          businessHours,
          escalationRules,
          productChoice,
          faqs);
    }
  }
}
