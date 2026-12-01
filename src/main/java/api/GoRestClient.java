package api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GoRestClient {

    public Response createUser(
            String token,
            String payload) {

        return given()
                .log().all()
                .header(
                        "Authorization",
                        "Bearer " + token)
                .header(
                        "Content-Type",
                        "application/json")
                .body(payload)

                .when()
                .post("/users")

                .then()
                .log().all()
                .extract()
                .response();
    }
}