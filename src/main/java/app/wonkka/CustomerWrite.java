// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param phone In E.164 format.
 * @param whatsappOptedOut Send {@code true} to record that the customer asked not to be written to:
 *     Wonkka stops its automatic WhatsApp messages to them. It cannot be cleared here: writing
 *     again is the customer's own decision.
 */
public record CustomerWrite(
    @SerializedName("name") String name,
    @SerializedName("phone") String phone,
    @SerializedName("email") String email,
    @SerializedName("document") CustomerWriteDocument document,
    @SerializedName("default_address") String defaultAddress,
    @SerializedName("whatsapp_opted_out") Boolean whatsappOptedOut) {
  /** A {@code CustomerWrite} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String name;
    private String phone;
    private String email;
    private CustomerWriteDocument document;
    private String defaultAddress;
    private Boolean whatsappOptedOut;

    private Builder() {}

    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /** In E.164 format. */
    public Builder phone(String phone) {
      this.phone = phone;
      return this;
    }

    public Builder email(String email) {
      this.email = email;
      return this;
    }

    public Builder document(CustomerWriteDocument document) {
      this.document = document;
      return this;
    }

    public Builder defaultAddress(String defaultAddress) {
      this.defaultAddress = defaultAddress;
      return this;
    }

    /**
     * Send {@code true} to record that the customer asked not to be written to: Wonkka stops its
     * automatic WhatsApp messages to them. It cannot be cleared here: writing again is the
     * customer's own decision.
     */
    public Builder whatsappOptedOut(boolean whatsappOptedOut) {
      this.whatsappOptedOut = whatsappOptedOut;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public CustomerWrite build() {
      return new CustomerWrite(
          name,
          phone,
          email,
          document,
          defaultAddress,
          whatsappOptedOut);
    }
  }
}
