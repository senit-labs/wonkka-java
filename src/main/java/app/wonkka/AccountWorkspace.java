// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param country ISO 3166-1 alpha-2 country the business sells in.
 * @param currency ISO 4217 currency of every price in the workspace.
 * @param logoUrl The business's logo. Null when it has none.
 * @param siteUrl The business's public site, where its customers see what it sells: on its own
 *     domain when it has one, else on Wonkka's. Null until the business publishes it.
 */
public record AccountWorkspace(
    @SerializedName("id") String id,
    @SerializedName("name") String name,
    @SerializedName("country") String country,
    @SerializedName("currency") String currency,
    @SerializedName("timezone") String timezone,
    @SerializedName("logo_url") String logoUrl,
    @SerializedName("site_url") String siteUrl) {}
