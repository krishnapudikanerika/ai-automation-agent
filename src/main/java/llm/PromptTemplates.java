package llm;

public class PromptTemplates {

    public static String generateTestCases(
            String apiName) {

        return """

            Generate test cases for

            %s

            Return JSON only

            """.formatted(apiName);
    }

    public static String validateResponse(
            String responseBody) {

        return """

            Validate the response.

            Response :

            %s

            Return PASS or FAIL.

            """.formatted(responseBody);
    }

    public static String generateRCA(
            String responseBody) {

        return """

            Analyse failure.

            Response :

            %s

            Give Root Cause
            and Recommendation.

            """.formatted(responseBody);
    }
}