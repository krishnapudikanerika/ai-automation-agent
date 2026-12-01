package runners;

import agents.TestDataAgent;
import api.CreateUserApi;
import api.DeleteUserApi;
import api.GetUserApi;
import api.UpdateUserApi;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.User;
import utils.ConfigReader;
import utils.PayloadManager;

public class CrudAgentRunner {

    public void execute() throws Exception {

        RestAssured.baseURI =
                ConfigReader.get(
                        "base.url");

        String token =
                ConfigReader.get(
                        "token");

        TestDataAgent dataAgent =
                new TestDataAgent();

        User user =
                dataAgent.generateUser();

        String createPayload =
                PayloadManager.loadPayload(
                        "createUser.json",

                        user.getName(),
                        user.getEmail(),
                        user.getGender(),
                        user.getStatus());

        CreateUserApi createApi =
                new CreateUserApi();

        Response createResponse =
                createApi.createUser(
                        token,
                        createPayload);

        int userId =
                createResponse.jsonPath()
                        .getInt("id");

        System.out.println(
                "Created User = "
                        + userId);

        GetUserApi getApi =
                new GetUserApi();

        getApi.getUser(
                token,
                userId);

        String updatePayload =
                PayloadManager.loadPayload(
                        "updateUser.json",

                        "Updated User",

                        "",

                        "",

                        "inactive");

        UpdateUserApi updateApi =
                new UpdateUserApi();

        updateApi.updateUser(
                token,
                userId,
                updatePayload);

        DeleteUserApi deleteApi =
                new DeleteUserApi();

        deleteApi.deleteUser(
                token,
                userId);

        System.out.println(
                "CRUD Execution Completed");
    }
}