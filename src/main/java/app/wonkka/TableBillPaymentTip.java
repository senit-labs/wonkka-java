// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * What they left on top, kept apart from the sale.
 *
 * @param method How the tip was left. Left out, like the payment. One of {@code cash}, {@code
 *     bank_transfer}, {@code card}, {@code other}.
 * @param waiterIds Whose it is, shared in equal parts. Left out, of who serves the table; with
 *     nobody serving, the whole team's.
 */
public record TableBillPaymentTip(
    @SerializedName("amount") TableBillPaymentTipAmount amount,
    @SerializedName("method") String method,
    @SerializedName("waiter_ids") List<String> waiterIds) {
  /** A {@code TableBillPaymentTip} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private TableBillPaymentTipAmount amount;
    private String method;
    private List<String> waiterIds;

    private Builder() {}

    public Builder amount(TableBillPaymentTipAmount amount) {
      this.amount = amount;
      return this;
    }

    /**
     * How the tip was left. Left out, like the payment. One of {@code cash}, {@code bank_transfer},
     * {@code card}, {@code other}.
     */
    public Builder method(String method) {
      this.method = method;
      return this;
    }

    /**
     * Whose it is, shared in equal parts. Left out, of who serves the table; with nobody serving,
     * the whole team's.
     */
    public Builder waiterIds(List<String> waiterIds) {
      this.waiterIds = waiterIds;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableBillPaymentTip build() {
      return new TableBillPaymentTip(
          Objects.requireNonNull(amount, "amount"),
          method,
          waiterIds);
    }
  }
}
