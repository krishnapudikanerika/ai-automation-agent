package runners;

import agents.ApiExecutionAgent;
import agents.PlannerAgent;
import agents.ReportAgent;
import agents.ValidationAgent;

import com.aventstack.extentreports.ExtentTest;

import io.restassured.response.Response;

import models.TestScenario;

import java.util.List;

public class AgentRunner {

    public void execute() {

        PlannerAgent planner =
                new PlannerAgent();

        List<TestScenario> scenarios =
                planner.generateScenarios();

        ApiExecutionAgent apiAgent =
                new ApiExecutionAgent();

        ValidationAgent validationAgent =
                new ValidationAgent();

        for (TestScenario scenario : scenarios) {

            System.out.println(
                    "Executing Scenario : "
                            + scenario.getScenario());

            ExtentTest test =
                    ReportAgent.createTest(
                            scenario.getScenario());

            Response response =
                    apiAgent.executeUser(
                            scenario.getEmail());

            validationAgent.validate(
                    response,
                    scenario.getExpectedStatus(),
                    test);
        }

        ReportAgent.flushReport();
    }
}