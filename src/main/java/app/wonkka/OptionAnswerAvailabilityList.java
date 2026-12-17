// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param object Always {@code list}.
 * @param nextCursor Send it as {@code cursor} to read the next page. Null on the last page.
 */
public record OptionAnswerAvailabilityList(
    @SerializedName("object") String object,
    @SerializedName("data") List<OptionAnswerAvailability> data,
    @SerializedName("next_cursor") String nextCursor)
    implements Page<OptionAnswerAvailability> {}
