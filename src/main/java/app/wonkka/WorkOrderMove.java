// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param revision The {@code revision} you read. When the work order moved since, nothing changes
 *     and the answer is {@code work_order.stale}. Left out: it moves whatever happened before.
 * @param notifyCustomer {@code false} keeps the customer from being told, even when the stage
 *     notifies.
 */
public record WorkOrderMove(
    @SerializedName("stage_id") String stageId,
    @SerializedName("revision") Long revision,
    @SerializedName("notify_customer") Boolean notifyCustomer) {
  /** A {@code WorkOrderMove} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String stageId;
    private Long revision;
    private Boolean notifyCustomer;

    private Builder() {}

    public Builder stageId(String stageId) {
      this.stageId = stageId;
      return this;
    }

    /**
     * The {@code revision} you read. When the work order moved since, nothing changes and the
     * answer is {@code work_order.stale}. Left out: it moves whatever happened before.
     */
    public Builder revision(long revision) {
      this.revision = revision;
      return this;
    }

    /** {@code false} keeps the customer from being told, even when the stage notifies. */
    public Builder notifyCustomer(boolean notifyCustomer) {
      this.notifyCustomer = notifyCustomer;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public WorkOrderMove build() {
      return new WorkOrderMove(
          Objects.requireNonNull(stageId, "stageId"),
          revision,
          notifyCustomer);
    }
  }
}
