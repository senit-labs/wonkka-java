// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param answerId The {@code id} of an answer of one of the product's {@code options}.
 * @param quantity How many units of the line take it. Left out, all of them.
 */
public record TableBillOrderItemsItemAnswersItem(
    @SerializedName("answer_id") String answerId,
    @SerializedName("quantity") Long quantity) {
  /** A {@code TableBillOrderItemsItemAnswersItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String answerId;
    private Long quantity;

    private Builder() {}

    /** The {@code id} of an answer of one of the product's {@code options}. */
    public Builder answerId(String answerId) {
      this.answerId = answerId;
      return this;
    }

    /** How many units of the line take it. Left out, all of them. */
    public Builder quantity(long quantity) {
      this.quantity = quantity;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableBillOrderItemsItemAnswersItem build() {
      return new TableBillOrderItemsItemAnswersItem(
          Objects.requireNonNull(answerId, "answerId"),
          quantity);
    }
  }
}
