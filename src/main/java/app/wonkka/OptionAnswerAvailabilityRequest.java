// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record OptionAnswerAvailabilityRequest(
    @SerializedName("answers") List<OptionAnswerAvailabilityRequestAnswersItem> answers) {
  /** A {@code OptionAnswerAvailabilityRequest} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private List<OptionAnswerAvailabilityRequestAnswersItem> answers;

    private Builder() {}

    public Builder answers(List<OptionAnswerAvailabilityRequestAnswersItem> answers) {
      this.answers = answers;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public OptionAnswerAvailabilityRequest build() {
      return new OptionAnswerAvailabilityRequest(
          Objects.requireNonNull(answers, "answers"));
    }
  }
}
