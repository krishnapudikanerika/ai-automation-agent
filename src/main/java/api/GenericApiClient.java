package api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GenericApiClient {

    public Response execute(

            String method,

            String endpoint,

            String token,

            String payload) {

        switch (method) {

            case "POST":

                return given()

                        .header(
                                "Authorization",
                                "Bearer " + token)

                        .header(
                                "Content-Type",
                                "application/json")

                        .body(payload)

                        .post(endpoint);

            case "GET":

                return given()

                        .header(
                                "Authorization",
                                "Bearer " + token)

                        .get(endpoint);

            case "PUT":

                return given()

                        .header(
                                "Authorization",
                                "Bearer " + token)

                        .header(
                                "Content-Type",
                                "application/json")

                        .body(payload)

                        .put(endpoint);

            case "DELETE":

                return given()

                        .header(
                                "Authorization",
                                "Bearer " + token)

                        .delete(endpoint);

            default:

                throw new RuntimeException(
                        "Unsupported Method");
        }
    }
}