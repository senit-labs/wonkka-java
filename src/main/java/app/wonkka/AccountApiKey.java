// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * @param scopes One of {@code locations:read}, {@code products:read}, {@code products:write},
 *     {@code customers:read}, {@code customers:write}, {@code customers.notes:read}, {@code
 *     customers.notes:write}, {@code records:read}, {@code records:write}, {@code
 *     conversations:read}, {@code conversations:write}, {@code messages:read}, {@code
 *     surveys:read}, {@code assistant.knowledge:read}, {@code assistant.knowledge:write}, {@code
 *     orders:read}, {@code orders:write}, {@code bookings:read}, {@code bookings:write}, {@code
 *     services:write}, {@code classes:read}, {@code classes:write}, {@code memberships:read},
 *     {@code memberships:write}, {@code work_orders:read}, {@code work_orders:write}, {@code
 *     dining:read}, {@code dining:write}, {@code access:read}, {@code access:write}, {@code
 *     payments:read}, {@code payments:write}, {@code refunds:write}, {@code invoices:read}, {@code
 *     events:read}, {@code webhooks:read}, {@code webhooks:write}.
 * @param locationId The only location the key reaches, or null when it reaches all.
 */
public record AccountApiKey(
    @SerializedName("id") String id,
    @SerializedName("name") String name,
    @SerializedName("scopes") List<String> scopes,
    @SerializedName("location_id") String locationId) {}
