// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param reason Why it is cancelled. Everyone enrolled reads it.
 * @param notifyCustomers Whether everyone enrolled is told on WhatsApp. Left out, they are.
 * @param makeups Whether every member with a fixed slot in it keeps the class to make up another
 *     day. Left out, they do.
 */
public record ClassCancel(
    @SerializedName("reason") String reason,
    @SerializedName("notify_customers") Boolean notifyCustomers,
    @SerializedName("makeups") Boolean makeups) {
  /** A {@code ClassCancel} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String reason;
    private Boolean notifyCustomers;
    private Boolean makeups;

    private Builder() {}

    /** Why it is cancelled. Everyone enrolled reads it. */
    public Builder reason(String reason) {
      this.reason = reason;
      return this;
    }

    /** Whether everyone enrolled is told on WhatsApp. Left out, they are. */
    public Builder notifyCustomers(boolean notifyCustomers) {
      this.notifyCustomers = notifyCustomers;
      return this;
    }

    /**
     * Whether every member with a fixed slot in it keeps the class to make up another day. Left
     * out, they do.
     */
    public Builder makeups(boolean makeups) {
      this.makeups = makeups;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ClassCancel build() {
      return new ClassCancel(
          Objects.requireNonNull(reason, "reason"),
          notifyCustomers,
          makeups);
    }
  }
}
