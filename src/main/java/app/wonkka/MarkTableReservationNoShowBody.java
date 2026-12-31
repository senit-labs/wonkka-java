// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

public record MarkTableReservationNoShowBody(
) {
  /** A {@code MarkTableReservationNoShowBody} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {

    private Builder() {}

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public MarkTableReservationNoShowBody build() {
      return new MarkTableReservationNoShowBody(
);
    }
  }
}
