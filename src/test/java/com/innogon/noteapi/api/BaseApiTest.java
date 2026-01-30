package com.innogon.noteapi.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Base class for REST API integration tests.
 * Configures REST Assured and provides auth helper.
 * Uses Docker Compose for PostgreSQL (from application.yaml).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public abstract class BaseApiTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUpRestAssured() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
        RestAssured.basePath = "/api";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    /**
     * Register a new user and return the auth response.
     */
    protected AuthTokens registerAndLogin(String username, String email, String password) {
        ExtractableResponse<Response> registerResponse = given()
            .contentType(ContentType.JSON)
            .body(Map.of(
                "username", username,
                "email", email,
                "password", password
            ))
            .when()
            .post("/auth/register")
            .then()
            .statusCode(200)
            .extract();

        String accessToken = registerResponse.path("accessToken");
        String refreshToken = registerResponse.path("refreshToken");

        return new AuthTokens(accessToken, refreshToken);
    }

    /**
     * Login with existing user and return the auth response.
     */
    protected AuthTokens login(String username, String password) {
        ExtractableResponse<Response> loginResponse = given()
            .contentType(ContentType.JSON)
            .body(Map.of(
                "username", username,
                "password", password
            ))
            .when()
            .post("/auth/login")
            .then()
            .statusCode(200)
            .extract();

        return new AuthTokens(
            loginResponse.path("accessToken"),
            loginResponse.path("refreshToken")
        );
    }

    protected record AuthTokens(String accessToken, String refreshToken) {
        public String bearerToken() {
            return "Bearer " + accessToken;
        }
    }
}
