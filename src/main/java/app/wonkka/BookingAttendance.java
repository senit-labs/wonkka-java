// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * @param attendance {@code attended}: the customer came. {@code no_show}: they did not. {@code
 *     clear}: takes the mark back, and the booking's {@code attendance} reads null again. One of
 *     {@code attended}, {@code no_show}, {@code clear}.
 */
public record BookingAttendance(
    @SerializedName("attendance") String attendance) {
  /** A {@code BookingAttendance} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String attendance;

    private Builder() {}

    /**
     * {@code attended}: the customer came. {@code no_show}: they did not. {@code clear}: takes the
     * mark back, and the booking's {@code attendance} reads null again. One of {@code attended},
     * {@code no_show}, {@code clear}.
     */
    public Builder attendance(String attendance) {
      this.attendance = attendance;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public BookingAttendance build() {
      return new BookingAttendance(
          Objects.requireNonNull(attendance, "attendance"));
    }
  }
}
