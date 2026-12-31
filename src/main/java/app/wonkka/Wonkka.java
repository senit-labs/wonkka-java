// Generated from the API's contract. Do not edit: change the contract and generate it again.
package app.wonkka;

import com.google.gson.JsonElement;
import java.time.Duration;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * The Wonkka API. One instance is enough for a whole application: it is safe to share between
 * threads.
 *
 * <pre>{@code
 * Wonkka wonkka = new Wonkka(System.getenv("WONKKA_API_KEY"));
 * ProductList products = wonkka.products().list(new ProductsListParams().limit(100));
 * }</pre>
 */
public final class Wonkka {
  public static final String DEFAULT_BASE_URL = "https://api.wonkka.app/v1";
  public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);
  public static final int DEFAULT_MAX_RETRIES = 2;

  private final Transport transport;
  private final AccountResource account;
  private final LocationsResource locations;
  private final ProductsResource products;
  private final DiscountsResource discounts;
  private final CustomersResource customers;
  private final RecordsResource records;
  private final ConversationsResource conversations;
  private final SurveysResource surveys;
  private final AssistantResource assistant;
  private final OrdersResource orders;
  private final BookingsResource bookings;
  private final ClassesResource classes;
  private final EnrollmentsResource enrollments;
  private final MembershipsResource memberships;
  private final AccessResource access;
  private final PaymentsResource payments;
  private final WorkOrdersResource workOrders;
  private final DiningRoomResource diningRoom;
  private final InvoicesResource invoices;
  private final WebhooksResource webhooks;
  private final EventsResource events;

  public Wonkka(String apiKey) {
    this(apiKey, DEFAULT_BASE_URL, DEFAULT_TIMEOUT, DEFAULT_MAX_RETRIES);
  }

  public Wonkka(String apiKey, String baseUrl) {
    this(apiKey, baseUrl, DEFAULT_TIMEOUT, DEFAULT_MAX_RETRIES);
  }

  /**
   * @param timeout how long to wait for each answer
   */
  public Wonkka(String apiKey, String baseUrl, Duration timeout) {
    this(apiKey, baseUrl, timeout, DEFAULT_MAX_RETRIES);
  }

  private Wonkka(String apiKey, String baseUrl, Duration timeout, int maxRetries) {
    this.transport = new Transport(apiKey, baseUrl, timeout, maxRetries);
    this.account = new AccountResource(transport);
    this.locations = new LocationsResource(transport);
    this.products = new ProductsResource(transport);
    this.discounts = new DiscountsResource(transport);
    this.customers = new CustomersResource(transport);
    this.records = new RecordsResource(transport);
    this.conversations = new ConversationsResource(transport);
    this.surveys = new SurveysResource(transport);
    this.assistant = new AssistantResource(transport);
    this.orders = new OrdersResource(transport);
    this.bookings = new BookingsResource(transport);
    this.classes = new ClassesResource(transport);
    this.enrollments = new EnrollmentsResource(transport);
    this.memberships = new MembershipsResource(transport);
    this.access = new AccessResource(transport);
    this.payments = new PaymentsResource(transport);
    this.workOrders = new WorkOrdersResource(transport);
    this.diningRoom = new DiningRoomResource(transport);
    this.invoices = new InvoicesResource(transport);
    this.webhooks = new WebhooksResource(transport);
    this.events = new EventsResource(transport);
  }

  /**
   * A client to configure: set what differs from the defaults, then call {@link Builder#build()}.
   *
   * <pre>{@code
   * Wonkka wonkka =
   *     Wonkka.builder().apiKey(System.getenv("WONKKA_API_KEY")).maxRetries(0).build();
   * }</pre>
   */
  public static Builder builder() {
    return new Builder();
  }

  /** The options of a client. Only the API key is required. */
  public static final class Builder {
    private String apiKey;
    private String baseUrl = DEFAULT_BASE_URL;
    private Duration timeout = DEFAULT_TIMEOUT;
    private int maxRetries = DEFAULT_MAX_RETRIES;

    private Builder() {}

    /** A key from Settings, API: {@code wk_live_...}, or {@code wk_test_...} for the sandbox. */
    public Builder apiKey(String apiKey) {
      this.apiKey = apiKey;
      return this;
    }

    /** Where the API answers. Defaults to Wonkka's own. */
    public Builder baseUrl(String baseUrl) {
      this.baseUrl = baseUrl;
      return this;
    }

    /** How long to wait for each answer before giving up on it. Defaults to 30 seconds. */
    public Builder timeout(Duration timeout) {
      this.timeout = timeout;
      return this;
    }

    /**
     * How many times a request that failed on the way or on Wonkka's side is sent again.
     * Defaults to 2; 0 never retries.
     */
    public Builder maxRetries(int maxRetries) {
      this.maxRetries = maxRetries;
      return this;
    }

    public Wonkka build() {
      return new Wonkka(apiKey, baseUrl, timeout, maxRetries);
    }
  }

  public AccountResource account() {
    return account;
  }

  public LocationsResource locations() {
    return locations;
  }

  public ProductsResource products() {
    return products;
  }

  public DiscountsResource discounts() {
    return discounts;
  }

  public CustomersResource customers() {
    return customers;
  }

  public RecordsResource records() {
    return records;
  }

  public ConversationsResource conversations() {
    return conversations;
  }

  public SurveysResource surveys() {
    return surveys;
  }

  public AssistantResource assistant() {
    return assistant;
  }

  public OrdersResource orders() {
    return orders;
  }

  public BookingsResource bookings() {
    return bookings;
  }

  public ClassesResource classes() {
    return classes;
  }

  public EnrollmentsResource enrollments() {
    return enrollments;
  }

  public MembershipsResource memberships() {
    return memberships;
  }

  public AccessResource access() {
    return access;
  }

  public PaymentsResource payments() {
    return payments;
  }

  public WorkOrdersResource workOrders() {
    return workOrders;
  }

  public DiningRoomResource diningRoom() {
    return diningRoom;
  }

  public InvoicesResource invoices() {
    return invoices;
  }

  public WebhooksResource webhooks() {
    return webhooks;
  }

  public EventsResource events() {
    return events;
  }

  /**
   * Every item of a list, page after page; a page is asked for when the one before runs out.
   *
   * <pre>{@code
   * for (Product product : Wonkka.paginate(wonkka.products()::list, new ProductsListParams())) {
   *   ...
   * }
   * }</pre>
   *
   * @param list the method that reads one page: {@code wonkka.products()::list}
   * @param params its query; the walk moves its cursor
   */
  public static <P extends CursorParams<P>, T> Iterable<T> paginate(
      Function<? super P, ? extends Page<T>> list, P params) {
    return Transport.paginate(list, params);
  }

  /** As {@link #paginate}, as a stream. */
  public static <P extends CursorParams<P>, T> Stream<T> stream(
      Function<? super P, ? extends Page<T>> list, P params) {
    return StreamSupport.stream(paginate(list, params).spliterator(), false);
  }

  /**
   * Any request, with its body and answer as plain JSON. The typed methods leave out a field
   * that is null; here a {@code JsonNull} is sent as {@code null}, which is how a field is
   * cleared.
   *
   * @param path under the base URL: {@code /customers/ext:C-1}
   * @param query null for none; a null value is left out
   * @param body null for none
   */
  public JsonElement request(
      String method, String path, Map<String, ?> query, JsonElement body) {
    return transport.request(method, path, query, body, JsonElement.class);
  }

  /** {@code wonkka.account()}. */
  public static final class AccountResource {
    private final Transport transport;

    private AccountResource(Transport transport) {
      this.transport = transport;
    }

    /** Retrieve the account. */
    public Account retrieve() {
      return transport.request(
          "GET", "/account", null, null, Account.class);
    }
  }

  /** {@code wonkka.locations()}. */
  public static final class LocationsResource {
    private final Transport transport;

    private LocationsResource(Transport transport) {
      this.transport = transport;
    }

    /** List locations. */
    public LocationList list(LocationsListParams params) {
      return transport.request(
          "GET", "/locations", params.toQuery(), null, LocationList.class);
    }

    /** List locations. */
    public LocationList list() {
      return list(new LocationsListParams());
    }
  }

  /** {@code wonkka.products()}. */
  public static final class ProductsResource {
    private final Transport transport;

    private ProductsResource(Transport transport) {
      this.transport = transport;
    }

    /** List products. */
    public ProductList list(ProductsListParams params) {
      return transport.request(
          "GET", "/products", params.toQuery(), null, ProductList.class);
    }

    /** List products. */
    public ProductList list() {
      return list(new ProductsListParams());
    }

    /** Retrieve a product. */
    public Product retrieve(String id, ProductsRetrieveParams params) {
      return transport.request(
          "GET", "/products/" + Transport.pathId(id), params.toQuery(), null, Product.class);
    }

    /** Retrieve a product. */
    public Product retrieve(String id) {
      return retrieve(id, new ProductsRetrieveParams());
    }

    /** Sync products. */
    public ProductSync sync(ProductSyncRequest body, ProductsSyncParams params) {
      return transport.request(
          "POST", "/products/batch", params.toQuery(), body, ProductSync.class);
    }

    /** Sync products. */
    public ProductSync sync(ProductSyncRequest body) {
      return sync(body, new ProductsSyncParams());
    }

    /** Delete a product. */
    public ProductDeleted delete(String id, DeleteProductBody body, ProductsDeleteParams params) {
      return transport.request(
          "POST", "/products/" + Transport.pathId(id) + "/delete", params.toQuery(), body, ProductDeleted.class);
    }

    /** Delete a product. */
    public ProductDeleted delete(String id, DeleteProductBody body) {
      return delete(id, body, new ProductsDeleteParams());
    }

    /** Adjust a product's stock. */
    public Product adjustStock(String id, ProductStockAdjustRequest body, ProductsAdjustStockParams params) {
      return transport.request(
          "POST", "/products/" + Transport.pathId(id) + "/stock", params.toQuery(), body, Product.class);
    }

    /** Adjust a product's stock. */
    public Product adjustStock(String id, ProductStockAdjustRequest body) {
      return adjustStock(id, body, new ProductsAdjustStockParams());
    }

    /** List a product's stock adjustments. */
    public StockAdjustmentList listStockAdjustments(String id, ProductsListStockAdjustmentsParams params) {
      return transport.request(
          "GET", "/products/" + Transport.pathId(id) + "/stock-adjustments", params.toQuery(), null, StockAdjustmentList.class);
    }

    /** List a product's stock adjustments. */
    public StockAdjustmentList listStockAdjustments(String id) {
      return listStockAdjustments(id, new ProductsListStockAdjustmentsParams());
    }

    /** Mark products as sold out or available. */
    public ProductAvailabilityList setAvailability(ProductAvailabilityRequest body, ProductsSetAvailabilityParams params) {
      return transport.request(
          "POST", "/products/availability", params.toQuery(), body, ProductAvailabilityList.class);
    }

    /** Mark products as sold out or available. */
    public ProductAvailabilityList setAvailability(ProductAvailabilityRequest body) {
      return setAvailability(body, new ProductsSetAvailabilityParams());
    }

    /** Mark option answers sold out or back. */
    public OptionAnswerAvailabilityList setOptionAnswersAvailability(OptionAnswerAvailabilityRequest body, ProductsSetOptionAnswersAvailabilityParams params) {
      return transport.request(
          "POST", "/product-options/availability", params.toQuery(), body, OptionAnswerAvailabilityList.class);
    }

    /** Mark option answers sold out or back. */
    public OptionAnswerAvailabilityList setOptionAnswersAvailability(OptionAnswerAvailabilityRequest body) {
      return setOptionAnswersAvailability(body, new ProductsSetOptionAnswersAvailabilityParams());
    }

    /** Sync a product's options. */
    public Product syncOptions(String id, ProductOptionsSyncRequest body, ProductsSyncOptionsParams params) {
      return transport.request(
          "PUT", "/products/" + Transport.pathId(id) + "/options", params.toQuery(), body, Product.class);
    }

    /** Sync a product's options. */
    public Product syncOptions(String id, ProductOptionsSyncRequest body) {
      return syncOptions(id, body, new ProductsSyncOptionsParams());
    }

    /** List categories. */
    public CategoryList listCategories(ProductsListCategoriesParams params) {
      return transport.request(
          "GET", "/categories", params.toQuery(), null, CategoryList.class);
    }

    /** List categories. */
    public CategoryList listCategories() {
      return listCategories(new ProductsListCategoriesParams());
    }
  }

  /** {@code wonkka.discounts()}. */
  public static final class DiscountsResource {
    private final Transport transport;

    private DiscountsResource(Transport transport) {
      this.transport = transport;
    }

    /** List promotions. */
    public PromotionList listPromotions(DiscountsListPromotionsParams params) {
      return transport.request(
          "GET", "/promotions", params.toQuery(), null, PromotionList.class);
    }

    /** List promotions. */
    public PromotionList listPromotions() {
      return listPromotions(new DiscountsListPromotionsParams());
    }

    /** List discount codes. */
    public DiscountCodeList listCodes(DiscountsListCodesParams params) {
      return transport.request(
          "GET", "/discount-codes", params.toQuery(), null, DiscountCodeList.class);
    }

    /** List discount codes. */
    public DiscountCodeList listCodes() {
      return listCodes(new DiscountsListCodesParams());
    }

    /** Create a discount code. */
    public DiscountCode createCode(DiscountCodeCreate body, DiscountsCreateCodeParams params) {
      return transport.request(
          "POST", "/discount-codes", params.toQuery(), body, DiscountCode.class);
    }

    /** Create a discount code. */
    public DiscountCode createCode(DiscountCodeCreate body) {
      return createCode(body, new DiscountsCreateCodeParams());
    }

    /** Check a discount code. */
    public DiscountCodeValidation validateCode(DiscountCodeValidate body, DiscountsValidateCodeParams params) {
      return transport.request(
          "POST", "/discount-codes/validate", params.toQuery(), body, DiscountCodeValidation.class);
    }

    /** Check a discount code. */
    public DiscountCodeValidation validateCode(DiscountCodeValidate body) {
      return validateCode(body, new DiscountsValidateCodeParams());
    }

    /** List loyalty cards. */
    public LoyaltyProgramList listLoyaltyPrograms(DiscountsListLoyaltyProgramsParams params) {
      return transport.request(
          "GET", "/loyalty-programs", params.toQuery(), null, LoyaltyProgramList.class);
    }

    /** List loyalty cards. */
    public LoyaltyProgramList listLoyaltyPrograms() {
      return listLoyaltyPrograms(new DiscountsListLoyaltyProgramsParams());
    }

    /** Retrieve a customer's loyalty cards. */
    public CustomerLoyalty retrieveCustomerLoyalty(String id, DiscountsRetrieveCustomerLoyaltyParams params) {
      return transport.request(
          "GET", "/customers/" + Transport.pathId(id) + "/loyalty", params.toQuery(), null, CustomerLoyalty.class);
    }

    /** Retrieve a customer's loyalty cards. */
    public CustomerLoyalty retrieveCustomerLoyalty(String id) {
      return retrieveCustomerLoyalty(id, new DiscountsRetrieveCustomerLoyaltyParams());
    }

    /** List gift cards. */
    public GiftCardList listGiftCards(DiscountsListGiftCardsParams params) {
      return transport.request(
          "GET", "/gift-cards", params.toQuery(), null, GiftCardList.class);
    }

    /** List gift cards. */
    public GiftCardList listGiftCards() {
      return listGiftCards(new DiscountsListGiftCardsParams());
    }

    /** Retrieve a gift card. */
    public GiftCard retrieveGiftCard(String id) {
      return transport.request(
          "GET", "/gift-cards/" + Transport.pathId(id), null, null, GiftCard.class);
    }

    /** Sell a gift card. */
    public GiftCard createGiftCard(GiftCardCreate body, DiscountsCreateGiftCardParams params) {
      return transport.request(
          "POST", "/gift-cards", params.toQuery(), body, GiftCard.class);
    }

    /** Sell a gift card. */
    public GiftCard createGiftCard(GiftCardCreate body) {
      return createGiftCard(body, new DiscountsCreateGiftCardParams());
    }

    /** Cancel a gift card. */
    public GiftCard cancelGiftCard(String id, CancelGiftCardBody body) {
      return transport.request(
          "POST", "/gift-cards/" + Transport.pathId(id) + "/cancel", null, body, GiftCard.class);
    }
  }

  /** {@code wonkka.customers()}. */
  public static final class CustomersResource {
    private final Transport transport;

    private CustomersResource(Transport transport) {
      this.transport = transport;
    }

    /** List customers. */
    public CustomerList list(CustomersListParams params) {
      return transport.request(
          "GET", "/customers", params.toQuery(), null, CustomerList.class);
    }

    /** List customers. */
    public CustomerList list() {
      return list(new CustomersListParams());
    }

    /** Retrieve a customer. */
    public Customer retrieve(String id) {
      return transport.request(
          "GET", "/customers/" + Transport.pathId(id), null, null, Customer.class);
    }

    /** Create or update a customer. */
    public Customer sync(String id, CustomerWrite body, CustomersSyncParams params) {
      return transport.request(
          "PUT", "/customers/" + Transport.pathId(id), params.toQuery(), body, Customer.class);
    }

    /** Create or update a customer. */
    public Customer sync(String id, CustomerWrite body) {
      return sync(id, body, new CustomersSyncParams());
    }

    /** Retrieve a customer's insights. */
    public CustomerInsights retrieveInsights(String id, CustomersRetrieveInsightsParams params) {
      return transport.request(
          "GET", "/customers/" + Transport.pathId(id) + "/insights", params.toQuery(), null, CustomerInsights.class);
    }

    /** Retrieve a customer's insights. */
    public CustomerInsights retrieveInsights(String id) {
      return retrieveInsights(id, new CustomersRetrieveInsightsParams());
    }

    /** Retrieve a customer's notes. */
    public CustomerNotes retrieveNotes(String id) {
      return transport.request(
          "GET", "/customers/" + Transport.pathId(id) + "/notes", null, null, CustomerNotes.class);
    }

    /** Replace a customer's notes. */
    public CustomerNotes updateNotes(String id, CustomerNotesWrite body) {
      return transport.request(
          "PUT", "/customers/" + Transport.pathId(id) + "/notes", null, body, CustomerNotes.class);
    }
  }

  /** {@code wonkka.records()}. */
  public static final class RecordsResource {
    private final Transport transport;

    private RecordsResource(Transport transport) {
      this.transport = transport;
    }

    /** List record types. */
    public RecordTypeList listTypes(RecordsListTypesParams params) {
      return transport.request(
          "GET", "/record-types", params.toQuery(), null, RecordTypeList.class);
    }

    /** List record types. */
    public RecordTypeList listTypes() {
      return listTypes(new RecordsListTypesParams());
    }

    /** Retrieve how a customer stands with their records. */
    public CustomerRecordStanding retrieveCustomerStanding(String id, RecordsRetrieveCustomerStandingParams params) {
      return transport.request(
          "GET", "/customers/" + Transport.pathId(id) + "/record-standing", params.toQuery(), null, CustomerRecordStanding.class);
    }

    /** Retrieve how a customer stands with their records. */
    public CustomerRecordStanding retrieveCustomerStanding(String id) {
      return retrieveCustomerStanding(id, new RecordsRetrieveCustomerStandingParams());
    }

    /** List a customer's records. */
    public CustomerRecordList listCustomer(String id, RecordsListCustomerParams params) {
      return transport.request(
          "GET", "/customers/" + Transport.pathId(id) + "/records", params.toQuery(), null, CustomerRecordList.class);
    }

    /** List a customer's records. */
    public CustomerRecordList listCustomer(String id) {
      return listCustomer(id, new RecordsListCustomerParams());
    }

    /** Ask a customer for a record. */
    public RecordRequest createRequest(RecordRequestCreate body, RecordsCreateRequestParams params) {
      return transport.request(
          "POST", "/record-requests", params.toQuery(), body, RecordRequest.class);
    }

    /** Ask a customer for a record. */
    public RecordRequest createRequest(RecordRequestCreate body) {
      return createRequest(body, new RecordsCreateRequestParams());
    }

    /** Cancel a record request. */
    public RecordRequest cancelRequest(String id, CancelRecordRequestBody body) {
      return transport.request(
          "POST", "/record-requests/" + Transport.pathId(id) + "/cancel", null, body, RecordRequest.class);
    }
  }

  /** {@code wonkka.conversations()}. */
  public static final class ConversationsResource {
    private final Transport transport;

    private ConversationsResource(Transport transport) {
      this.transport = transport;
    }

    /** List conversations. */
    public ConversationList list(ConversationsListParams params) {
      return transport.request(
          "GET", "/conversations", params.toQuery(), null, ConversationList.class);
    }

    /** List conversations. */
    public ConversationList list() {
      return list(new ConversationsListParams());
    }

    /** Retrieve a conversation. */
    public Conversation retrieve(String id) {
      return transport.request(
          "GET", "/conversations/" + Transport.pathId(id), null, null, Conversation.class);
    }

    /** List a conversation's messages. */
    public MessageList listMessages(String id, ConversationsListMessagesParams params) {
      return transport.request(
          "GET", "/conversations/" + Transport.pathId(id) + "/messages", params.toQuery(), null, MessageList.class);
    }

    /** List a conversation's messages. */
    public MessageList listMessages(String id) {
      return listMessages(id, new ConversationsListMessagesParams());
    }

    /** Send a message. */
    public Message sendMessage(String id, MessageSend body) {
      return transport.request(
          "POST", "/conversations/" + Transport.pathId(id) + "/messages", null, body, Message.class);
    }

    /** Take a conversation. */
    public Conversation hold(String id, HoldConversationBody body) {
      return transport.request(
          "POST", "/conversations/" + Transport.pathId(id) + "/hold", null, body, Conversation.class);
    }

    /** Give a conversation back. */
    public Conversation release(String id, ReleaseConversationBody body) {
      return transport.request(
          "POST", "/conversations/" + Transport.pathId(id) + "/release", null, body, Conversation.class);
    }

    /** Resolve a conversation. */
    public Conversation resolve(String id, ResolveConversationBody body) {
      return transport.request(
          "POST", "/conversations/" + Transport.pathId(id) + "/resolve", null, body, Conversation.class);
    }
  }

  /** {@code wonkka.surveys()}. */
  public static final class SurveysResource {
    private final Transport transport;

    private SurveysResource(Transport transport) {
      this.transport = transport;
    }

    /** List survey responses. */
    public SurveyResponseList listResponses(SurveysListResponsesParams params) {
      return transport.request(
          "GET", "/survey-responses", params.toQuery(), null, SurveyResponseList.class);
    }

    /** List survey responses. */
    public SurveyResponseList listResponses() {
      return listResponses(new SurveysListResponsesParams());
    }
  }

  /** {@code wonkka.assistant()}. */
  public static final class AssistantResource {
    private final Transport transport;

    private AssistantResource(Transport transport) {
      this.transport = transport;
    }

    /** Retrieve the assistant's knowledge. */
    public AssistantKnowledge retrieveKnowledge(AssistantRetrieveKnowledgeParams params) {
      return transport.request(
          "GET", "/assistant/knowledge", params.toQuery(), null, AssistantKnowledge.class);
    }

    /** Retrieve the assistant's knowledge. */
    public AssistantKnowledge retrieveKnowledge() {
      return retrieveKnowledge(new AssistantRetrieveKnowledgeParams());
    }

    /** Update the assistant's knowledge. */
    public AssistantKnowledge updateKnowledge(AssistantKnowledgeWrite body, AssistantUpdateKnowledgeParams params) {
      return transport.request(
          "PUT", "/assistant/knowledge", params.toQuery(), body, AssistantKnowledge.class);
    }

    /** Update the assistant's knowledge. */
    public AssistantKnowledge updateKnowledge(AssistantKnowledgeWrite body) {
      return updateKnowledge(body, new AssistantUpdateKnowledgeParams());
    }
  }

  /** {@code wonkka.orders()}. */
  public static final class OrdersResource {
    private final Transport transport;

    private OrdersResource(Transport transport) {
      this.transport = transport;
    }

    /** List orders. */
    public OrderList list(OrdersListParams params) {
      return transport.request(
          "GET", "/orders", params.toQuery(), null, OrderList.class);
    }

    /** List orders. */
    public OrderList list() {
      return list(new OrdersListParams());
    }

    /** Retrieve an order. */
    public Order retrieve(String id) {
      return transport.request(
          "GET", "/orders/" + Transport.pathId(id), null, null, Order.class);
    }

    /** Create an order. */
    public Order create(OrderCreate body, OrdersCreateParams params) {
      return transport.request(
          "POST", "/orders", params.toQuery(), body, Order.class);
    }

    /** Create an order. */
    public Order create(OrderCreate body) {
      return create(body, new OrdersCreateParams());
    }

    /** Retrieve delivery options. */
    public DeliveryOptions retrieveDeliveryOptions(OrdersRetrieveDeliveryOptionsParams params) {
      return transport.request(
          "GET", "/delivery-options", params.toQuery(), null, DeliveryOptions.class);
    }

    /** Retrieve delivery options. */
    public DeliveryOptions retrieveDeliveryOptions() {
      return retrieveDeliveryOptions(new OrdersRetrieveDeliveryOptionsParams());
    }

    /** Move an order forward. */
    public Order progress(String id, OrderProgress body) {
      return transport.request(
          "POST", "/orders/" + Transport.pathId(id) + "/progress", null, body, Order.class);
    }

    /** Cancel an order. */
    public Order cancel(String id, OrderCancel body) {
      return transport.request(
          "POST", "/orders/" + Transport.pathId(id) + "/cancel", null, body, Order.class);
    }

    /** Change an order. */
    public OrderChange update(String id, OrderUpdate body) {
      return transport.request(
          "PUT", "/orders/" + Transport.pathId(id), null, body, OrderChange.class);
    }

    /** Record a payment collected elsewhere. */
    public Order recordPayment(String id, OrderPayment body) {
      return transport.request(
          "POST", "/orders/" + Transport.pathId(id) + "/payments", null, body, Order.class);
    }

    /** Quote an order. */
    public OrderQuote quote(OrderCreate body, OrdersQuoteParams params) {
      return transport.request(
          "POST", "/orders/quote", params.toQuery(), body, OrderQuote.class);
    }

    /** Quote an order. */
    public OrderQuote quote(OrderCreate body) {
      return quote(body, new OrdersQuoteParams());
    }

    /** Retrieve order settings. */
    public OrderSettings retrieveSettings(OrdersRetrieveSettingsParams params) {
      return transport.request(
          "GET", "/order-settings", params.toQuery(), null, OrderSettings.class);
    }

    /** Retrieve order settings. */
    public OrderSettings retrieveSettings() {
      return retrieveSettings(new OrdersRetrieveSettingsParams());
    }

    /** Reschedule an order. */
    public Order reschedule(String id, OrderReschedule body) {
      return transport.request(
          "POST", "/orders/" + Transport.pathId(id) + "/reschedule", null, body, Order.class);
    }

    /** Announce a delay. */
    public Order delay(String id, OrderDelay body) {
      return transport.request(
          "POST", "/orders/" + Transport.pathId(id) + "/delay", null, body, Order.class);
    }

    /** List quotes. */
    public QuoteList listQuotes(OrdersListQuotesParams params) {
      return transport.request(
          "GET", "/quotes", params.toQuery(), null, QuoteList.class);
    }

    /** List quotes. */
    public QuoteList listQuotes() {
      return listQuotes(new OrdersListQuotesParams());
    }

    /** Retrieve a quote. */
    public Quote retrieveQuote(String id) {
      return transport.request(
          "GET", "/quotes/" + Transport.pathId(id), null, null, Quote.class);
    }
  }

  /** {@code wonkka.bookings()}. */
  public static final class BookingsResource {
    private final Transport transport;

    private BookingsResource(Transport transport) {
      this.transport = transport;
    }

    /** List bookings. */
    public BookingList list(BookingsListParams params) {
      return transport.request(
          "GET", "/bookings", params.toQuery(), null, BookingList.class);
    }

    /** List bookings. */
    public BookingList list() {
      return list(new BookingsListParams());
    }

    /** Retrieve a booking. */
    public Booking retrieve(String id) {
      return transport.request(
          "GET", "/bookings/" + Transport.pathId(id), null, null, Booking.class);
    }

    /** Create a booking. */
    public Booking create(BookingCreate body, BookingsCreateParams params) {
      return transport.request(
          "POST", "/bookings", params.toQuery(), body, Booking.class);
    }

    /** Create a booking. */
    public Booking create(BookingCreate body) {
      return create(body, new BookingsCreateParams());
    }

    /** Cancel a booking. */
    public Booking cancel(String id, BookingCancel body) {
      return transport.request(
          "POST", "/bookings/" + Transport.pathId(id) + "/cancel", null, body, Booking.class);
    }

    /** Create several bookings. */
    public BookingGroup createGroup(BookingGroupCreate body, BookingsCreateGroupParams params) {
      return transport.request(
          "POST", "/booking-groups", params.toQuery(), body, BookingGroup.class);
    }

    /** Create several bookings. */
    public BookingGroup createGroup(BookingGroupCreate body) {
      return createGroup(body, new BookingsCreateGroupParams());
    }

    /** Preview repeating a booking. */
    public BookingRepeatPreview previewRepeat(String id, BookingRepeatPreviewCreate body) {
      return transport.request(
          "POST", "/bookings/" + Transport.pathId(id) + "/repeat/preview", null, body, BookingRepeatPreview.class);
    }

    /** Repeat a booking. */
    public BookingRepeat repeat(String id, BookingRepeatCreate body) {
      return transport.request(
          "POST", "/bookings/" + Transport.pathId(id) + "/repeat", null, body, BookingRepeat.class);
    }

    /** Reschedule a booking. */
    public Booking reschedule(String id, BookingReschedule body) {
      return transport.request(
          "POST", "/bookings/" + Transport.pathId(id) + "/reschedule", null, body, Booking.class);
    }

    /** Retrieve how long a rental can be kept. */
    public RentalExtension retrieveRentalExtension(String id) {
      return transport.request(
          "GET", "/bookings/" + Transport.pathId(id) + "/extension", null, null, RentalExtension.class);
    }

    /** Extend a rental. */
    public Booking extendRental(String id, RentalExtend body) {
      return transport.request(
          "POST", "/bookings/" + Transport.pathId(id) + "/extend", null, body, Booking.class);
    }

    /** Mark a booking's attendance. */
    public Booking markAttendance(String id, BookingAttendance body) {
      return transport.request(
          "POST", "/bookings/" + Transport.pathId(id) + "/attendance", null, body, Booking.class);
    }

    /** Retrieve the booking rules. */
    public BookingSettings retrieveSettings(BookingsRetrieveSettingsParams params) {
      return transport.request(
          "GET", "/booking-settings", params.toQuery(), null, BookingSettings.class);
    }

    /** Retrieve the booking rules. */
    public BookingSettings retrieveSettings() {
      return retrieveSettings(new BookingsRetrieveSettingsParams());
    }

    /** List blocks. */
    public BlockList listBlocks(BookingsListBlocksParams params) {
      return transport.request(
          "GET", "/blocks", params.toQuery(), null, BlockList.class);
    }

    /** List blocks. */
    public BlockList listBlocks() {
      return listBlocks(new BookingsListBlocksParams());
    }

    /** Create a block. */
    public Block createBlock(BlockCreate body, BookingsCreateBlockParams params) {
      return transport.request(
          "POST", "/blocks", params.toQuery(), body, Block.class);
    }

    /** Create a block. */
    public Block createBlock(BlockCreate body) {
      return createBlock(body, new BookingsCreateBlockParams());
    }

    /** Delete a block. */
    public BlockDeleted deleteBlock(String id, DeleteBlockBody body) {
      return transport.request(
          "POST", "/blocks/" + Transport.pathId(id) + "/delete", null, body, BlockDeleted.class);
    }

    /** List hours changes. */
    public HoursChangeList listHoursChanges(BookingsListHoursChangesParams params) {
      return transport.request(
          "GET", "/hours-changes", params.toQuery(), null, HoursChangeList.class);
    }

    /** List hours changes. */
    public HoursChangeList listHoursChanges() {
      return listHoursChanges(new BookingsListHoursChangesParams());
    }

    /** Create an hours change. */
    public HoursChange createHoursChange(HoursChangeCreate body, BookingsCreateHoursChangeParams params) {
      return transport.request(
          "POST", "/hours-changes", params.toQuery(), body, HoursChange.class);
    }

    /** Create an hours change. */
    public HoursChange createHoursChange(HoursChangeCreate body) {
      return createHoursChange(body, new BookingsCreateHoursChangeParams());
    }

    /** Delete an hours change. */
    public HoursChangeDeleted deleteHoursChange(String id, DeleteHoursChangeBody body) {
      return transport.request(
          "POST", "/hours-changes/" + Transport.pathId(id) + "/delete", null, body, HoursChangeDeleted.class);
    }

    /** List services. */
    public ServiceList listServices(BookingsListServicesParams params) {
      return transport.request(
          "GET", "/services", params.toQuery(), null, ServiceList.class);
    }

    /** List services. */
    public ServiceList listServices() {
      return listServices(new BookingsListServicesParams());
    }

    /** Retrieve a service. */
    public Service retrieveService(String id) {
      return transport.request(
          "GET", "/services/" + Transport.pathId(id), null, null, Service.class);
    }

    /** Sync services. */
    public ServiceSync syncServices(ServiceSyncRequest body, BookingsSyncServicesParams params) {
      return transport.request(
          "POST", "/services/batch", params.toQuery(), body, ServiceSync.class);
    }

    /** Sync services. */
    public ServiceSync syncServices(ServiceSyncRequest body) {
      return syncServices(body, new BookingsSyncServicesParams());
    }

    /** Retrieve a service's free times. */
    public Availability retrieveServiceAvailability(String id, BookingsRetrieveServiceAvailabilityParams params) {
      return transport.request(
          "GET", "/services/" + Transport.pathId(id) + "/availability", params.toQuery(), null, Availability.class);
    }

    /** Retrieve a service's free times. */
    public Availability retrieveServiceAvailability(String id) {
      return retrieveServiceAvailability(id, new BookingsRetrieveServiceAvailabilityParams());
    }

    /** List professionals. */
    public ProfessionalList listProfessionals(BookingsListProfessionalsParams params) {
      return transport.request(
          "GET", "/professionals", params.toQuery(), null, ProfessionalList.class);
    }

    /** List professionals. */
    public ProfessionalList listProfessionals() {
      return listProfessionals(new BookingsListProfessionalsParams());
    }

    /** Retrieve a professional. */
    public Professional retrieveProfessional(String id) {
      return transport.request(
          "GET", "/professionals/" + Transport.pathId(id), null, null, Professional.class);
    }

    /** Record a booking's payment collected elsewhere. */
    public Booking recordPayment(String id, BookingPayment body) {
      return transport.request(
          "POST", "/bookings/" + Transport.pathId(id) + "/payments", null, body, Booking.class);
    }
  }

  /** {@code wonkka.classes()}. */
  public static final class ClassesResource {
    private final Transport transport;

    private ClassesResource(Transport transport) {
      this.transport = transport;
    }

    /** List classes. */
    public ClassList list(ClassesListParams params) {
      return transport.request(
          "GET", "/classes", params.toQuery(), null, ClassList.class);
    }

    /** List classes. */
    public ClassList list() {
      return list(new ClassesListParams());
    }

    /** Retrieve a class. */
    public ClassSession retrieve(String id) {
      return transport.request(
          "GET", "/classes/" + Transport.pathId(id), null, null, ClassSession.class);
    }

    /** Cancel a class. */
    public ClassSession cancel(String id, ClassCancel body) {
      return transport.request(
          "POST", "/classes/" + Transport.pathId(id) + "/cancel", null, body, ClassSession.class);
    }

    /** List class services. */
    public ClassServiceList listServices(ClassesListServicesParams params) {
      return transport.request(
          "GET", "/class-services", params.toQuery(), null, ClassServiceList.class);
    }

    /** List class services. */
    public ClassServiceList listServices() {
      return listServices(new ClassesListServicesParams());
    }

    /** List class schedules. */
    public ClassScheduleList listSchedules(ClassesListSchedulesParams params) {
      return transport.request(
          "GET", "/class-schedules", params.toQuery(), null, ClassScheduleList.class);
    }

    /** List class schedules. */
    public ClassScheduleList listSchedules() {
      return listSchedules(new ClassesListSchedulesParams());
    }
  }

  /** {@code wonkka.enrollments()}. */
  public static final class EnrollmentsResource {
    private final Transport transport;

    private EnrollmentsResource(Transport transport) {
      this.transport = transport;
    }

    /** List enrollments. */
    public EnrollmentList list(EnrollmentsListParams params) {
      return transport.request(
          "GET", "/enrollments", params.toQuery(), null, EnrollmentList.class);
    }

    /** List enrollments. */
    public EnrollmentList list() {
      return list(new EnrollmentsListParams());
    }

    /** Retrieve an enrollment. */
    public Enrollment retrieve(String id) {
      return transport.request(
          "GET", "/enrollments/" + Transport.pathId(id), null, null, Enrollment.class);
    }

    /** Create an enrollment. */
    public Enrollment create(EnrollmentCreate body) {
      return transport.request(
          "POST", "/enrollments", null, body, Enrollment.class);
    }

    /** Cancel an enrollment. */
    public Enrollment cancel(String id, EnrollmentCancel body) {
      return transport.request(
          "POST", "/enrollments/" + Transport.pathId(id) + "/cancel", null, body, Enrollment.class);
    }

    /** Mark attendance. */
    public Enrollment markAttendance(String id, EnrollmentAttendance body) {
      return transport.request(
          "POST", "/enrollments/" + Transport.pathId(id) + "/attendance", null, body, Enrollment.class);
    }

    /** Move an enrollment. */
    public Enrollment move(String id, EnrollmentMove body) {
      return transport.request(
          "POST", "/enrollments/" + Transport.pathId(id) + "/move", null, body, Enrollment.class);
    }

    /** Record an enrollment's payment collected elsewhere. */
    public Enrollment recordPayment(String id, EnrollmentPayment body) {
      return transport.request(
          "POST", "/enrollments/" + Transport.pathId(id) + "/payments", null, body, Enrollment.class);
    }
  }

  /** {@code wonkka.memberships()}. */
  public static final class MembershipsResource {
    private final Transport transport;

    private MembershipsResource(Transport transport) {
      this.transport = transport;
    }

    /** List membership plans. */
    public MembershipPlanList listPlans(MembershipsListPlansParams params) {
      return transport.request(
          "GET", "/membership-plans", params.toQuery(), null, MembershipPlanList.class);
    }

    /** List membership plans. */
    public MembershipPlanList listPlans() {
      return listPlans(new MembershipsListPlansParams());
    }

    /** List memberships. */
    public MembershipList list(MembershipsListParams params) {
      return transport.request(
          "GET", "/memberships", params.toQuery(), null, MembershipList.class);
    }

    /** List memberships. */
    public MembershipList list() {
      return list(new MembershipsListParams());
    }

    /** Retrieve a membership. */
    public Membership retrieve(String id) {
      return transport.request(
          "GET", "/memberships/" + Transport.pathId(id), null, null, Membership.class);
    }

    /** Create a membership. */
    public Membership create(MembershipCreate body, MembershipsCreateParams params) {
      return transport.request(
          "POST", "/memberships", params.toQuery(), body, Membership.class);
    }

    /** Create a membership. */
    public Membership create(MembershipCreate body) {
      return create(body, new MembershipsCreateParams());
    }

    /** Cancel a membership. */
    public Membership cancel(String id, MembershipCancel body) {
      return transport.request(
          "POST", "/memberships/" + Transport.pathId(id) + "/cancel", null, body, Membership.class);
    }

    /** Pause a membership. */
    public Membership pause(String id, MembershipPause body) {
      return transport.request(
          "POST", "/memberships/" + Transport.pathId(id) + "/pause", null, body, Membership.class);
    }

    /** Resume a membership. */
    public Membership resume(String id, ResumeMembershipBody body) {
      return transport.request(
          "POST", "/memberships/" + Transport.pathId(id) + "/resume", null, body, Membership.class);
    }

    /** Renew a membership. */
    public Membership renew(String id, MembershipRenew body) {
      return transport.request(
          "POST", "/memberships/" + Transport.pathId(id) + "/renew", null, body, Membership.class);
    }

    /** Set a member's schedule. */
    public Membership setSchedule(String id, MembershipSchedule body) {
      return transport.request(
          "PUT", "/memberships/" + Transport.pathId(id) + "/schedule", null, body, Membership.class);
    }

    /** Set the uses of a benefit. */
    public Membership adjustBenefit(String id, MembershipBenefitAdjust body) {
      return transport.request(
          "POST", "/memberships/" + Transport.pathId(id) + "/benefit-usage", null, body, Membership.class);
    }

    /** List membership coupons. */
    public MembershipCouponList listCoupons(MembershipsListCouponsParams params) {
      return transport.request(
          "GET", "/membership-coupons", params.toQuery(), null, MembershipCouponList.class);
    }

    /** List membership coupons. */
    public MembershipCouponList listCoupons() {
      return listCoupons(new MembershipsListCouponsParams());
    }

    /** Retrieve a member's coupon. */
    public MembershipCouponState retrieveCoupon(String id) {
      return transport.request(
          "GET", "/memberships/" + Transport.pathId(id) + "/coupon", null, null, MembershipCouponState.class);
    }

    /** Preview a member's coupon. */
    public MembershipCouponPreview previewCoupon(String id, MembershipCouponPreviewRequest body) {
      return transport.request(
          "POST", "/memberships/" + Transport.pathId(id) + "/coupon/preview", null, body, MembershipCouponPreview.class);
    }

    /** Set a member's coupon. */
    public MembershipCouponState setCoupon(String id, MembershipCouponSet body) {
      return transport.request(
          "PUT", "/memberships/" + Transport.pathId(id) + "/coupon", null, body, MembershipCouponState.class);
    }
  }

  /** {@code wonkka.access()}. */
  public static final class AccessResource {
    private final Transport transport;

    private AccessResource(Transport transport) {
      this.transport = transport;
    }

    /** Check access. */
    public AccessCheck check(AccessCheckCreate body, AccessCheckParams params) {
      return transport.request(
          "POST", "/access-checks", params.toQuery(), body, AccessCheck.class);
    }

    /** Check access. */
    public AccessCheck check(AccessCheckCreate body) {
      return check(body, new AccessCheckParams());
    }

    /** Create a check-in. */
    public CheckIn createCheckIn(CheckInCreate body) {
      return transport.request(
          "POST", "/check-ins", null, body, CheckIn.class);
    }

    /** List check-ins. */
    public CheckInList listCheckIns(AccessListCheckInsParams params) {
      return transport.request(
          "GET", "/check-ins", params.toQuery(), null, CheckInList.class);
    }

    /** List check-ins. */
    public CheckInList listCheckIns() {
      return listCheckIns(new AccessListCheckInsParams());
    }
  }

  /** {@code wonkka.payments()}. */
  public static final class PaymentsResource {
    private final Transport transport;

    private PaymentsResource(Transport transport) {
      this.transport = transport;
    }

    /** List payments. */
    public PaymentList list(PaymentsListParams params) {
      return transport.request(
          "GET", "/payments", params.toQuery(), null, PaymentList.class);
    }

    /** List payments. */
    public PaymentList list() {
      return list(new PaymentsListParams());
    }

    /** Retrieve a payment. */
    public Payment retrieve(String id) {
      return transport.request(
          "GET", "/payments/" + Transport.pathId(id), null, null, Payment.class);
    }

    /** Ask a customer to pay. */
    public Payment createRequest(PaymentRequest body) {
      return transport.request(
          "POST", "/payment-requests", null, body, Payment.class);
    }

    /** Annul a recorded payment. */
    public Payment void_(String id, PaymentVoid body) {
      return transport.request(
          "POST", "/payments/" + Transport.pathId(id) + "/void", null, body, Payment.class);
    }

    /** Confirm a transfer. */
    public Payment confirm(String id, PaymentConfirm body) {
      return transport.request(
          "POST", "/payments/" + Transport.pathId(id) + "/confirm", null, body, Payment.class);
    }

    /** Reject a reported transfer. */
    public Payment reject(String id, PaymentReject body) {
      return transport.request(
          "POST", "/payments/" + Transport.pathId(id) + "/reject", null, body, Payment.class);
    }

    /** Close a payment link. */
    public Payment cancelRequest(String id, CancelPaymentRequestBody body) {
      return transport.request(
          "POST", "/payment-requests/" + Transport.pathId(id) + "/cancel", null, body, Payment.class);
    }

    /** Charge while the buyer waits. */
    public LiveCharge startLiveCharge(LiveChargeCreate body) {
      return transport.request(
          "POST", "/live-charges", null, body, LiveCharge.class);
    }

    /** Retrieve a live charge. */
    public LiveCharge retrieveLiveCharge(String id) {
      return transport.request(
          "GET", "/live-charges/" + Transport.pathId(id), null, null, LiveCharge.class);
    }

    /** Call off a live charge. */
    public LiveCharge cancelLiveCharge(String id, CancelLiveChargeBody body) {
      return transport.request(
          "POST", "/live-charges/" + Transport.pathId(id) + "/cancel", null, body, LiveCharge.class);
    }

    /** Refund a payment. */
    public Refund refund(String id, RefundCreate body) {
      return transport.request(
          "POST", "/payments/" + Transport.pathId(id) + "/refunds", null, body, Refund.class);
    }

    /** List till shifts. */
    public CashShiftList listCashShifts(PaymentsListCashShiftsParams params) {
      return transport.request(
          "GET", "/cash-shifts", params.toQuery(), null, CashShiftList.class);
    }

    /** List till shifts. */
    public CashShiftList listCashShifts() {
      return listCashShifts(new PaymentsListCashShiftsParams());
    }

    /** Retrieve a till shift. */
    public CashShiftDetail retrieveCashShift(String id, PaymentsRetrieveCashShiftParams params) {
      return transport.request(
          "GET", "/cash-shifts/" + Transport.pathId(id), params.toQuery(), null, CashShiftDetail.class);
    }

    /** Retrieve a till shift. */
    public CashShiftDetail retrieveCashShift(String id) {
      return retrieveCashShift(id, new PaymentsRetrieveCashShiftParams());
    }

    /** List refunds. */
    public RefundList listRefunds(PaymentsListRefundsParams params) {
      return transport.request(
          "GET", "/refunds", params.toQuery(), null, RefundList.class);
    }

    /** List refunds. */
    public RefundList listRefunds() {
      return listRefunds(new PaymentsListRefundsParams());
    }

    /** Retrieve a refund. */
    public Refund retrieveRefund(String id) {
      return transport.request(
          "GET", "/refunds/" + Transport.pathId(id), null, null, Refund.class);
    }

    /** List disputes. */
    public DisputeList listDisputes(PaymentsListDisputesParams params) {
      return transport.request(
          "GET", "/disputes", params.toQuery(), null, DisputeList.class);
    }

    /** List disputes. */
    public DisputeList listDisputes() {
      return listDisputes(new PaymentsListDisputesParams());
    }

    /** Retrieve a dispute. */
    public Dispute retrieveDispute(String id) {
      return transport.request(
          "GET", "/disputes/" + Transport.pathId(id), null, null, Dispute.class);
    }
  }

  /** {@code wonkka.workOrders()}. */
  public static final class WorkOrdersResource {
    private final Transport transport;

    private WorkOrdersResource(Transport transport) {
      this.transport = transport;
    }

    /** List work order stages. */
    public WorkOrderStageList listStages(WorkOrdersListStagesParams params) {
      return transport.request(
          "GET", "/work-order-stages", params.toQuery(), null, WorkOrderStageList.class);
    }

    /** List work order stages. */
    public WorkOrderStageList listStages() {
      return listStages(new WorkOrdersListStagesParams());
    }

    /** List asset kinds. */
    public AssetKindList listAssetKinds(WorkOrdersListAssetKindsParams params) {
      return transport.request(
          "GET", "/asset-kinds", params.toQuery(), null, AssetKindList.class);
    }

    /** List asset kinds. */
    public AssetKindList listAssetKinds() {
      return listAssetKinds(new WorkOrdersListAssetKindsParams());
    }

    /** List assets. */
    public AssetList listAssets(WorkOrdersListAssetsParams params) {
      return transport.request(
          "GET", "/assets", params.toQuery(), null, AssetList.class);
    }

    /** List assets. */
    public AssetList listAssets() {
      return listAssets(new WorkOrdersListAssetsParams());
    }

    /** Retrieve an asset. */
    public Asset retrieveAsset(String id) {
      return transport.request(
          "GET", "/assets/" + Transport.pathId(id), null, null, Asset.class);
    }

    /** Create an asset. */
    public Asset createAsset(AssetCreate body) {
      return transport.request(
          "POST", "/assets", null, body, Asset.class);
    }

    /** Update an asset. */
    public Asset updateAsset(String id, AssetUpdate body) {
      return transport.request(
          "PUT", "/assets/" + Transport.pathId(id), null, body, Asset.class);
    }

    /** List work orders. */
    public WorkOrderList list(WorkOrdersListParams params) {
      return transport.request(
          "GET", "/work-orders", params.toQuery(), null, WorkOrderList.class);
    }

    /** List work orders. */
    public WorkOrderList list() {
      return list(new WorkOrdersListParams());
    }

    /** Retrieve a work order. */
    public WorkOrder retrieve(String id) {
      return transport.request(
          "GET", "/work-orders/" + Transport.pathId(id), null, null, WorkOrder.class);
    }

    /** Create a work order. */
    public WorkOrder create(WorkOrderCreate body) {
      return transport.request(
          "POST", "/work-orders", null, body, WorkOrder.class);
    }

    /** Update a work order. */
    public WorkOrder update(String id, WorkOrderUpdate body) {
      return transport.request(
          "PUT", "/work-orders/" + Transport.pathId(id), null, body, WorkOrder.class);
    }

    /** Add an item to a work order. */
    public WorkOrder addItem(String id, WorkOrderItemCreate body) {
      return transport.request(
          "POST", "/work-orders/" + Transport.pathId(id) + "/items", null, body, WorkOrder.class);
    }

    /** Update a work order item. */
    public WorkOrder updateItem(String id, WorkOrderItemUpdate body) {
      return transport.request(
          "POST", "/work-orders/" + Transport.pathId(id) + "/items/update", null, body, WorkOrder.class);
    }

    /** Delete a work order item. */
    public WorkOrder deleteItem(String id, WorkOrderItemDelete body) {
      return transport.request(
          "POST", "/work-orders/" + Transport.pathId(id) + "/items/delete", null, body, WorkOrder.class);
    }

    /** Send a work order's quote. */
    public WorkOrder sendQuote(String id, SendWorkOrderQuoteBody body) {
      return transport.request(
          "POST", "/work-orders/" + Transport.pathId(id) + "/quote", null, body, WorkOrder.class);
    }

    /** Record answers to a work order's items. */
    public WorkOrder decideItems(String id, WorkOrderDecisions body) {
      return transport.request(
          "POST", "/work-orders/" + Transport.pathId(id) + "/decisions", null, body, WorkOrder.class);
    }

    /** Move a work order to another stage. */
    public WorkOrder move(String id, WorkOrderMove body) {
      return transport.request(
          "POST", "/work-orders/" + Transport.pathId(id) + "/move", null, body, WorkOrder.class);
    }

    /** Record a work order's payment collected elsewhere. */
    public WorkOrder recordPayment(String id, WorkOrderPayment body) {
      return transport.request(
          "POST", "/work-orders/" + Transport.pathId(id) + "/payments", null, body, WorkOrder.class);
    }
  }

  /** {@code wonkka.diningRoom()}. */
  public static final class DiningRoomResource {
    private final Transport transport;

    private DiningRoomResource(Transport transport) {
      this.transport = transport;
    }

    /** List tables. */
    public DiningTableList listTables(DiningRoomListTablesParams params) {
      return transport.request(
          "GET", "/tables", params.toQuery(), null, DiningTableList.class);
    }

    /** List tables. */
    public DiningTableList listTables() {
      return listTables(new DiningRoomListTablesParams());
    }

    /** Retrieve the dining room's settings. */
    public DiningSettings retrieveDiningSettings(DiningRoomRetrieveDiningSettingsParams params) {
      return transport.request(
          "GET", "/dining-settings", params.toQuery(), null, DiningSettings.class);
    }

    /** Retrieve the dining room's settings. */
    public DiningSettings retrieveDiningSettings() {
      return retrieveDiningSettings(new DiningRoomRetrieveDiningSettingsParams());
    }

    /** List table bills. */
    public TableBillList listTableBills(DiningRoomListTableBillsParams params) {
      return transport.request(
          "GET", "/table-bills", params.toQuery(), null, TableBillList.class);
    }

    /** List table bills. */
    public TableBillList listTableBills() {
      return listTableBills(new DiningRoomListTableBillsParams());
    }

    /** Retrieve a table bill. */
    public TableBill retrieveTableBill(String id) {
      return transport.request(
          "GET", "/table-bills/" + Transport.pathId(id), null, null, TableBill.class);
    }

    /** Open a table's bill. */
    public TableBill openTableBill(TableBillCreate body, DiningRoomOpenTableBillParams params) {
      return transport.request(
          "POST", "/table-bills", params.toQuery(), body, TableBill.class);
    }

    /** Open a table's bill. */
    public TableBill openTableBill(TableBillCreate body) {
      return openTableBill(body, new DiningRoomOpenTableBillParams());
    }

    /** Update a table bill. */
    public TableBill updateTableBill(String id, TableBillUpdate body) {
      return transport.request(
          "POST", "/table-bills/" + Transport.pathId(id), null, body, TableBill.class);
    }

    /** Order for a table. */
    public Order createTableBillOrder(String id, TableBillOrder body) {
      return transport.request(
          "POST", "/table-bills/" + Transport.pathId(id) + "/orders", null, body, Order.class);
    }

    /** Move a bill to another table. */
    public TableBill moveTableBill(String id, TableBillMove body) {
      return transport.request(
          "POST", "/table-bills/" + Transport.pathId(id) + "/move", null, body, TableBill.class);
    }

    /** Record a table's payment. */
    public TableBill recordTableBillPayment(String id, TableBillPayment body) {
      return transport.request(
          "POST", "/table-bills/" + Transport.pathId(id) + "/payments", null, body, TableBill.class);
    }

    /** Close a table's bill. */
    public TableBill closeTableBill(String id, CloseTableBillBody body) {
      return transport.request(
          "POST", "/table-bills/" + Transport.pathId(id) + "/close", null, body, TableBill.class);
    }

    /** Retrieve the free times for a table. */
    public TableAvailability retrieveTableAvailability(DiningRoomRetrieveTableAvailabilityParams params) {
      return transport.request(
          "GET", "/table-availability", params.toQuery(), null, TableAvailability.class);
    }

    /** List table reservations. */
    public TableReservationList listTableReservations(DiningRoomListTableReservationsParams params) {
      return transport.request(
          "GET", "/table-reservations", params.toQuery(), null, TableReservationList.class);
    }

    /** List table reservations. */
    public TableReservationList listTableReservations() {
      return listTableReservations(new DiningRoomListTableReservationsParams());
    }

    /** Retrieve a table reservation. */
    public TableReservation retrieveTableReservation(String id) {
      return transport.request(
          "GET", "/table-reservations/" + Transport.pathId(id), null, null, TableReservation.class);
    }

    /** Reserve a table. */
    public TableReservation createTableReservation(TableReservationCreate body, DiningRoomCreateTableReservationParams params) {
      return transport.request(
          "POST", "/table-reservations", params.toQuery(), body, TableReservation.class);
    }

    /** Reserve a table. */
    public TableReservation createTableReservation(TableReservationCreate body) {
      return createTableReservation(body, new DiningRoomCreateTableReservationParams());
    }

    /** Update a table reservation. */
    public TableReservation updateTableReservation(String id, TableReservationUpdate body) {
      return transport.request(
          "POST", "/table-reservations/" + Transport.pathId(id), null, body, TableReservation.class);
    }

    /** Cancel a table reservation. */
    public TableReservation cancelTableReservation(String id, TableReservationCancel body) {
      return transport.request(
          "POST", "/table-reservations/" + Transport.pathId(id) + "/cancel", null, body, TableReservation.class);
    }

    /** Seat a table reservation. */
    public TableReservation seatTableReservation(String id, TableReservationSeat body) {
      return transport.request(
          "POST", "/table-reservations/" + Transport.pathId(id) + "/seat", null, body, TableReservation.class);
    }

    /** Mark a table reservation as a no-show. */
    public TableReservation markTableReservationNoShow(String id, MarkTableReservationNoShowBody body) {
      return transport.request(
          "POST", "/table-reservations/" + Transport.pathId(id) + "/no-show", null, body, TableReservation.class);
    }
  }

  /** {@code wonkka.invoices()}. */
  public static final class InvoicesResource {
    private final Transport transport;

    private InvoicesResource(Transport transport) {
      this.transport = transport;
    }

    /** List invoices. */
    public InvoiceList list(InvoicesListParams params) {
      return transport.request(
          "GET", "/invoices", params.toQuery(), null, InvoiceList.class);
    }

    /** List invoices. */
    public InvoiceList list() {
      return list(new InvoicesListParams());
    }

    /** Retrieve an invoice. */
    public Invoice retrieve(String id) {
      return transport.request(
          "GET", "/invoices/" + Transport.pathId(id), null, null, Invoice.class);
    }
  }

  /** {@code wonkka.webhooks()}. */
  public static final class WebhooksResource {
    private final Transport transport;

    private WebhooksResource(Transport transport) {
      this.transport = transport;
    }

    /** List webhook endpoints. */
    public WebhookEndpointList listEndpoints(WebhooksListEndpointsParams params) {
      return transport.request(
          "GET", "/webhook-endpoints", params.toQuery(), null, WebhookEndpointList.class);
    }

    /** List webhook endpoints. */
    public WebhookEndpointList listEndpoints() {
      return listEndpoints(new WebhooksListEndpointsParams());
    }

    /** Create a webhook endpoint. */
    public WebhookEndpointCreated createEndpoint(WebhookEndpointCreate body) {
      return transport.request(
          "POST", "/webhook-endpoints", null, body, WebhookEndpointCreated.class);
    }

    /** Update a webhook endpoint. */
    public WebhookEndpoint updateEndpoint(String id, WebhookEndpointUpdate body) {
      return transport.request(
          "PUT", "/webhook-endpoints/" + Transport.pathId(id), null, body, WebhookEndpoint.class);
    }

    /** Delete a webhook endpoint. */
    public WebhookEndpointDeleted deleteEndpoint(String id, DeleteWebhookEndpointBody body) {
      return transport.request(
          "POST", "/webhook-endpoints/" + Transport.pathId(id) + "/delete", null, body, WebhookEndpointDeleted.class);
    }

    /** Send a test event. */
    public WebhookTest sendTest(String id, SendTestWebhookBody body) {
      return transport.request(
          "POST", "/webhook-endpoints/" + Transport.pathId(id) + "/test", null, body, WebhookTest.class);
    }

    /** List an endpoint's deliveries. */
    public WebhookDeliveryList listDeliveries(String id, WebhooksListDeliveriesParams params) {
      return transport.request(
          "GET", "/webhook-endpoints/" + Transport.pathId(id) + "/deliveries", params.toQuery(), null, WebhookDeliveryList.class);
    }

    /** List an endpoint's deliveries. */
    public WebhookDeliveryList listDeliveries(String id) {
      return listDeliveries(id, new WebhooksListDeliveriesParams());
    }

    /** Send a delivery again. */
    public WebhookDelivery retryDelivery(String id, RetryWebhookDeliveryBody body) {
      return transport.request(
          "POST", "/webhook-deliveries/" + Transport.pathId(id) + "/retry", null, body, WebhookDelivery.class);
    }
  }

  /** {@code wonkka.events()}. */
  public static final class EventsResource {
    private final Transport transport;

    private EventsResource(Transport transport) {
      this.transport = transport;
    }

    /** List events. */
    public EventList list(EventsListParams params) {
      return transport.request(
          "GET", "/events", params.toQuery(), null, EventList.class);
    }

    /** List events. */
    public EventList list() {
      return list(new EventsListParams());
    }
  }
}
