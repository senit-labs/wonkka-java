// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * @param externalId Your own code for the product. It decides which product is updated; a new code
 *     creates one.
 * @param name Required to create a product.
 * @param alternateNames Other names customers use for it; the WhatsApp assistant understands them
 *     and its search finds it by them. Up to 8, 40 characters each. The list replaces the one
 *     stored, without repeats or the name itself; send it empty to clear them. Left out, they stay
 *     as they are.
 * @param price The list price, in the minor unit. Required to create a product.
 * @param category Created when the location has no category by that name.
 * @param stock Units on hand; {@code null} stops counting. Left as it is when omitted, and for
 *     products sold by date.
 * @param featured Whether the business recommends it first.
 * @param foodLabels For food: who it suits and the allergens it contains. The list replaces the one
 *     it had; left out, it stays. A dish that is {@code gluten_free} cannot also be {@code
 *     contains_gluten}. Families take none: each variant has its own. One of {@code gluten_free},
 *     {@code vegan}, {@code vegetarian}, {@code lactose_free}, {@code contains_gluten}, {@code
 *     contains_milk}, {@code contains_egg}, {@code contains_fish}, {@code contains_shellfish},
 *     {@code contains_peanuts}, {@code contains_nuts}, {@code contains_soy}, {@code
 *     contains_sesame}, {@code contains_sulphites}.
 * @param active {@code false} withdraws the product: customers are no longer offered it, and its
 *     history stays. {@code true} brings it back. Withdrawing a family withdraws its variants.
 * @param kind {@code family} creates or updates a family: a name that groups variants, with no
 *     price or stock of its own. {@code bundle} creates a bundle or turns a product into one: it is
 *     sold at its own price and delivers its {@code components}. Left out, a product sold as is,
 *     and a bundle stays a bundle. A product never becomes a family, nor a family a product. One of
 *     {@code item}, {@code family}, {@code bundle}.
 * @param components What one unit of a bundle delivers, only with {@code kind} set to {@code
 *     bundle}. The list replaces the one the bundle had; left out, a bundle keeps its components.
 *     Each one is a product sold as is, counted from its own stock: not a family, another bundle or
 *     a product sold by date.
 * @param parentExternalId The {@code external_id} of the family this product is a variant of; the
 *     family may come earlier in the same request. {@code null} takes it out of its family. Left as
 *     it is when omitted.
 * @param variantLabel What tells this variant apart inside its family, unique in it. Only for a
 *     product with a family.
 * @param paymentPrices What the product costs paid a certain way. The list replaces the one the
 *     product had: send it empty to charge {@code price} however it is paid.
 * @param imageUrl A public {@code http(s)} address of a JPEG or PNG. Wonkka copies it in the
 *     background.
 */
