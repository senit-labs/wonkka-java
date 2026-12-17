// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

/**
 * @param notes The notes as they should read from now on: they replace what was there. {@code null}
 *     or an empty text clears them.
 */
public record CustomerNotesWrite(
    @JsonAdapter(value = Transport.KeepNull.class, nullSafe = false)
    @SerializedName("notes") String notes) {
  /** A {@code CustomerNotesWrite} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String notes;

    private Builder() {}

    /**
     * The notes as they should read from now on: they replace what was there. {@code null} or an
     * empty text clears them.
     */
    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public CustomerNotesWrite build() {
      return new CustomerNotesWrite(
          notes);
    }
  }
}
