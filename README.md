# ABCTask

An Android application demonstrating a product list with real-time search and category-based filtering. Built with Clean Architecture and reactive programming.

## Tech Stack

* **UI:** Jetpack Compose, XML
* **Architecture:** Clean Architecture, MVVM, UDF
* **Database:** Room (KSP)
* **Concurrency:** Kotlin Coroutines & Flow
* **DI:** Manual Dependency Injection
* **Image Loading:** Custom asynchronous loader with `LruCache` (No 3rd-party libraries)

## Key Features

* **Reactive Search:** Real-time database filtering using Flow's `combine` operator.
* **Category Pager:** `HorizontalPager` synchronized with local data.
* **Custom Image Loader:** Built from scratch using `HttpURLConnection` and memory caching.
* **Manual DI:** Dependency graph is managed via a custom `AppModule`.
* **Unit Testing:** Core business logic, ViewModel state transitions, and data mappers are covered by tests.

## Testing

```bash
./gradlew test