// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param guests People at the table now. Their cover charges are added to the bill or taken off it.
 * @param exemptGuests Of them, those who pay no cover charge.
 * @param waiterIds Who serves it from now on, all of them.
 * @param billRequested {@code true} tells the team the table asked for the bill; {@code false} that
 *     somebody took it.
 * @param callAnswered Somebody went to the table that was calling.
 */
public record TableBillUpdate(
    @SerializedName("guests") Long guests,
    @SerializedName("exempt_guests") Long exemptGuests,
    @SerializedName("waiter_ids") List<String> waiterIds,
    @SerializedName("bill_requested") Boolean billRequested,
    @SerializedName("call_answered") Boolean callAnswered) {
  /** A {@code TableBillUpdate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private Long guests;
    private Long exemptGuests;
    private List<String> waiterIds;
    private Boolean billRequested;
    private Boolean callAnswered;

    private Builder() {}

    /** People at the table now. Their cover charges are added to the bill or taken off it. */
    public Builder guests(long guests) {
      this.guests = guests;
      return this;
    }

    /** Of them, those who pay no cover charge. */
    public Builder exemptGuests(long exemptGuests) {
      this.exemptGuests = exemptGuests;
      return this;
    }

    /** Who serves it from now on, all of them. */
    public Builder waiterIds(List<String> waiterIds) {
      this.waiterIds = waiterIds;
      return this;
    }

    /**
     * {@code true} tells the team the table asked for the bill; {@code false} that somebody took
     * it.
     */
    public Builder billRequested(boolean billRequested) {
      this.billRequested = billRequested;
      return this;
    }

    /** Somebody went to the table that was calling. */
    public Builder callAnswered(boolean callAnswered) {
      this.callAnswered = callAnswered;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableBillUpdate build() {
      return new TableBillUpdate(
          guests,
          exemptGuests,
          waiterIds,
          billRequested,
          callAnswered);
    }
  }
}
