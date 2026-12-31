// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * The board column it is in.
 *
 * @param kind One of {@code requested}, {@code received}, {@code diagnosis}, {@code quote}, {@code
 *     in_progress}, {@code waiting}, {@code ready}, {@code delivered}, {@code canceled}.
 */
public record WorkOrderStage(
    @SerializedName("id") String id,
    @SerializedName("name") String name,
    @SerializedName("kind") String kind) {}
