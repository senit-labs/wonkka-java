# Wonkka Java SDK

The official client for the [Wonkka API](https://wonkka.app/developers). It
runs on Java 17 and later, on the JDK's own HTTP client; its only dependency
is Gson, because the JDK reads no JSON.

```xml
<dependency>
  <groupId>app.wonkka</groupId>
  <artifactId>wonkka</artifactId>
  <version>1.2.1</version>
</dependency>
```

```java
import app.wonkka.*;

Wonkka wonkka = new Wonkka(System.getenv("WONKKA_API_KEY"));

List<Order> orders =
    wonkka.orders().list(new OrdersListParams().status("confirmed")).data();
```

A key that starts with `wk_test_` talks to the sandbox: no money moves and no
real customer is written to.

One instance can be shared between threads.

## Options

`Wonkka.builder()` sets what differs from the defaults:

```java
Wonkka wonkka =
    Wonkka.builder()
        .apiKey(System.getenv("WONKKA_API_KEY"))
        .timeout(Duration.ofSeconds(10))
        .maxRetries(0)
        .build();
```

- `timeout`: how long to wait for each answer, 30 seconds by default.
- `maxRetries`: how many times a request is sent again, 2 by default; 0 never
  retries.
- `baseUrl`: where the API answers. It must be `https`, or `http` on
  `localhost`: anywhere else the key would travel in the clear.

A request is sent again when it got no answer (the connection failed or the
timeout passed), when the status is 408, 429, 500, 502, 503 or 504, or when
the code is `idempotency.in_progress`. The client waits what the API's
`Retry-After` asks, at most 60 seconds, or a growing, randomized wait of up
to 8 seconds.

Every request that is not a `GET` carries an `Idempotency-Key`, a random UUID
made once per call and kept on its retries: a write that was applied but
whose answer was lost is answered again, never applied twice.

## Sending data

Everything the API answers with or takes is a record. Those a request sends
have a builder, so only what you set is written:

```java
Order order =
    wonkka.orders().create(
        OrderCreate.builder()
            .customerId("ext:C-1")
            .items(List.of(OrderCreateItemsItem.builder().productId("ext:P-3").quantity(2).build()))
            .build());
```

A field left unset, or set to `null`, is left out of the request, except
one the API requires: `new CustomerNotesWrite(null)` sends `"notes": null`,
which clears the notes. For an optional field the typed methods cannot send
an explicit `null`. Where the API reads `null` as "clear this field", send
the body as JSON with `request`, which keeps it:

```java
JsonObject body = new JsonObject();
body.add("email", JsonNull.INSTANCE);
wonkka.request("PUT", "/customers/ext:C-1", null, body);
```

Fields that hold one of a few strings (`status`, `type`) are a `String`, with
the values listed in their Javadoc. An event's `data`, which is a different
object for each type, is a Gson `JsonElement`.

## Every page of a list

```java
for (Product product : Wonkka.paginate(wonkka.products()::list, new ProductsListParams().limit(100))) {
  System.out.println(product.name());
}
```

`Wonkka.stream` does the same as a `Stream`. Pages are asked for as they are
needed.

## Errors

A request the API refuses throws a `WonkkaException` (unchecked). Branch on
its `code()`, which never changes; the message is for people. It also carries
`status()`, `requestId()` and, for an invalid request, `issues()`.

```java
try {
  wonkka.orders().progress(orderId, OrderProgress.builder().status("ready").build());
} catch (WonkkaException error) {
  if (!error.code().equals("order.cannot_move")) {
    throw error;
  }
}
```

A request that never got an answer (no network, a timeout) throws a
`WonkkaConnectionException` once its retries ran out; `getCause()` is the
last failure. It is not a `WonkkaException`: there is no code to branch on.

## Webhooks

`Webhooks.verify` checks the signature against the raw body and returns the
event. It throws `WebhookVerificationException` when the request does not
come from Wonkka.

```java
Event event = Webhooks.verify(rawBody, headers, System.getenv("WONKKA_WEBHOOK_SECRET"));
if (event.type().equals("order.created")) {
  JsonElement order = event.data();
}
```

The client is generated from the API's contract, so its methods and types
are always the ones the API answers with.
