// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;

/**
 * @param kind One of {@code audio}, {@code document}, {@code image}, {@code video}.
 * @param url The link the panel opens the file with. It answers a member of the team signed in to
 *     Wonkka, not an API key.
 */
public record MessageMedia(
    @SerializedName("kind") String kind,
    @SerializedName("mime_type") String mimeType,
    @SerializedName("filename") String filename,
    @SerializedName("url") String url) {}
