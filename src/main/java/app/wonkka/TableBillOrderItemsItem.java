// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param productId The product's {@code id}, or {@code ext:} followed by your {@code external_id}.
 * @param answers The answers to the product's {@code options}. An option left unanswered takes its
 *     default; a required one without a default must be answered.
 */
public record TableBillOrderItemsItem(
    @SerializedName("product_id") String productId,
    @SerializedName("quantity") long quantity,
    @SerializedName("notes") String notes,
    @SerializedName("answers") List<TableBillOrderItemsItemAnswersItem> answers) {
  /** A {@code TableBillOrderItemsItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String productId;
    private Long quantity;
    private String notes;
    private List<TableBillOrderItemsItemAnswersItem> answers;

    private Builder() {}

    /** The product's {@code id}, or {@code ext:} followed by your {@code external_id}. */
    public Builder productId(String productId) {
      this.productId = productId;
      return this;
    }

    public Builder quantity(long quantity) {
      this.quantity = quantity;
      return this;
    }

    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    /**
     * The answers to the product's {@code options}. An option left unanswered takes its default; a
     * required one without a default must be answered.
     */
    public Builder answers(List<TableBillOrderItemsItemAnswersItem> answers) {
      this.answers = answers;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableBillOrderItemsItem build() {
      return new TableBillOrderItemsItem(
          Objects.requireNonNull(productId, "productId"),
          Objects.requireNonNull(quantity, "quantity"),
          notes,
          answers);
    }
  }
}
