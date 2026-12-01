package api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class DeleteUserApi {

    public Response deleteUser(
            String token,
            int id) {

        return given()

                .header(
                        "Authorization",
                        "Bearer " + token)

                .delete("/users/" + id);
    }
}