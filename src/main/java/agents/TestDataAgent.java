package agents;

import com.github.javafaker.Faker;
import models.User;

public class TestDataAgent {

    Faker faker =
            new Faker();

    public User generateUser() {

        return new User(

                faker.name()
                        .fullName(),

                "user"
                        + System.currentTimeMillis()
                        + "@test.com",

                "male",

                "active"
        );
    }
}