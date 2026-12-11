# Swagger documentation: presentation notes

## The big idea
**Swagger** (the **OpenAPI** standard) gives you an automatic, interactive web page that lists every endpoint of the API. You can read what each endpoint does and **test it in the browser** without Postman.

In Spring Boot this is done with a library called **springdoc-openapi**. When the app starts, it scans the controllers (`@RestController`, `@GetMapping`, `@PostMapping`, …) and builds the documentation automatically.

---

## Step 1: Add the library (`pom.xml`)

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>3.0.3</version>
</dependency>
```

- This one dependency gives you two URLs:
  - `/v3/api-docs`: the API description as JSON (the OpenAPI "spec")
  - `/swagger-ui.html`: the visual web page built from that JSON
- **Why version 3.0.3?** The project uses Spring Boot 4.0. springdoc 3.0.x is the line built for Boot 4.0; the older 2.x line only works with Boot 3.

---

## Step 2: Open the Swagger pages in Spring Security (`config/SecurityConfig.java`)

The security config ends with `.anyRequest().authenticated()`, so **every URL needs a login by default**, including the Swagger page. I added the Swagger URLs to the `permitAll()` list:

```java
"/swagger-ui.html",
"/swagger-ui/**",
"/v3/api-docs",
"/v3/api-docs/**"
```

**Why:** without this, opening Swagger returns **403 Forbidden**. Only the documentation is public; the API endpoints are still protected.

---

## Step 3: Global config and JWT login (`config/OpenApiConfig.java`, new file)

```java
@Configuration
@OpenAPIDefinition(
        info = @Info(title = "Employee Management API", version = "v1", description = "..."),
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class OpenApiConfig { ... }
```

What each part does:
- **`@OpenAPIDefinition` + `@Info`**: the title, version and description shown at the top of the Swagger page.
- **`@SecurityScheme`**: tells Swagger "this API uses JWT Bearer tokens", which makes the **Authorize 🔒 button** appear.
- **`security = @SecurityRequirement(...)`**: by default, every endpoint needs the token. Swagger then sends the header `Authorization: Bearer <token>` automatically, which is exactly what `JwtAuthFilter` reads.

---

## Step 4: Describe the controllers (all 5 controllers)

I used two annotations.

**`@Tag`** on the class groups the endpoints into sections:

```java
@RestController
@RequestMapping("/employees")
@Tag(name = "Employees", description = "Employees and their leave requests")
public class EmployeeController {
```

**`@Operation`** on each method adds a readable summary:

```java
@Operation(summary = "Delete an employee", description = "ADMIN only.")
@DeleteMapping("/{employeeId}")
public ResponseEntity<Void> deleteEmployee(@PathVariable UUID employeeId) {
```

Sections in the UI: **Auth, Employees, Departments, Leave requests, Accounts**.

**The special case is `AuthController`.** Login, signup and forgot-password must work **without** a token, so I overrode the global rule with an **empty** `@SecurityRequirements`:

```java
@Tag(name = "Auth", description = "Signup, login, password reset and token refresh (public endpoints)")
@SecurityRequirements // public: no JWT needed
public class AuthController {
```

---

## Step 5: Testing
1. Started the app and checked that `/swagger-ui.html` loads, that `/v3/api-docs` lists all **19 endpoints**, and that the JWT scheme is there.
2. Checked that security still works: `/employees` **without a token returns 403**. Swagger didn't open a security hole.
3. Fixed a small issue: I had hard-coded the server as `localhost:8080`, which breaks on any other port. I removed it so Swagger uses whatever address it's opened from.

---

## A flow you can demo live 🎤
1. Open `http://localhost:8080/swagger-ui.html`
2. **Auth → POST /auth/login → Try it out**, enter your credentials, click **Execute**
3. Copy the token from `data`
4. **Authorize 🔒**, paste the token (without the word "Bearer")
5. Call **GET /employees**: it works ✅. Before Authorize it gave 403 ❌, which is a nice before/after to show.

> Bonus: `/auth/refresh` also works from Swagger, because the login step stores the HttpOnly refresh cookie in the browser.

---

## One-sentence summary for your slide
> "I integrated springdoc-openapi to auto-generate interactive Swagger documentation from my Spring controllers, opened the doc routes in Spring Security, and configured a JWT Bearer scheme so protected endpoints can be tested directly from the browser."

---

## Possible questions and answers
- **Swagger vs OpenAPI?** OpenAPI is the specification (the JSON format). Swagger UI is the tool that displays it.
- **Do I write the docs by hand?** No. springdoc generates them from the controllers; the annotations only add descriptions.
- **Is it a security risk?** Only the documentation is public. Every protected endpoint still needs a valid JWT. In production you can turn the docs off with `springdoc.api-docs.enabled=false`.
- **Can other tools use it?** Yes. The `/v3/api-docs` JSON can be imported into Postman or Insomnia, or used to generate client code.
