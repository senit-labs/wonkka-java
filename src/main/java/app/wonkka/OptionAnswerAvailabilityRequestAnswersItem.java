// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param id The answer's {@code id}, as the product's {@code options} list it.
 * @param available {@code false} marks it sold out: no order takes it, on WhatsApp, in the panel or
 *     here, until it is {@code true} again.
 */
public record OptionAnswerAvailabilityRequestAnswersItem(
    @SerializedName("id") String id,
    @SerializedName("available") boolean available) {
  /** A {@code OptionAnswerAvailabilityRequestAnswersItem} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String id;
    private Boolean available;

    private Builder() {}

    /** The answer's {@code id}, as the product's {@code options} list it. */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * {@code false} marks it sold out: no order takes it, on WhatsApp, in the panel or here, until
     * it is {@code true} again.
     */
    public Builder available(boolean available) {
      this.available = available;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public OptionAnswerAvailabilityRequestAnswersItem build() {
      return new OptionAnswerAvailabilityRequestAnswersItem(
          Objects.requireNonNull(id, "id"),
          Objects.requireNonNull(available, "available"));
    }
  }
}
