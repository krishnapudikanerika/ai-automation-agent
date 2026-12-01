package runners;

import agents.AIRootCauseAgent;
import agents.AITestGenerator;
import agents.AIValidationAgent;
import agents.ApiExecutionAgent;
import io.restassured.response.Response;
import models.AIExecutionResult;
import models.AITestCase;

import java.util.List;

public class AIApiAgentRunner {

    public void execute()
            throws Exception {

        AITestGenerator generator =
                new AITestGenerator();

        List<AITestCase> testCases =
                generator.generate();

        ApiExecutionAgent apiAgent =
                new ApiExecutionAgent();

        AIValidationAgent validator =
                new AIValidationAgent();

        AIRootCauseAgent rca =
                new AIRootCauseAgent();

        for(AITestCase test : testCases) {

            String email;

            if(test.getScenario()
                    .contains("Invalid")) {

                email = "abc";

            } else {

                email =
                        System.currentTimeMillis()
                                + "@test.com";
            }

            Response response =
                    apiAgent.executeUser(
                            email);

            AIExecutionResult result =

                    validator.validate(

                            test.getScenario(),

                            test.getExpectedStatus(),

                            response.statusCode());

            rca.analyse(result);

            System.out.println(
                    "\n================================");

            System.out.println(
                    "Scenario : "
                            + result.getScenario());

            System.out.println(
                    "Expected : "
                            + result.getExpectedStatus());

            System.out.println(
                    "Actual : "
                            + result.getActualStatus());

            System.out.println(
                    "Result : "
                            + result.getResult());

            System.out.println(
                    "Root Cause : "
                            + result.getRootCause());

            System.out.println(
                    "Recommendation : "
                            + result.getRecommendation());
        }
    }
}