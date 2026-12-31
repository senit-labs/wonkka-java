// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param notifyCustomer Whether the customer is told on WhatsApp. Left out, they are.
 */
public record TableReservationCancel(
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code TableReservationCancel} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private Boolean notifyCustomer;

    private Builder() {}

    /** Whether the customer is told on WhatsApp. Left out, they are. */
    public Builder notifyCustomer(boolean notifyCustomer) {
      this.notifyCustomer = notifyCustomer;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableReservationCancel build() {
      return new TableReservationCancel(
          notifyCustomer);
    }
  }
}
