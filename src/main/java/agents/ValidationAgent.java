package agents;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.ExtentTest;
import io.restassured.response.Response;
import org.testng.Assert;

public class ValidationAgent {

    public boolean validate(Response response,
                            int expectedStatus,
                            ExtentTest test) {

        test.info(
                "Expected Status : " +
                        expectedStatus);

        test.info(
                "Actual Status : " +
                        response.statusCode());

        test.info(
                response.getBody()
                        .asPrettyString());

        if (response.statusCode()
                == expectedStatus) {

            test.pass(
                    "Validation Passed");

            return true;
        }

        test.fail(
                "Validation Failed");

        Assert.fail(
                "Expected "
                        + expectedStatus
                        + " but got "
                        + response.statusCode());

        return false;
    }
}