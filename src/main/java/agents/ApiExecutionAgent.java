package agents;

import api.GoRestClient;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.ConfigReader;

public class ApiExecutionAgent {

    private final String token =
            ConfigReader.get("token");

    public Response executeValidUser() {

        String baseUrl =
                ConfigReader.get("base.url");

        System.out.println(
                "Base URL = " + baseUrl);

        RestAssured.baseURI = baseUrl;

        String email =
                "krishna"
                        + System.currentTimeMillis()
                        + "@test.com";

        String payload =
                """
                {
                   "name":"Krishna",
                   "gender":"male",
                   "email":"%s",
                   "status":"active"
                }
                """.formatted(email);

        GoRestClient client =
                new GoRestClient();

        return client.createUser(
                token,
                payload);
    }

    public Response executeUser(String email) {
        System.out.println(
                "Base URL = "
                        + ConfigReader.get("base.url"));
        String baseUrl =
                ConfigReader.get("base.url");

        System.out.println(
                "Base URL = " + baseUrl);

        RestAssured.baseURI = baseUrl;

        String payload =
                """
                {
                   "name":"Krishna",
                   "gender":"male",
                   "email":"%s",
                   "status":"active"
                }
                """.formatted(email);

        GoRestClient client =
                new GoRestClient();

        return client.createUser(
                token,
                payload);
    }
}