package agents;

public class RetryAgent {

    public boolean shouldRetry(

            int statusCode) {

        return statusCode == 500
                || statusCode == 503;
    }
}