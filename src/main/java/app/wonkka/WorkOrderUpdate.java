// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/** A field left out keeps its value and {@code null} clears it. */
public record WorkOrderUpdate(
    @SerializedName("problem") String problem,
    @SerializedName("diagnosis") String diagnosis,
    @SerializedName("reading") Long reading,
    @SerializedName("promised_at") String promisedAt) {
  /** A {@code WorkOrderUpdate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String problem;
    private String diagnosis;
    private Long reading;
    private String promisedAt;

    private Builder() {}

    public Builder problem(String problem) {
      this.problem = problem;
      return this;
    }

    public Builder diagnosis(String diagnosis) {
      this.diagnosis = diagnosis;
      return this;
    }

    public Builder reading(long reading) {
      this.reading = reading;
      return this;
    }

    public Builder promisedAt(String promisedAt) {
      this.promisedAt = promisedAt;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public WorkOrderUpdate build() {
      return new WorkOrderUpdate(
          problem,
          diagnosis,
          reading,
          promisedAt);
    }
  }
}
