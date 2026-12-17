// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param classSessionId The class they come to instead: another session of the same class, from
 *     {@code GET /classes}.
 */
public record EnrollmentMove(
    @SerializedName("class_session_id") String classSessionId) {
  /** A {@code EnrollmentMove} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String classSessionId;

    private Builder() {}

    /**
     * The class they come to instead: another session of the same class, from {@code GET /classes}.
     */
    public Builder classSessionId(String classSessionId) {
      this.classSessionId = classSessionId;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public EnrollmentMove build() {
      return new EnrollmentMove(
          Objects.requireNonNull(classSessionId, "classSessionId"));
    }
  }
}
