// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param tableId The table, from {@code GET /tables}. Leave it out and send {@code name} for a bill
 *     at no table.
 * @param name Who a bill at no table is for, as one kept at the bar. It has at least one letter.
 *     {@code moveTableBill} takes it to a table once they sit down.
 * @param guests People at the table, whom the cover charge counts.
 * @param exemptGuests Of them, those who pay no cover charge.
 * @param waiterIds Who serves it, from {@code waiters} of {@code GET /dining-settings}.
 */
public record TableBillCreate(
    @SerializedName("table_id") String tableId,
    @SerializedName("name") String name,
    @SerializedName("guests") Long guests,
    @SerializedName("exempt_guests") Long exemptGuests,
    @SerializedName("waiter_ids") List<String> waiterIds) {
  /** A {@code TableBillCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String tableId;
    private String name;
    private Long guests;
    private Long exemptGuests;
    private List<String> waiterIds;

    private Builder() {}

    /**
     * The table, from {@code GET /tables}. Leave it out and send {@code name} for a bill at no
     * table.
     */
    public Builder tableId(String tableId) {
      this.tableId = tableId;
      return this;
    }

    /**
     * Who a bill at no table is for, as one kept at the bar. It has at least one letter. {@code
     * moveTableBill} takes it to a table once they sit down.
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /** People at the table, whom the cover charge counts. */
    public Builder guests(long guests) {
      this.guests = guests;
      return this;
    }

    /** Of them, those who pay no cover charge. */
    public Builder exemptGuests(long exemptGuests) {
      this.exemptGuests = exemptGuests;
      return this;
    }

    /** Who serves it, from {@code waiters} of {@code GET /dining-settings}. */
    public Builder waiterIds(List<String> waiterIds) {
      this.waiterIds = waiterIds;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableBillCreate build() {
      return new TableBillCreate(
          tableId,
          name,
          guests,
          exemptGuests,
          waiterIds);
    }
  }
}
