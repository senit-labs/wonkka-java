// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * How full the class is right now.
 *
 * @param taken Seats nobody else can take: people enrolled, and seats members keep with their fixed
 *     schedule.
 * @param waitlisted People in line for a seat that frees up.
 * @param available Seats one more person can still take.
 */
public record ClassSessionSeats(
    @SerializedName("capacity") long capacity,
    @SerializedName("taken") long taken,
    @SerializedName("waitlisted") long waitlisted,
    @SerializedName("available") long available) {}
