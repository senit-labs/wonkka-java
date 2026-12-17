// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record CustomerWriteDocument(
    @SerializedName("type") String type,
    @SerializedName("number") String number) {
  /** A {@code CustomerWriteDocument} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String type;
    private String number;

    private Builder() {}

    public Builder type(String type) {
      this.type = type;
      return this;
    }

    public Builder number(String number) {
      this.number = number;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public CustomerWriteDocument build() {
      return new CustomerWriteDocument(
          type,
          Objects.requireNonNull(number, "number"));
    }
  }
}
