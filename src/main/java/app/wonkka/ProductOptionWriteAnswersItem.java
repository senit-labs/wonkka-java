// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param externalId Your own id for the answer, unique in its option. It decides which answer is
 *     updated; a new one adds an answer.
 * @param label Required for a new answer.
 * @param surcharge What it adds to the price of each unit that takes it. Not together with {@code
 *     adds_product_id}.
 * @param addsProductId A product sold as is that the answer adds to the order, one per unit that
 *     takes it: its {@code id}, or {@code ext:} followed by your {@code external_id}. {@code null}
 *     stops adding it.
 * @param default_ Taken when the order does not answer the option.
 * @param available False while it ran out: kept, but no order can take it. Left out, a new answer
 *     is available and an existing one keeps what it had.
 * @param group The section the answer is listed under, such as a family of flavors. {@code null}
 *     takes it out of its section.
 */
public record ProductOptionWriteAnswersItem(
    @SerializedName("external_id") String externalId,
    @SerializedName("label") String label,
    @SerializedName("surcharge") ProductOptionWriteAnswersItemSurcharge surcharge,
    @SerializedName("adds_product_id") String addsProductId,
    @SerializedName("default") Boolean default_,
    @SerializedName("available") Boolean available,
    @SerializedName("group") String group) {
  /** A {@code ProductOptionWriteAnswersItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String externalId;
    private String label;
    private ProductOptionWriteAnswersItemSurcharge surcharge;
    private String addsProductId;
    private Boolean default_;
    private Boolean available;
    private String group;

    private Builder() {}

    /**
     * Your own id for the answer, unique in its option. It decides which answer is updated; a new
     * one adds an answer.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /** Required for a new answer. */
    public Builder label(String label) {
      this.label = label;
      return this;
    }

    /**
     * What it adds to the price of each unit that takes it. Not together with {@code
     * adds_product_id}.
     */
    public Builder surcharge(ProductOptionWriteAnswersItemSurcharge surcharge) {
      this.surcharge = surcharge;
      return this;
    }

    /**
     * A product sold as is that the answer adds to the order, one per unit that takes it: its
     * {@code id}, or {@code ext:} followed by your {@code external_id}. {@code null} stops adding
     * it.
     */
    public Builder addsProductId(String addsProductId) {
      this.addsProductId = addsProductId;
      return this;
    }

    /** Taken when the order does not answer the option. */
    public Builder default_(boolean default_) {
      this.default_ = default_;
      return this;
    }

    /**
     * False while it ran out: kept, but no order can take it. Left out, a new answer is available
     * and an existing one keeps what it had.
     */
    public Builder available(boolean available) {
      this.available = available;
      return this;
    }

    /**
     * The section the answer is listed under, such as a family of flavors. {@code null} takes it
     * out of its section.
     */
    public Builder group(String group) {
      this.group = group;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductOptionWriteAnswersItem build() {
      return new ProductOptionWriteAnswersItem(
          Objects.requireNonNull(externalId, "externalId"),
          label,
          surcharge,
          addsProductId,
          default_,
          available,
          group);
    }
  }
}
