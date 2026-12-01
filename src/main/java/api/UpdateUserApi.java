package api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UpdateUserApi {

    public Response updateUser(
            String token,
            int id,
            String payload) {

        return given()

                .header(
                        "Authorization",
                        "Bearer " + token)

                .header(
                        "Content-Type",
                        "application/json")

                .body(payload)

                .put("/users/" + id);
    }
}