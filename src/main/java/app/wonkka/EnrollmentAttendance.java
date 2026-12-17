// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param attendance {@code no_show}: they did not come, which gives the seat back. {@code attended}
 *     and {@code clear} do the same thing: both take that mark off. Wonkka keeps only who was
 *     absent from a class, so there is no separate "came" mark to set or to clear, and the
 *     enrollment's {@code attendance} reads {@code attended} afterwards. One of {@code attended},
 *     {@code no_show}, {@code clear}.
 */
public record EnrollmentAttendance(
    @SerializedName("attendance") String attendance) {
  /** A {@code EnrollmentAttendance} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String attendance;

    private Builder() {}

    /**
     * {@code no_show}: they did not come, which gives the seat back. {@code attended} and {@code
     * clear} do the same thing: both take that mark off. Wonkka keeps only who was absent from a
     * class, so there is no separate "came" mark to set or to clear, and the enrollment's {@code
     * attendance} reads {@code attended} afterwards. One of {@code attended}, {@code no_show},
     * {@code clear}.
     */
    public Builder attendance(String attendance) {
      this.attendance = attendance;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public EnrollmentAttendance build() {
      return new EnrollmentAttendance(
          Objects.requireNonNull(attendance, "attendance"));
    }
  }
}
