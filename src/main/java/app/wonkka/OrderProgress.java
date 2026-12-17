// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param status The step the order reached. Orders only move forward; {@code delivering} is for
 *     deliveries alone, and {@code pending} is only where an {@code undo} goes back to. One of
 *     {@code pending}, {@code accepted}, {@code preparing}, {@code ready}, {@code delivering},
 *     {@code delivered}.
 * @param undo {@code true} takes back the last move made by mistake: {@code status} is then the
 *     step the order was at before it. It only works for a moment, until the customer is told about
 *     the move, and tells them nothing.
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are. A move made
 *     without telling them cannot be taken back with {@code undo}.
 */
public record OrderProgress(
    @SerializedName("status") String status,
    @SerializedName("undo") Boolean undo,
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code OrderProgress} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String status;
    private Boolean undo;
    private Boolean notifyCustomer;

    private Builder() {}

    /**
     * The step the order reached. Orders only move forward; {@code delivering} is for deliveries
     * alone, and {@code pending} is only where an {@code undo} goes back to. One of {@code
     * pending}, {@code accepted}, {@code preparing}, {@code ready}, {@code delivering}, {@code
     * delivered}.
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * {@code true} takes back the last move made by mistake: {@code status} is then the step the
     * order was at before it. It only works for a moment, until the customer is told about the
     * move, and tells them nothing.
     */
    public Builder undo(boolean undo) {
      this.undo = undo;
      return this;
    }

    /**
     * Whether the customer is told on WhatsApp. Left out, they are. A move made without telling
     * them cannot be taken back with {@code undo}.
     */
    public Builder notifyCustomer(boolean notifyCustomer) {
      this.notifyCustomer = notifyCustomer;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public OrderProgress build() {
      return new OrderProgress(
          Objects.requireNonNull(status, "status"),
          undo,
          notifyCustomer);
    }
  }
}
