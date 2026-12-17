// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param items The bookings to make, each as {@code POST /bookings} takes it, for one customer or
 *     several.
 */
public record BookingGroupCreate(
    @SerializedName("items") List<BookingCreate> items) {
  /** A {@code BookingGroupCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private List<BookingCreate> items;

    private Builder() {}

    /**
     * The bookings to make, each as {@code POST /bookings} takes it, for one customer or several.
     */
    public Builder items(List<BookingCreate> items) {
      this.items = items;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public BookingGroupCreate build() {
      return new BookingGroupCreate(
          Objects.requireNonNull(items, "items"));
    }
  }
}
