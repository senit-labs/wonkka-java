// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param code Letters, digits, {@code -} and {@code _}. Stored in upper case; unique in the
 *     workspace.
 * @param percent The share it takes off, from 0.01 to 100. Send this or {@code amount}.
 * @param amount The amount it takes off the order. Send this or {@code percent}.
 * @param maxDiscount The most it takes off one order.
 * @param minSubtotal What the order must add up to.
 * @param firstPurchaseOnly Only for customers who never bought. Left out, anyone.
 * @param public_ Whether the assistant may offer it. Left out, it may; send {@code false} for a
 *     code only whoever has it knows.
 * @param paymentMethods The ways of paying it is good for. Left out, any. One of {@code online},
 *     {@code online_transfer}, {@code bank_transfer}, {@code cash}.
 * @param productIds The products it discounts: each one's {@code id}, or {@code ext:} followed by
 *     your {@code external_id}. Left out with {@code category_ids}, everything.
 */
public record DiscountCodeCreate(
    @SerializedName("code") String code,
    @SerializedName("description") String description,
    @SerializedName("percent") Double percent,
    @SerializedName("amount") DiscountCodeCreateAmount amount,
    @SerializedName("max_discount") DiscountCodeCreateMaxDiscount maxDiscount,
    @SerializedName("min_subtotal") DiscountCodeCreateMinSubtotal minSubtotal,
    @SerializedName("starts_at") String startsAt,
    @SerializedName("ends_at") String endsAt,
    @SerializedName("max_uses") Long maxUses,
    @SerializedName("max_uses_per_customer") Long maxUsesPerCustomer,
    @SerializedName("first_purchase_only") Boolean firstPurchaseOnly,
    @SerializedName("public") Boolean public_,
    @SerializedName("payment_methods") List<String> paymentMethods,
    @SerializedName("product_ids") List<String> productIds,
    @SerializedName("category_ids") List<String> categoryIds) {
  /** A {@code DiscountCodeCreate} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String code;
    private String description;
    private Double percent;
    private DiscountCodeCreateAmount amount;
    private DiscountCodeCreateMaxDiscount maxDiscount;
    private DiscountCodeCreateMinSubtotal minSubtotal;
    private String startsAt;
    private String endsAt;
    private Long maxUses;
    private Long maxUsesPerCustomer;
    private Boolean firstPurchaseOnly;
    private Boolean public_;
    private List<String> paymentMethods;
    private List<String> productIds;
    private List<String> categoryIds;

    private Builder() {}

    /** Letters, digits, {@code -} and {@code _}. Stored in upper case; unique in the workspace. */
    public Builder code(String code) {
      this.code = code;
      return this;
    }

    public Builder description(String description) {
      this.description = description;
      return this;
    }

    /** The share it takes off, from 0.01 to 100. Send this or {@code amount}. */
    public Builder percent(double percent) {
      this.percent = percent;
      return this;
    }

    /** The amount it takes off the order. Send this or {@code percent}. */
    public Builder amount(DiscountCodeCreateAmount amount) {
      this.amount = amount;
      return this;
    }

    /** The most it takes off one order. */
    public Builder maxDiscount(DiscountCodeCreateMaxDiscount maxDiscount) {
      this.maxDiscount = maxDiscount;
      return this;
    }

    /** What the order must add up to. */
    public Builder minSubtotal(DiscountCodeCreateMinSubtotal minSubtotal) {
      this.minSubtotal = minSubtotal;
      return this;
    }

    public Builder startsAt(String startsAt) {
      this.startsAt = startsAt;
      return this;
    }

    public Builder endsAt(String endsAt) {
      this.endsAt = endsAt;
      return this;
    }

    public Builder maxUses(long maxUses) {
      this.maxUses = maxUses;
      return this;
    }

    public Builder maxUsesPerCustomer(long maxUsesPerCustomer) {
      this.maxUsesPerCustomer = maxUsesPerCustomer;
      return this;
    }

    /** Only for customers who never bought. Left out, anyone. */
    public Builder firstPurchaseOnly(boolean firstPurchaseOnly) {
      this.firstPurchaseOnly = firstPurchaseOnly;
      return this;
    }

    /**
     * Whether the assistant may offer it. Left out, it may; send {@code false} for a code only
     * whoever has it knows.
     */
    public Builder public_(boolean public_) {
      this.public_ = public_;
      return this;
    }

    /**
     * The ways of paying it is good for. Left out, any. One of {@code online}, {@code
     * online_transfer}, {@code bank_transfer}, {@code cash}.
     */
    public Builder paymentMethods(List<String> paymentMethods) {
      this.paymentMethods = paymentMethods;
      return this;
    }

    /**
     * The products it discounts: each one's {@code id}, or {@code ext:} followed by your {@code
     * external_id}. Left out with {@code category_ids}, everything.
     */
    public Builder productIds(List<String> productIds) {
      this.productIds = productIds;
      return this;
    }

    public Builder categoryIds(List<String> categoryIds) {
      this.categoryIds = categoryIds;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public DiscountCodeCreate build() {
      return new DiscountCodeCreate(
          Objects.requireNonNull(code, "code"),
          description,
          percent,
          amount,
          maxDiscount,
          minSubtotal,
          startsAt,
          endsAt,
          maxUses,
          maxUsesPerCustomer,
          firstPurchaseOnly,
          public_,
          paymentMethods,
          productIds,
          categoryIds);
    }
  }
}
