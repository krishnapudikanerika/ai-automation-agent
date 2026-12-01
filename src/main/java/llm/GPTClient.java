package llm;

public class GPTClient {

    public String ask(String prompt) {

        /*
        Actual Azure OpenAI
        call will come here later.

        For now mock it.
        */

        return """
                [
                  {
                    "scenario":"Valid User",
                    "expectedStatus":201
                  },
                  {
                    "scenario":"Invalid Email",
                    "expectedStatus":422
                  }
                ]
                """;
    }
}