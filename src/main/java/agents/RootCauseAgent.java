package agents;

import io.restassured.response.Response;

public class RootCauseAgent {

    public String analyze(
            Response response) {

        switch (
                response.statusCode()) {

            case 401:
                return "Invalid token";

            case 404:
                return "Resource not found";

            case 422:
                return "Validation failure";

            case 500:
                return "Server failure";

            default:
                return "Unknown failure";
        }
    }
}