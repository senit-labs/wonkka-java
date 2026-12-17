// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param services From 1 to 50 services.
 */
public record ServiceSyncRequest(
    @SerializedName("services") List<ServiceWrite> services) {
  /** A {@code ServiceSyncRequest} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private List<ServiceWrite> services;

    private Builder() {}

    /** From 1 to 50 services. */
    public Builder services(List<ServiceWrite> services) {
      this.services = services;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ServiceSyncRequest build() {
      return new ServiceSyncRequest(
          Objects.requireNonNull(services, "services"));
    }
  }
}