public record ProductWrite(
    @SerializedName("external_id") String externalId,
    @SerializedName("name") String name,
    @SerializedName("alternate_names") List<String> alternateNames,
    @SerializedName("price") ProductWritePrice price,
    @SerializedName("category") String category,
    @SerializedName("stock") Long stock,
    @SerializedName("description") String description,
    @SerializedName("featured") Boolean featured,
    @SerializedName("food_labels") List<String> foodLabels,
    @SerializedName("active") Boolean active,
    @SerializedName("kind") String kind,
    @SerializedName("components") List<ProductWriteComponentsItem> components,
    @SerializedName("parent_external_id") String parentExternalId,
    @SerializedName("variant_label") String variantLabel,
    @SerializedName("payment_prices") List<ProductWritePaymentPricesItem> paymentPrices,
    @SerializedName("image_url") String imageUrl) {
  /** A {@code ProductWrite} to fill: set its fields, then call {@link Builder#build()}. */
  public static Builder builder() {
    return new Builder();
  }

  /** What is never set is left out of the request. */
  public static final class Builder {
    private String externalId;
    private String name;
    private List<String> alternateNames;
    private ProductWritePrice price;
    private String category;
    private Long stock;
    private String description;
    private Boolean featured;
    private List<String> foodLabels;
    private Boolean active;
    private String kind;
    private List<ProductWriteComponentsItem> components;
    private String parentExternalId;
    private String variantLabel;
    private List<ProductWritePaymentPricesItem> paymentPrices;
    private String imageUrl;

    private Builder() {}

    /**
     * Your own code for the product. It decides which product is updated; a new code creates one.
     */
    public Builder externalId(String externalId) {
      this.externalId = externalId;
      return this;
    }

    /** Required to create a product. */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Other names customers use for it; the WhatsApp assistant understands them and its search
     * finds it by them. Up to 8, 40 characters each. The list replaces the one stored, without
     * repeats or the name itself; send it empty to clear them. Left out, they stay as they are.
     */
    public Builder alternateNames(List<String> alternateNames) {
      this.alternateNames = alternateNames;
      return this;
    }

    /** The list price, in the minor unit. Required to create a product. */
    public Builder price(ProductWritePrice price) {
      this.price = price;
      return this;
    }

    /** Created when the location has no category by that name. */
    public Builder category(String category) {
      this.category = category;
      return this;
    }

    /**
     * Units on hand; {@code null} stops counting. Left as it is when omitted, and for products sold
     * by date.
     */
    public Builder stock(long stock) {
      this.stock = stock;
      return this;
    }

    public Builder description(String description) {
      this.description = description;
      return this;
    }

    /** Whether the business recommends it first. */
    public Builder featured(boolean featured) {
      this.featured = featured;
      return this;
    }

    /**
     * For food: who it suits and the allergens it contains. The list replaces the one it had; left
     * out, it stays. A dish that is {@code gluten_free} cannot also be {@code contains_gluten}.
     * Families take none: each variant has its own. One of {@code gluten_free}, {@code vegan},
     * {@code vegetarian}, {@code lactose_free}, {@code contains_gluten}, {@code contains_milk},
     * {@code contains_egg}, {@code contains_fish}, {@code contains_shellfish}, {@code
     * contains_peanuts}, {@code contains_nuts}, {@code contains_soy}, {@code contains_sesame},
     * {@code contains_sulphites}.
     */
    public Builder foodLabels(List<String> foodLabels) {
      this.foodLabels = foodLabels;
      return this;
    }

    /**
     * {@code false} withdraws the product: customers are no longer offered it, and its history
     * stays. {@code true} brings it back. Withdrawing a family withdraws its variants.
     */
    public Builder active(boolean active) {
      this.active = active;
      return this;
    }

    /**
     * {@code family} creates or updates a family: a name that groups variants, with no price or
     * stock of its own. {@code bundle} creates a bundle or turns a product into one: it is sold at
     * its own price and delivers its {@code components}. Left out, a product sold as is, and a
     * bundle stays a bundle. A product never becomes a family, nor a family a product. One of
     * {@code item}, {@code family}, {@code bundle}.
     */
    public Builder kind(String kind) {
      this.kind = kind;
      return this;
    }

    /**
     * What one unit of a bundle delivers, only with {@code kind} set to {@code bundle}. The list
     * replaces the one the bundle had; left out, a bundle keeps its components. Each one is a
     * product sold as is, counted from its own stock: not a family, another bundle or a product
     * sold by date.
     */
    public Builder components(List<ProductWriteComponentsItem> components) {
      this.components = components;
      return this;
    }

    /**
     * The {@code external_id} of the family this product is a variant of; the family may come
     * earlier in the same request. {@code null} takes it out of its family. Left as it is when
     * omitted.
     */
    public Builder parentExternalId(String parentExternalId) {
      this.parentExternalId = parentExternalId;
      return this;
    }

    /**
     * What tells this variant apart inside its family, unique in it. Only for a product with a
     * family.
     */
    public Builder variantLabel(String variantLabel) {
      this.variantLabel = variantLabel;
      return this;
    }

    /**
     * What the product costs paid a certain way. The list replaces the one the product had: send it
     * empty to charge {@code price} however it is paid.
     */
    public Builder paymentPrices(List<ProductWritePaymentPricesItem> paymentPrices) {
      this.paymentPrices = paymentPrices;
      return this;
    }

    /** A public {@code http(s)} address of a JPEG or PNG. Wonkka copies it in the background. */
    public Builder imageUrl(String imageUrl) {
      this.imageUrl = imageUrl;
      return this;
    }

    /**
     * @throws NullPointerException when a field the API requires was not set
     */
    public ProductWrite build() {
      return new ProductWrite(
          Objects.requireNonNull(externalId, "externalId"),
          name,
          alternateNames,
          price,
          category,
          stock,
          description,
          featured,
          foodLabels,
          active,
          kind,
          components,
          parentExternalId,
          variantLabel,
          paymentPrices,
          imageUrl);
    }
  }
}
