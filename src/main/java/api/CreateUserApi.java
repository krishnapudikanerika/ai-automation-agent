package api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CreateUserApi {

    public Response createUser(
            String token,
            String payload) {

        return given()

                .header(
                        "Authorization",
                        "Bearer " + token)

                .header(
                        "Content-Type",
                        "application/json")

                .body(payload)

                .post("/users");
    }
}