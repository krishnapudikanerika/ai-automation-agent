package tests;

import org.testng.annotations.Test;
import runners.AIApiAgentRunner;

public class AIApiExecutionTest {

    @Test
    public void executeAIFlow()
            throws Exception {

        AIApiAgentRunner runner =
                new AIApiAgentRunner();

        runner.execute();
    }
}