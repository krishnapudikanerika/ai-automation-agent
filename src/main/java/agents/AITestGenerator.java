package agents;

import llm.AIResponseParser;
import llm.GPTClient;
import llm.PromptTemplates;
import models.AITestCase;

import java.util.List;

public class AITestGenerator {

    public List<AITestCase>
    generate() throws Exception {

        GPTClient client =
                new GPTClient();

        String prompt =
                PromptTemplates
                        .generateTestCases(
                                "GoRest Create User API");

        String response =
                client.ask(prompt);

        return AIResponseParser
                .parseTestCases(response);
    }
}
