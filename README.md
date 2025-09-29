# Lab: User Registration & Login (Token-Based)

**Goal:** Implement basic auth with token-based access:
- `POST /register` → create user (store hashed password)
- `POST /login` → return bearer token on valid credentials
- `GET /profile` → return current user's profile (requires `Authorization: Bearer <token>`)

**What you will practice**
- Controller endpoints and HTTP status codes
- Input validation (email/password)
- In-memory storage (users, tokens)
- Password hashing (SHA-256) and simple tokens (UUID)
- Writing clean, testable service logic

**How to run tests**
- Open `src/test/java/com/example/auth/AuthControllerTest.java`
- Click **Test** to verify endpoints with MockMvc (no server/ports needed).

**Tasks**
1) Implement user store + password hashing.
2) Implement registration endpoint (unique email, 201 + Location).
3) Implement login endpoint (200 with token; 401 otherwise).
4) Implement token store and profile endpoint (200 with user data; 401 without valid token).
5) Optional: logout to invalidate token; basic password rules.

> Do not rename packages or classes. Keep Makefile targets as is.
