// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import java.util.LinkedHashMap;
import java.util.Map;

/** The query of {@code bookings().retrieveServiceAvailability}: Retrieve a service's free times. */
public final class BookingsRetrieveServiceAvailabilityParams {
  private String date;
  private String dateFrom;
  private String dateTo;
  private String professionalId;
  private Long stayUnits;

  public BookingsRetrieveServiceAvailabilityParams() {}

  public BookingsRetrieveServiceAvailabilityParams date(String date) {
    this.date = date;
    return this;
  }

  public BookingsRetrieveServiceAvailabilityParams dateFrom(String dateFrom) {
    this.dateFrom = dateFrom;
    return this;
  }

  public BookingsRetrieveServiceAvailabilityParams dateTo(String dateTo) {
    this.dateTo = dateTo;
    return this;
  }

  public BookingsRetrieveServiceAvailabilityParams professionalId(String professionalId) {
    this.professionalId = professionalId;
    return this;
  }

  public BookingsRetrieveServiceAvailabilityParams stayUnits(long stayUnits) {
    this.stayUnits = stayUnits;
    return this;
  }

  Map<String, Object> toQuery() {
    Map<String, Object> query = new LinkedHashMap<>();
    query.put("date", date);
    query.put("date_from", dateFrom);
    query.put("date_to", dateTo);
    query.put("professional_id", professionalId);
    query.put("stay_units", stayUnits);
    return query;
  }
}
