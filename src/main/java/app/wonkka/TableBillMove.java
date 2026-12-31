// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param tableId Where they sit now. A table with an open bill of its own joins it.
 */
public record TableBillMove(
    @SerializedName("table_id") String tableId) {
  /** A {@code TableBillMove} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String tableId;

    private Builder() {}

    /** Where they sit now. A table with an open bill of its own joins it. */
    public Builder tableId(String tableId) {
      this.tableId = tableId;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public TableBillMove build() {
      return new TableBillMove(
          Objects.requireNonNull(tableId, "tableId"));
    }
  }
}
