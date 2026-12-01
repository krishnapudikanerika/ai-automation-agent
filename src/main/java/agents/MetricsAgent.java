package agents;

public class MetricsAgent {

    private int passed;

    private int failed;

    public void incrementPass() {

        passed++;
    }

    public void incrementFail() {

        failed++;
    }

    public void printSummary() {

        System.out.println(
                "Passed : "
                        + passed);

        System.out.println(
                "Failed : "
                        + failed);
    }
}