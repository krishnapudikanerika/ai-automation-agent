package api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GetUserApi {

    public Response getUser(
            String token,
            int userId) {

        return given()

                .header(
                        "Authorization",
                        "Bearer " + token)

                .get("/users/" + userId);
    }
}