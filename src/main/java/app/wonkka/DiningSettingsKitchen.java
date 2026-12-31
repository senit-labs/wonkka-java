// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param changesAt When it stops taking orders, or takes them again. Null when that is not known.
 */
public record DiningSettingsKitchen(
    @SerializedName("open") boolean open,
    @SerializedName("changes_at") String changesAt) {}
