// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param name What you call it.
 * @param url A public {@code https} address of yours.
 * @param events The event types it hears about. The key must be able to read each one: an event
 *     needs the read scope of what it is about, and naming one the key cannot read answers {@code
 *     auth.insufficient_scope}. Empty is every event the key may read, written out in the answer's
 *     {@code events}, except {@code message.received} and {@code record.completed}, which have to
 *     be named. One of {@code order.created}, {@code order.updated}, {@code order.overdue}, {@code
 *     order_intake.updated}, {@code product.created}, {@code product.updated}, {@code
 *     product.deleted}, {@code product.stock_changed}, {@code table_bill.opened}, {@code
 *     table_bill.updated}, {@code table_bill.closed}, {@code table_reservation.created}, {@code
 *     table_reservation.updated}, {@code booking.created}, {@code booking.updated}, {@code
 *     class_session.created}, {@code class_session.updated}, {@code enrollment.created}, {@code
 *     enrollment.updated}, {@code enrollment.waitlist_offered}, {@code membership.created}, {@code
 *     membership.updated}, {@code membership.payment_due}, {@code membership.payment_paid}, {@code
 *     membership.expired}, {@code membership.plan_change_requested}, {@code
 *     membership.renewal_requested}, {@code check_in.created}, {@code work_order.created}, {@code
 *     work_order.updated}, {@code asset.created}, {@code asset.updated}, {@code service.created},
 *     {@code service.updated}, {@code professional.created}, {@code professional.updated}, {@code
 *     block.created}, {@code block.deleted}, {@code customer.created}, {@code customer.updated},
 *     {@code record.completed}, {@code conversation.handoff_requested}, {@code
 *     conversation.resolved}, {@code message.received}, {@code survey.responded}, {@code
 *     payment.created}, {@code payment.paid}, {@code payment.failed}, {@code payment.expired},
 *     {@code payment.canceled}, {@code payment.refunded}, {@code payment.review_required}, {@code
 *     payment.disputed}, {@code invoice.issued}, {@code credit_note.issued}.
 */
public record WebhookEndpointCreate(
    @SerializedName("name") String name,
    @SerializedName("url") String url,
    @SerializedName("events") List<String> events) {
  /** A {@code WebhookEndpointCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String name;
    private String url;
    private List<String> events;

    private Builder() {}

    /** What you call it. */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /** A public {@code https} address of yours. */
    public Builder url(String url) {
      this.url = url;
      return this;
    }

    /**
     * The event types it hears about. The key must be able to read each one: an event needs the
     * read scope of what it is about, and naming one the key cannot read answers {@code
     * auth.insufficient_scope}. Empty is every event the key may read, written out in the answer's
     * {@code events}, except {@code message.received} and {@code record.completed}, which have to
     * be named. One of {@code order.created}, {@code order.updated}, {@code order.overdue}, {@code
     * order_intake.updated}, {@code product.created}, {@code product.updated}, {@code
     * product.deleted}, {@code product.stock_changed}, {@code table_bill.opened}, {@code
     * table_bill.updated}, {@code table_bill.closed}, {@code table_reservation.created}, {@code
     * table_reservation.updated}, {@code booking.created}, {@code booking.updated}, {@code
     * class_session.created}, {@code class_session.updated}, {@code enrollment.created}, {@code
     * enrollment.updated}, {@code enrollment.waitlist_offered}, {@code membership.created}, {@code
     * membership.updated}, {@code membership.payment_due}, {@code membership.payment_paid}, {@code
     * membership.expired}, {@code membership.plan_change_requested}, {@code
     * membership.renewal_requested}, {@code check_in.created}, {@code work_order.created}, {@code
     * work_order.updated}, {@code asset.created}, {@code asset.updated}, {@code service.created},
     * {@code service.updated}, {@code professional.created}, {@code professional.updated}, {@code
     * block.created}, {@code block.deleted}, {@code customer.created}, {@code customer.updated},
     * {@code record.completed}, {@code conversation.handoff_requested}, {@code
     * conversation.resolved}, {@code message.received}, {@code survey.responded}, {@code
     * payment.created}, {@code payment.paid}, {@code payment.failed}, {@code payment.expired},
     * {@code payment.canceled}, {@code payment.refunded}, {@code payment.review_required}, {@code
     * payment.disputed}, {@code invoice.issued}, {@code credit_note.issued}.
     */
    public Builder events(List<String> events) {
      this.events = events;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public WebhookEndpointCreate build() {
      return new WebhookEndpointCreate(
          Objects.requireNonNull(name, "name"),
          Objects.requireNonNull(url, "url"),
          events);
    }
  }
}
