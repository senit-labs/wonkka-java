// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * The workspace and the API key behind a request.
 *
 * @param object Always {@code account}.
 * @param environment {@code test} for a {@code wk_test_} key: the sandbox, where no money moves and
 *     no real customer is written to. {@code live} for a {@code wk_live_} key. One of {@code live},
 *     {@code test}.
 * @param modules What the workspace has switched on in the locations the key reaches. An endpoint
 *     of a module that is off answers with its {@code *.not_enabled} error. One of {@code
 *     reservations}, {@code rentals}, {@code classes}, {@code memberships}, {@code access}, {@code
 *     commerce}, {@code counter}, {@code dining}, {@code work_orders}, {@code records}, {@code
 *     payments}, {@code staff}, {@code resources}, {@code analytics}, {@code advanced_catalog},
 *     {@code satisfaction_surveys}, {@code automatic_printing}, {@code electronic_invoicing}.
 */
public record Account(
    @SerializedName("object") String object,
    @SerializedName("environment") String environment,
    @SerializedName("workspace") AccountWorkspace workspace,
    @SerializedName("modules") List<String> modules,
    @SerializedName("api_key") AccountApiKey apiKey) {}
