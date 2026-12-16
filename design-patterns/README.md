# SINGLETON

## How can a singleton be broken?

A singleton can be broken via reflection and serialization (all implementations except Enum, because Enum is protected by the JVM).

## How exactly can it be broken?

A singleton promises that there is always only one instance. "Breaking" it means creating another instance while bypassing the pattern.

All of the singleton's protection relies on the private constructor, which prevents calling `new` from outside.

### Reflection

Using reflection (a Java API), we manually find our private constructor in the code, grant ourselves access to it, and this way create a new instance, bypassing the singleton.

### Serialization

Serialization is when we convert an object into bytes. When these bytes are restored back into an object, Java uses neither our constructor nor our `getInstance()` method. It allocates new memory for a new object. (Only if our singleton class implements the `Serializable` interface.)

A regular object is saved as a set of fields, and when the object is restored, the fields are filled in again.

When an enum is restored, Java has saved only the constant's name, so there is nothing to create again. That's why the already existing enum constant is returned.

## IMPLEMENTATION IN SPRING (SINGLETON)

```java
// simplified, inside Spring (DefaultSingletonBeanRegistry)
private final Map<String, Object> singletonObjects = new ConcurrentHashMap<>();

public Object getSingleton(String beanName) {
    Object bean = singletonObjects.get(beanName);    // 1. is it in the map? return it
    if (bean == null) {
        synchronized (singletonObjects) {            // 2. not there — acquire the lock
            bean = singletonObjects.get(beanName);   // 3. second check
            if (bean == null) {
                bean = createBean(beanName);         // 4. create it (via reflection)
                singletonObjects.put(beanName, bean);
            }
        }
    }
    return bean;
}
```
---
# FACTORY METHOD VS FACTORY VS ABSTRACT FACTORY
## Factory Method vs Simple Factory

1. **Fewer classes.** The first and most obvious point is that a simple factory has fewer classes compared to the factory method.

2. **Changing the implementation.** With the factory method, to change the implementation we have to create a new, different object. With a simple factory, we just change the enum parameter that we pass.

3. **What the client knows.** In the factory method, the client knows about the creator itself. In a simple factory, the client only knows about the factory and the parameters it passes. If tomorrow we change the creator, the client will have to be modified, so the change affects the client. With a simple factory, the changes affect only the factory itself.

4. **Creation logic in one place.** In a simple factory, the creation logic is gathered in one class instead of being spread across several classes as in the factory method.

5. **Adding a new type (the downside of a simple factory).** With a simple factory, adding a new type means modifying the factory itself (adding a new `case`), which violates the Open/Closed principle. With the factory method, we add a new creator subclass and don't touch the existing code.

# Factory Method vs Abstract Factory

## Factory Method

The code that uses a product knows only its interface, while the subclass of the creator decides which concrete product to create.

## Abstract Factory

The client receives a family of related products from a single factory, so the products are always compatible with each other. At the same time, the client knows only the interfaces of the factory and the products.

---
# BUILDER

## GoF Builder vs Fluent Builder

### GoF Builder
Separates the construction process from the final representation. It's used when you need many variations of a complex object without huge constructors or a big class hierarchy. A builder interface has different implementations, so the same steps can produce different results, like an `Order` or a `Receipt`. A director keeps ready-made recipes and calls the steps in a fixed order, for example to build an express order or a gift order.

### Fluent Builder
Used when one class has many fields, especially optional ones. A static nested `Builder` sets fields and returns `this`, so calls can be chained. Any method can be skipped, and the field keeps its default value. `build()` validates the data and calls a private constructor, so the object is created fully initialized and immutable.

### Difference
- **GoF**: about the construction process and different representations, has a director, rare in practice
- **Fluent**: about readable creation of one class with many parameters, no director, very common (Lombok `@Builder`)

### When not to use
GoF is overkill when there are only a few variations. For Fluent, if a class has few fields and all of them are required, a constructor or a `record` is simpler.

---
# PROTOTYPE

### What it is
- An object **copies itself** via a `copy()` method
- Used for **complex** objects when you need **many copies** or creation is **expensive**
- The client doesn't need to know the concrete class

### How it works
- **Regular constructor**: creates the original
- **Copy constructor** `(source)`: creates a copy, `super(source)` copies the parent fields
- **Registry** (optional): stores templates in a `Map`, `create(key)` returns **a copy**, not the original

