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
 * @param handoffTopics Topics the assistant always passes to a person instead of answering, from a
 *     closed list. {@code discount_request}: the customer asks for a discount or a better price.
 *     {@code refund_or_return}: a refund, a return or an exchange. {@code payment_problem}: a
 *     payment that failed, was charged twice or did not arrive. {@code large_order}: buying
 *     wholesale or a large quantity. {@code custom_quote}: a quote for an event, a group or
 *     something not in the catalog. {@code health_question}: a health or medical question, or
 *     whether a treatment suits them. {@code job_or_supplier}: working at the business, selling to
 *     it or offering a partnership. The list replaces the one there was; send it empty to pass
 *     none. One of {@code discount_request}, {@code refund_or_return}, {@code payment_problem},
 *     {@code large_order}, {@code custom_quote}, {@code health_question}, {@code job_or_supplier}.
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
    @SerializedName("faqs") List<AssistantKnowledgeWriteFaqsItem> faqs,
    @SerializedName("handoff_topics") List<String> handoffTopics) {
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
    private List<String> handoffTopics;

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
     * Topics the assistant always passes to a person instead of answering, from a closed list.
     * {@code discount_request}: the customer asks for a discount or a better price. {@code
     * refund_or_return}: a refund, a return or an exchange. {@code payment_problem}: a payment that
     * failed, was charged twice or did not arrive. {@code large_order}: buying wholesale or a large
     * quantity. {@code custom_quote}: a quote for an event, a group or something not in the
     * catalog. {@code health_question}: a health or medical question, or whether a treatment suits
     * them. {@code job_or_supplier}: working at the business, selling to it or offering a
     * partnership. The list replaces the one there was; send it empty to pass none. One of {@code
     * discount_request}, {@code refund_or_return}, {@code payment_problem}, {@code large_order},
     * {@code custom_quote}, {@code health_question}, {@code job_or_supplier}.
     */
    public Builder handoffTopics(List<String> handoffTopics) {
      this.handoffTopics = handoffTopics;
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
          faqs,
          handoffTopics);
    }
  }
}
