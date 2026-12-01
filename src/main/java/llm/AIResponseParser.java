package llm;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.AITestCase;

import java.util.Arrays;
import java.util.List;

public class AIResponseParser {

    public static List<AITestCase>
    parseTestCases(String response)
            throws Exception {

        ObjectMapper mapper =
                new ObjectMapper();

        return Arrays.asList(

                mapper.readValue(
                        response,
                        AITestCase[].class
                ));
    }
}