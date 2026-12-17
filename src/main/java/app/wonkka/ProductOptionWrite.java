// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param externalId Your own id for the option, unique in the location. It decides which option is
 *     updated; a new one creates an option.
 * @param name The option's short name, as the business calls it. Required for a new option.
 * @param question What the customer is asked. Required for a new option.
 * @param required Whether an order must answer it. True for a new option when left out.
 * @param maxChoices How many answers a line may take; 1 for a new option when left out.
 * @param productMaxChoices How many answers this product takes, when it is not the option's {@code
 *     max_choices}: a 1/4 kg takes 3 flavors where the kilo takes 4. Only with several answers
 *     allowed. {@code null} goes back to the option's own; left out, it stays as it is.
 * @param answers The answers to add or update, by your ids. A new option needs at least one.
 */
public record ProductOptionWrite(
    @SerializedName("external_id") String externalId,
    @SerializedName("name") String name,
    @SerializedName("question") String question,
    @SerializedName("required") Boolean required,
    @SerializedName("max_choices") Long maxChoices,
    @SerializedName("product_max_choices") Long productMaxChoices,
    @SerializedName("answers") List<ProductOptionWriteAnswersItem> answers) {
  /** A {@code ProductOptionWrite} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String externalId;
    private String name;
    private String question;
    private Boolean required;
    private Long maxChoices;
    private Long productMaxChoices;
    private List<ProductOptionWriteAnswersItem> answers;

    private Builder() {}

    /**
     * Your own id for the option, unique in the location. It decides which option is updated; a new
     * one creates an option.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /** The option's short name, as the business calls it. Required for a new option. */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /** What the customer is asked. Required for a new option. */
    public Builder question(String question) {
      this.question = question;
      return this;
    }

    /** Whether an order must answer it. True for a new option when left out. */
    public Builder required(boolean required) {
      this.required = required;
      return this;
    }

    /** How many answers a line may take; 1 for a new option when left out. */
    public Builder maxChoices(long maxChoices) {
      this.maxChoices = maxChoices;
      return this;
    }

    /**
     * How many answers this product takes, when it is not the option's {@code max_choices}: a 1/4
     * kg takes 3 flavors where the kilo takes 4. Only with several answers allowed. {@code null}
     * goes back to the option's own; left out, it stays as it is.
     */
    public Builder productMaxChoices(long productMaxChoices) {
      this.productMaxChoices = productMaxChoices;
      return this;
    }

    /** The answers to add or update, by your ids. A new option needs at least one. */
    public Builder answers(List<ProductOptionWriteAnswersItem> answers) {
      this.answers = answers;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductOptionWrite build() {
      return new ProductOptionWrite(
          Objects.requireNonNull(externalId, "externalId"),
          name,
          question,
          required,
          maxChoices,
          productMaxChoices,
          answers);
    }
  }
}
