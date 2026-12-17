// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record AssistantKnowledgeWriteFaqsItem(
    @SerializedName("question") String question,
    @SerializedName("answer") String answer) {
  /** A {@code AssistantKnowledgeWriteFaqsItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String question;
    private String answer;

    private Builder() {}

    public Builder question(String question) {
      this.question = question;
      return this;
    }

    public Builder answer(String answer) {
      this.answer = answer;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public AssistantKnowledgeWriteFaqsItem build() {
      return new AssistantKnowledgeWriteFaqsItem(
          Objects.requireNonNull(question, "question"),
          Objects.requireNonNull(answer, "answer"));
    }
  }
}
