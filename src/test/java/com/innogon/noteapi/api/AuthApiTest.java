package com.innogon.noteapi.api;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@DisplayName("Auth API Tests")
class AuthApiTest extends BaseApiTest {

    @Nested
    @DisplayName("POST /api/auth/register")
    class Register {

        @Test
        @DisplayName("should register new user and return tokens")
        void shouldRegisterAndReturnTokens() {
            String username = "testuser_" + UUID.randomUUID().toString().substring(0, 8);
            String email = username + "@example.com";

            given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "username", username,
                    "email", email,
                    "password", "password123"
                ))
                .when()
                .post("/auth/register")
                .then()
                .statusCode(200)
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue())
                .body("user.username", equalTo(username))
                .body("user.email", equalTo(email));
        }

        @Test
        @DisplayName("should return 400 when username is blank")
        void shouldReturn400WhenUsernameBlank() {
            given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "username", "",
                    "email", "test@example.com",
                    "password", "password123"
                ))
                .when()
                .post("/auth/register")
                .then()
                .statusCode(400);
        }

        @Test
        @DisplayName("should return 400 when password is too short")
        void shouldReturn400WhenPasswordTooShort() {
            String username = "testuser_" + UUID.randomUUID().toString().substring(0, 8);

            given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "username", username,
                    "email", username + "@example.com",
                    "password", "12345"
                ))
                .when()
                .post("/auth/register")
                .then()
                .statusCode(400);
        }
    }

    @Nested
    @DisplayName("POST /api/auth/login")
    class Login {

        @Test
        @DisplayName("should login with valid credentials")
        void shouldLoginWithValidCredentials() {
            String username = "loginuser_" + UUID.randomUUID().toString().substring(0, 8);
            String email = username + "@example.com";
            registerAndLogin(username, email, "password123");

            given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "username", username,
                    "password", "password123"
                ))
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
        }

        @Test
        @DisplayName("should return 404 when user not found")
        void shouldReturn404WhenUserNotFound() {
            given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "username", "nonexistent_user_12345",
                    "password", "wrongpassword"
                ))
                .when()
                .post("/auth/login")
                .then()
                .statusCode(404);
        }

        @Test
        @DisplayName("should return 401 when password is wrong")
        void shouldReturn401WhenPasswordWrong() {
            String username = "wrongpassuser_" + UUID.randomUUID().toString().substring(0, 8);
            registerAndLogin(username, username + "@example.com", "password123");

            given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "username", username,
                    "password", "wrongpassword"
                ))
                .when()
                .post("/auth/login")
                .then()
                .statusCode(401);
        }
    }

    @Nested
    @DisplayName("POST /api/auth/refresh")
    class Refresh {

        @Test
        @DisplayName("should refresh token and return new access token")
        void shouldRefreshToken() {
            String username = "refreshuser_" + UUID.randomUUID().toString().substring(0, 8);
            AuthTokens tokens = registerAndLogin(username, username + "@example.com", "password123");

            given()
                .contentType(ContentType.JSON)
                .body(Map.of("refreshToken", tokens.refreshToken()))
                .when()
                .post("/auth/refresh")
                .then()
                .statusCode(200)
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
        }
    }
}
