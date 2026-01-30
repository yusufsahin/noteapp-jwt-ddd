package com.innogon.noteapi.api;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@DisplayName("Notes API Tests")
class NotesApiTest extends BaseApiTest {

    private AuthTokens authTokens() {
        String username = "notesuser_" + UUID.randomUUID().toString().substring(0, 8);
        return registerAndLogin(username, username + "@example.com", "password123");
    }

    @Test
    @DisplayName("should create note when authenticated")
    void shouldCreateNote() {
        AuthTokens auth = authTokens();
        String id = given()
                .header("Authorization", auth.bearerToken())
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "title", "My First Note",
                    "body", "This is the note content"
                ))
                .when()
                .post("/notes")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo("My First Note"))
                .body("body", equalTo("This is the note content"))
                .extract()
                .path("id");
    }

    @Test
    @DisplayName("should return 403 when not authenticated")
    void shouldReturn403WhenNotAuthenticated() {
            given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "title", "My Note",
                    "body", "Content"
                ))
                .when()
                .post("/notes")
                .then()
                .statusCode(403);
    }

    @Test
    @DisplayName("should list all notes when authenticated")
    void shouldListAllNotes() {
        AuthTokens auth = authTokens();
        given()
                .header("Authorization", auth.bearerToken())
                .when()
                .get("/notes")
                .then()
                .statusCode(200);
    }

    @Test
    @DisplayName("should update note when authenticated")
    void shouldUpdateNote() {
        AuthTokens auth = authTokens();
        String id = given()
                .header("Authorization", auth.bearerToken())
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "title", "Original Title",
                    "body", "Original content"
                ))
                .when()
                .post("/notes")
                .then()
                .statusCode(201)
                .extract()
                .path("id");

        given()
                .header("Authorization", auth.bearerToken())
                .contentType(ContentType.JSON)
                .body(Map.of(
                    "title", "Updated Title",
                    "body", "Updated content"
                ))
                .when()
                .put("/notes/" + id)
                .then()
                .statusCode(200)
                .body("title", equalTo("Updated Title"))
                .body("body", equalTo("Updated content"));
    }
}
