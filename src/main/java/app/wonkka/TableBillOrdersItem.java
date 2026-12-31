// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

public record TableBillOrdersItem(
    @SerializedName("id") String id,
    @SerializedName("reference") String reference,
    @SerializedName("total") Money total,
    @SerializedName("balance") Money balance) {}