### Shallow vs Deep copy
- **Shallow**: nested objects are shared
- **Deep**: nested objects are copied too

### When not to use
- Objects are simple and cheap to create
- Objects are immutable

---

# CHAIN OF RESPONSIBILITY

A behavioral design pattern that passes a request along a chain of handlers. Each handler decides either to process the request or to pass it to the next one. It is used when it is not known in advance which handler should process a request, or when one request must go through several independent steps, each moved into its own class.

## Pros

The pattern supports the Single Responsibility Principle, since each handler has one responsibility, and the Open/Closed Principle, since new handlers can be added without changing existing ones. The sender does not know which handler will process the request, and handlers can be reordered by rebuilding the chain.

## Cons

A request may go unhandled if it reaches the end of the chain and no handler matches it. The chain is harder to debug because it is not obvious which handler actually processed the request. The order of handlers matters, and a wrong order or a forgotten pass-on silently breaks the logic.

## Types

### GoF: filter (impure)

Every handler checks its part of the request. If the check passes, the request goes to the next handler; if it fails, the chain stops and the request is rejected. The request is accepted only if it passes all handlers, as in order validation.

### GoF: find a handler (pure, classic)

Only one handler processes the request. If a handler can process it, it does so and stops the chain; otherwise it passes the request on. The request is handled by exactly one handler or by none, as in delivery type selection.

### List-based

Handlers implement the interface directly and know nothing about each other. A chain manager stores a `List<Handler>` and iterates over it, stopping on the first failure (filter) or on the first handler that succeeds (find a handler). The order is defined by the list. Spring uses this approach in `SecurityFilterChain` and `ProviderManager`.

### Advantages of the list-based approach

The chain control logic (passing the request on or stopping) lives in a single manager class instead of being spread across the handlers, while each handler keeps only its own processing logic. Since handlers have no `next` reference, the chain cannot be broken by accidentally forgetting to pass the request on. Handlers are also easier to test, because each one can be tested in isolation without setting up the next handler. Finally, the same handler can be reused in several chains, since it is not tied to a specific position in any of them.

---

# BRIDGE

A structural design pattern that splits a class into two independent hierarchies: the abstraction (what we do) and the implementation (how we do it). The abstraction holds a reference to the implementation interface and delegates the work to it. It is used when objects vary in two independent dimensions, such as notification types (order, promo) and delivery channels (email, SMS). Without the pattern, every combination needs its own class, so the number of classes grows as M × N. With Bridge it grows as M + N.

## Pros

Both hierarchies can be extended independently: a new notification type or a new channel is added as one class without touching existing code, which follows the Open/Closed Principle. Each class has one responsibility, since building the message and delivering it are separated (Single Responsibility Principle). The abstraction depends only on the interface, not on concrete channels (Dependency Inversion Principle), so the implementation can be swapped at runtime.

## Cons

The pattern adds extra classes and indirection, which makes the code harder to follow. If only one dimension varies, or the second one is not expected to grow, Bridge is overkill and a simple class with an injected dependency is enough.

## Bridge vs Adapter

Both use composition and an interface, but their intent differs. Bridge is designed up front so that two hierarchies can evolve independently, while Adapter is added later to make an existing incompatible interface work with the client.

---

# PROXY

## What it is
Proxy is a structural design pattern that provides a substitute object which controls access to a real object. The proxy implements the same interface as the real object, holds a reference to it, adds its own logic before or after the call, and delegates the actual work to the real object.

## How it works
Clients always work through the interface, so they don't know whether they are calling the proxy or the real object. Because of this, a proxy can be added or removed without changing any client code.

## Why use it
Without a proxy, extra logic such as caching, access checks or lazy initialization would have to be duplicated in every client class. Putting that logic into the real object instead would break the Single Responsibility Principle. With a proxy, the real object keeps a single responsibility (for example, loading products), while the proxy is responsible only for the additional behavior (for example, caching).

## Drawbacks
The proxy adds more classes and more code to the project. Since the proxy implements the same interface as the real object, it has to implement every method of that interface, even the ones where it only delegates the call to the real object.

Also, if the real object calls its own method through `this`, the call bypasses the proxy and goes straight to the real object, so the proxy logic is not applied.