package agents;

import models.AIExecutionResult;

public class AIRootCauseAgent {

    public void analyse(
            AIExecutionResult result) {

        if("PASS".equals(
                result.getResult())) {

            result.setRootCause(
                    "No Failure");

            result.setRecommendation(
                    "No Action Needed");

            return;
        }

        switch (
                result.getActualStatus()) {

            case 401:

                result.setRootCause(
                        "Invalid Token");

                result.setRecommendation(
                        "Check Access Token");

                break;

            case 422:

                result.setRootCause(
                        "Validation Failure");

                result.setRecommendation(
                        "Verify Payload");

                break;

            case 500:

                result.setRootCause(
                        "Server Error");

                result.setRecommendation(
                        "Check Application Logs");

                break;

            default:

                result.setRootCause(
                        "Unknown Failure");

                result.setRecommendation(
                        "Investigate Further");
        }
    }
}