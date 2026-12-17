// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param externalId Your own id for the order. Sending the same one again creates nothing new and
 *     answers with the order already placed, so a retry is safe. An id another kind of record
 *     holds, or a record outside the key's location, is refused with {@code request.invalid} on
 *     {@code external_id}; so is the same id sent for a different customer by a key without {@code
 *     orders:read}.
 * @param customerId Who orders: the customer's {@code id}, or {@code ext:} followed by your {@code
 *     external_id}. Create the customer first with {@code PUT /customers/{id}}.
 * @param paymentMethod How the customer will pay, among the ways the business takes. Left out, the
 *     only way it takes; with several, one is required. One of {@code online}, {@code
 *     online_transfer}, {@code bank_transfer}, {@code cash}.
 * @param notifyCustomer Whether the customer is told on WhatsApp that the order was received. Left
 *     out, they are. An order that has to be paid ahead asks for its payment either way.
 * @param overrideRules For a point of sale the team operates: {@code true} takes the order as the
 *     team would at the counter, even while intake is paused or under the minimum. Left out, {@code
 *     false}: the order is the customer's own, and those two rules refuse it with {@code
 *     order.rejected}. Every other rule (prices, stock, opening hours, what is paid ahead) applies
 *     either way.
 */
public record OrderCreate(
    @SerializedName("external_id") String externalId,
    @SerializedName("customer_id") String customerId,
    @SerializedName("items") List<OrderCreateItemsItem> items,
    @SerializedName("fulfillment") OrderCreateFulfillment fulfillment,
    @SerializedName("payment_method") String paymentMethod,
    @SerializedName("discount_code") String discountCode,
    @SerializedName("notes") String notes,
    @SerializedName("notify_customer") Boolean notifyCustomer,
    @SerializedName("override_rules") Boolean overrideRules) {
  /** A {@code OrderCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String externalId;
    private String customerId;
    private List<OrderCreateItemsItem> items;
    private OrderCreateFulfillment fulfillment;
    private String paymentMethod;
    private String discountCode;
    private String notes;
    private Boolean notifyCustomer;
    private Boolean overrideRules;

    private Builder() {}

    /**
     * Your own id for the order. Sending the same one again creates nothing new and answers with
     * the order already placed, so a retry is safe. An id another kind of record holds, or a record
     * outside the key's location, is refused with {@code request.invalid} on {@code external_id};
     * so is the same id sent for a different customer by a key without {@code orders:read}.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /**
     * Who orders: the customer's {@code id}, or {@code ext:} followed by your {@code external_id}.
     * Create the customer first with {@code PUT /customers/{id}}.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    public Builder items(List<OrderCreateItemsItem> items) {
      this.items = items;
      return this;
    }

    public Builder fulfillment(OrderCreateFulfillment fulfillment) {
      this.fulfillment = fulfillment;
      return this;
    }

    /**
     * How the customer will pay, among the ways the business takes. Left out, the only way it
     * takes; with several, one is required. One of {@code online}, {@code online_transfer}, {@code
     * bank_transfer}, {@code cash}.
     */
    public Builder paymentMethod(String paymentMethod) {
      this.paymentMethod = paymentMethod;
      return this;
    }

    public Builder discountCode(String discountCode) {
      this.discountCode = discountCode;
      return this;
    }

    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    /**
     * Whether the customer is told on WhatsApp that the order was received. Left out, they are. An
     * order that has to be paid ahead asks for its payment either way.
     */
    public Builder notifyCustomer(boolean notifyCustomer) {
      this.notifyCustomer = notifyCustomer;
      return this;
    }

    /**
     * For a point of sale the team operates: {@code true} takes the order as the team would at the
     * counter, even while intake is paused or under the minimum. Left out, {@code false}: the order
     * is the customer's own, and those two rules refuse it with {@code order.rejected}. Every other
     * rule (prices, stock, opening hours, what is paid ahead) applies either way.
     */
    public Builder overrideRules(boolean overrideRules) {
      this.overrideRules = overrideRules;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public OrderCreate build() {
      return new OrderCreate(
          externalId,
          Objects.requireNonNull(customerId, "customerId"),
          Objects.requireNonNull(items, "items"),
          fulfillment,
          paymentMethod,
          discountCode,
          notes,
          notifyCustomer,
          overrideRules);
    }
  }
}
