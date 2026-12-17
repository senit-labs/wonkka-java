// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param items The lines the order has from now on: every product it keeps, with its quantity and
 *     answers, and any it adds. A line left out is removed. Left out altogether, the order's lines
 *     stay as they are.
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are. The message
 *     only goes out while they can be written to freely, within 24 hours of their last message to
 *     the business: {@code customer_notified} says whether it did.
 * @param overrideRules For a point of sale the team operates: {@code true} lets the change leave a
 *     delivery under its minimum, as the team may. Left out, {@code false}: that is refused with
 *     {@code order.rejected}.
 */
public record OrderUpdate(
    @SerializedName("items") List<OrderUpdateItemsItem> items,
    @SerializedName("fulfillment") OrderUpdateFulfillment fulfillment,
    @SerializedName("notify_customer") Boolean notifyCustomer,
    @SerializedName("override_rules") Boolean overrideRules) {
  /** A {@code OrderUpdate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private List<OrderUpdateItemsItem> items;
    private OrderUpdateFulfillment fulfillment;
    private Boolean notifyCustomer;
    private Boolean overrideRules;

    private Builder() {}

    /**
     * The lines the order has from now on: every product it keeps, with its quantity and answers,
     * and any it adds. A line left out is removed. Left out altogether, the order's lines stay as
     * they are.
     */
    public Builder items(List<OrderUpdateItemsItem> items) {
      this.items = items;
      return this;
    }

    public Builder fulfillment(OrderUpdateFulfillment fulfillment) {
      this.fulfillment = fulfillment;
      return this;
    }

    /**
     * Whether the customer is told on WhatsApp. Left out, they are. The message only goes out while
     * they can be written to freely, within 24 hours of their last message to the business: {@code
     * customer_notified} says whether it did.
     */
    public Builder notifyCustomer(boolean notifyCustomer) {
      this.notifyCustomer = notifyCustomer;
      return this;
    }

    /**
     * For a point of sale the team operates: {@code true} lets the change leave a delivery under
     * its minimum, as the team may. Left out, {@code false}: that is refused with {@code
     * order.rejected}.
     */
    public Builder overrideRules(boolean overrideRules) {
      this.overrideRules = overrideRules;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public OrderUpdate build() {
      return new OrderUpdate(
          items,
          fulfillment,
          notifyCustomer,
          overrideRules);
    }
  }
}
