// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param method How it was paid. One of {@code cash}, {@code bank_transfer}, {@code card}, {@code
 *     other}.
 * @param amount What was collected, without the tip. Left out, it is everything the bill still
 *     owes. It pays the oldest orders first.
 * @param tip What they left on top, kept apart from the sale.
 * @param close {@code true} frees the table once nothing is owed. Left out, it stays open.
 * @param externalId Your id for the payment. Sending the same one again records nothing new, so a
 *     retry is safe.
 */
public record TableBillPayment(
    @SerializedName("method") String method,
    @SerializedName("amount") TableBillPaymentAmount amount,
    @SerializedName("tip") TableBillPaymentTip tip,
    @SerializedName("close") Boolean close,
    @SerializedName("external_id") String externalId,
    @SerializedName("note") String note) {
  /** A {@code TableBillPayment} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String method;
    private TableBillPaymentAmount amount;
    private TableBillPaymentTip tip;
    private Boolean close;
    private String externalId;
    private String note;

    private Builder() {}

    /** How it was paid. One of {@code cash}, {@code bank_transfer}, {@code card}, {@code other}. */
    public Builder method(String method) {
      this.method = method;
      return this;
    }

    /**
     * What was collected, without the tip. Left out, it is everything the bill still owes. It pays
     * the oldest orders first.
     */
    public Builder amount(TableBillPaymentAmount amount) {
      this.amount = amount;
      return this;
    }

    /** What they left on top, kept apart from the sale. */
    public Builder tip(TableBillPaymentTip tip) {
      this.tip = tip;
      return this;
    }

    /** {@code true} frees the table once nothing is owed. Left out, it stays open. */
    public Builder close(boolean close) {
      this.close = close;
      return this;
    }

    /**
     * Your id for the payment. Sending the same one again records nothing new, so a retry is safe.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    public Builder note(String note) {
      this.note = note;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableBillPayment build() {
      return new TableBillPayment(
          Objects.requireNonNull(method, "method"),
          amount,
          tip,
          close,
          externalId,
          note);
    }
  }
}
