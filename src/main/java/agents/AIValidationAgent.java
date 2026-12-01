package agents;

import models.AIExecutionResult;

public class AIValidationAgent {

    public AIExecutionResult validate(

            String scenario,

            int expected,

            int actual) {

        AIExecutionResult result =
                new AIExecutionResult();

        result.setScenario(
                scenario);

        result.setExpectedStatus(
                expected);

        result.setActualStatus(
                actual);

        if(expected == actual) {

            result.setResult("PASS");

        } else {

            result.setResult("FAIL");
        }

        return result;
    }
}