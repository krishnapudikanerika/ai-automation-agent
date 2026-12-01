package models;

public class TestScenario {

    private String scenario;
    private int expectedStatus;
    private String email;

    public TestScenario(String scenario,
                        int expectedStatus,
                        String email) {
        this.scenario = scenario;
        this.expectedStatus = expectedStatus;
        this.email = email;
    }

    public String getScenario() {
        return scenario;
    }

    public int getExpectedStatus() {
        return expectedStatus;
    }

    public String getEmail() {
        return email;
    }
}