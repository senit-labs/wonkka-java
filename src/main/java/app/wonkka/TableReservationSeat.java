// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param tableId The table they sit at.
 * @param join {@code true} sits them at a table that is taken, on its bill. Left out, a taken table
 *     is refused.
 */
public record TableReservationSeat(
    @SerializedName("table_id") String tableId,
    @SerializedName("join") Boolean join) {
  /** A {@code TableReservationSeat} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String tableId;
    private Boolean join;

    private Builder() {}

    /** The table they sit at. */
    public Builder tableId(String tableId) {
      this.tableId = tableId;
      return this;
    }

    /**
     * {@code true} sits them at a table that is taken, on its bill. Left out, a taken table is
     * refused.
     */
    public Builder join(boolean join) {
      this.join = join;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableReservationSeat build() {
      return new TableReservationSeat(
          Objects.requireNonNull(tableId, "tableId"),
          join);
    }
  }
}
