package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.TestScenario;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

public class ScenarioLoader {

    public static List<TestScenario>
    load() throws Exception {

        InputStream stream =
                ScenarioLoader.class
                        .getClassLoader()
                        .getResourceAsStream(
                                "testdata/createUserScenarios.json");

        ObjectMapper mapper =
                new ObjectMapper();

        return Arrays.asList(

                mapper.readValue(
                        stream,
                        TestScenario[].class));
    }
}