package agents;

import java.util.ArrayList;
import java.util.List;

import models.TestScenario;

public class PlannerAgent {

    public List<TestScenario> generateScenarios() {

        List<TestScenario> scenarios =
                new ArrayList<>();

        scenarios.add(
                new TestScenario(
                        "Valid User",
                        201,
                        "krishna"
                                +System.currentTimeMillis()
                                +"@test.com"));

        scenarios.add(
                new TestScenario(
                        "Invalid Email",
                        422,
                        "abc"));

        return scenarios;
    }
}