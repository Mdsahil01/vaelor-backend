 # vaelor-backend

Backend authentication API for **Vaelor**, built with **Kotlin** and **Ktor**. It handles user registration with secure password hashing using BCrypt, email normalization, and duplicate account protection.

## Tech Stack
- **Language:** Kotlin
- **Framework:** Ktor (Netty engine)
- **Serialization:** Kotlinx Serialization (JSON)
- **Security:** `at.favre.lib:bcrypt` (cost factor 12)
- **Build Tool:** Gradle

## Project Structure
```text
src/main/kotlin/com/mdsahil/vaelor/
├── models/
│   └── AuthModels.kt        # RegisterRequest, LoginRequest, AuthResponse, User
├── plugins/
│   └── Routing.kt           # Dependency wiring & route registration
├── repository/
│   └── UserRepository.kt    # Thread-safe in-memory user store (ConcurrentHashMap)
└── routes/
    └── AuthRoutes.kt        # Authentication endpoints
```

## API Endpoints

### Register a User
- **Endpoint:** `POST /register`
- **Request Body:**
```json
{
  "name": "Sahil",
  "email": "sahil@vaelor.com",
  "password": "password123"
}
```
- **Responses:**
  - `201 Created` — User registered successfully
    ```json
    {
      "message": "User registered successfully",
      "email": "sahil@vaelor.com"
    }
    ```
  - `400 Bad Request` — Missing name/email or password shorter than 6 characters
  - `409 Conflict` — An account with this email already exists

### Log In
- **Endpoint:** `POST /login`
- **Request Body:**
```json
{
  "email": "sahil@vaelor.com",
  "password": "password123"
}
```
- **Responses:**
  - `200 OK` — Login successful
    ```json
    {
      "message": "Login successful",
      "email": "sahil@vaelor.com"
    }
    ```
  - `400 Bad Request` — Email and password are required
  - `401 Unauthorized` — Invalid email or password

## Running Locally

1. Clone the repository:
   ```bash
   git clone [https://github.com/Mdsahil01/vaelor-backend.git](https://github.com/Mdsahil01/vaelor-backend.git)
   cd vaelor-backend
   ```

2. Start the server:
   - **Windows (PowerShell):**
     ```powershell
     .\gradlew.bat run
     ```
   - **macOS / Linux:**
     ```bash
     ./gradlew run
     ```

   The server starts at `http://localhost:8080`.

3. Test `POST /register` (PowerShell):
   ```powershell
   $body = @{ name = "Sahil"; email = "sahil@vaelor.com"; password = "password123" } | ConvertTo-Json
   Invoke-RestMethod -Uri "http://localhost:8080/register" -Method Post -ContentType "application/json" -Body $body
   ```

## Roadmap
- [x] `POST /register` with BCrypt password hashing & duplicate check
- [x] `POST /login` with BCrypt password verification
- [ ] JWT authentication & protected routes
- [ ] Database persistence

## Author
**Mohammed Sahil**
- GitHub: [@Mdsahil01](https://github.com/Mdsahil01)
- LinkedIn: [in/mdsahil01](https://www.linkedin.com/in/mdsahil01)