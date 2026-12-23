// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Until when a rental can be kept, and what that costs.
 *
 * @param object Always {@code rental_extension}.
 * @param endsAt When the rental ends now.
 * @param options Every end it can be kept until, soonest first; empty when its unit is taken right
 *     after.
 */
public record RentalExtension(
    @SerializedName("object") String object,
    @SerializedName("booking_id") String bookingId,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("options") List<RentalExtensionOptionsItem> options) {}
