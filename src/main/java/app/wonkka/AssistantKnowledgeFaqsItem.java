// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

public record AssistantKnowledgeFaqsItem(
    @SerializedName("id") String id,
    @SerializedName("question") String question,
    @SerializedName("answer") String answer) {}
