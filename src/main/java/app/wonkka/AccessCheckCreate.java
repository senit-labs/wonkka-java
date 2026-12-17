// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param document The document number the person shows.
 * @param accessCode The member's access code, as Wonkka gave it to them.
 * @param customerId The customer's {@code id}, or {@code ext:} followed by your {@code
 *     external_id}, when your system already knows who it is.
 */
public record AccessCheckCreate(
    @SerializedName("document") String document,
    @SerializedName("access_code") String accessCode,
    @SerializedName("customer_id") String customerId) {
  /** A {@code AccessCheckCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String document;
    private String accessCode;
    private String customerId;

    private Builder() {}

    /** The document number the person shows. */
    public Builder document(String document) {
      this.document = document;
      return this;
    }

    /** The member's access code, as Wonkka gave it to them. */
    public Builder accessCode(String accessCode) {
      this.accessCode = accessCode;
      return this;
    }

    /**
     * The customer's {@code id}, or {@code ext:} followed by your {@code external_id}, when your
     * system already knows who it is.
     */
    public Builder customerId(String customerId) {
      this.customerId = customerId;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public AccessCheckCreate build() {
      return new AccessCheckCreate(
          document,
          accessCode,
          customerId);
    }
  }
}
