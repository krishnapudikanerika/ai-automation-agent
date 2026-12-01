package runners;

import agents.AITestGenerator;
import models.AITestCase;

import java.util.List;

public class AIAgentRunner {

    public void execute()
            throws Exception {

        AITestGenerator generator =
                new AITestGenerator();

        List<AITestCase> tests =
                generator.generate();

        for(AITestCase test : tests) {

            System.out.println(
                    "Scenario : "
                            + test.getScenario());

            System.out.println(
                    "Expected Status : "
                            + test.getExpectedStatus());
        }
    }
}