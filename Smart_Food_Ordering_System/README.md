# Smart Food Ordering System

A small Spring Boot REST application demonstrating Spring Core concepts: IoC, dependency injection, component scanning, primary beans, qualifiers, and lazy initialization.

## Objectives

- Return vegetarian and non-vegetarian food details as JSON.
- Demonstrate `@Primary` for default `FoodService` injection.
- Demonstrate `@Qualifier` for selecting the non-vegetarian implementation.
- Expose food details and menu lists through REST endpoints.

## Technologies

- Java 25 (the installed JDK; Java 17 or newer is sufficient)
- Spring Boot 4.2.0, Spring Web MVC, and Spring Context
- Maven and embedded Tomcat

The project has no database, JPA, security framework, frontend, or external food API.

## Project structure

```text
Smart_Food_Ordering_System/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/example/food/
    │   ├── SmartFoodOrderingApplication.java
    │   ├── controller/FoodController.java
    │   └── service/
    │       ├── FoodService.java
    │       ├── VegFoodService.java
    │       ├── NonVegFoodService.java
    │       └── FoodRecommendationService.java
        ├── main/resources/application.properties
        └── test/java/com/example/food/SmartFoodOrderingApplicationTests.java
```

## Spring annotations and core concepts

- `@Component` registers service implementations and the recommendation service as Spring beans.
- `@Autowired` injects the recommendation service's constructor dependencies.
- `@Primary` marks `VegFoodService` as the default `FoodService` when injection does not specify a qualifier.
- `@Qualifier("nonVegFoodService")` specifically injects the non-vegetarian service for recommendations.
- `@Lazy` delays creating `NonVegFoodService` until it is first needed.
- `@ComponentScan` explicitly scans `com.example.food` for Spring components.
- `@RestController` marks `FoodController` as a REST controller whose return values are HTTP response bodies.
- `@GetMapping` maps HTTP GET requests to controller methods.

**IoC (Inversion of Control)** means Spring creates and manages application objects (beans), instead of application code constructing and managing them directly. **Dependency Injection** is how Spring supplies a bean's dependencies. Here, `FoodController` uses constructor injection, while `FoodRecommendationService` uses an explicitly `@Autowired` constructor. Spring resolves an unqualified `FoodService` to the primary vegetarian bean and uses the qualifier for the non-vegetarian bean.

## API

Start the application and use `http://localhost:8080` as the base URL.

| Method | Endpoint | Result |
|---|---|---|
| GET | `/food/default` | Default (vegetarian) food |
| GET | `/food/veg` | Vegetarian food |
| GET | `/food/veg/menu` | List of vegetarian dishes |
| GET | `/food/nonveg` | Non-vegetarian food |
| GET | `/food/nonveg/menu` | List of non-vegetarian dishes |
| GET | `/food/recommendation` | Recommendation (non-vegetarian) |

Each menu endpoint now returns eight food items in its category.

Example response from `/food/veg` and `/food/default`:

```json
{
  "foodType": "Vegetarian",
  "foodName": "Paneer Butter Masala",
  "price": 220,
  "availability": "Available"
}
```

Example response from `/food/nonveg` and `/food/recommendation`:

```json
{
  "foodType": "Non-Vegetarian",
  "foodName": "Chicken Biryani",
  "price": 280,
  "availability": "Available"
}
```

## Import and run

1. Open IntelliJ IDEA or VS Code and import this folder as a Maven project.
2. Ensure Java 25 is selected as the project JDK (or use Java 17 or newer).
3. Run `SmartFoodOrderingApplication.java`, or use the project wrapper from this folder:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

4. Open any endpoint above in a browser, or send a GET request from Postman. No request body or authentication is required.

## Test with Maven and Postman

Run the automated checks:

```powershell
.\mvnw.cmd test
```

To test the API manually in Postman, create GET requests to:

```text
http://localhost:8080/food/default
http://localhost:8080/food/veg
http://localhost:8080/food/veg/menu
http://localhost:8080/food/nonveg
http://localhost:8080/food/nonveg/menu
http://localhost:8080/food/recommendation
```

Each successful request returns HTTP 200 with a JSON response. The menu routes return arrays of food objects.
When an endpoint is requested in a browser, the same response is also written to the Spring Boot run console.
