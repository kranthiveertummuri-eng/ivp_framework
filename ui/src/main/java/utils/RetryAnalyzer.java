package utils;

import org.aeonbits.owner.ConfigFactory;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import static helpers.EnvironmentHelper.ENV;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static ThreadLocal<Integer> runCount = new ThreadLocal<Integer>();

    public static int getMaxRetryCountForTest() {
        return Integer.parseInt(ConfigFactory.getProperty("retry_count"));
    }

    @Override
    public boolean retry(ITestResult result) {
        incrementRunCount();
        if (getRunCount() <= getMaxRetryCountForTest()) {
            return true;
        }
        return false;
    }

    public Integer getRunCount() {
        int count = 0;
        if (runCount.get() != null) {
            // retryCounter already init for current thread
            count = runCount.get();
        }
        return count;
    }

    public void incrementRunCount() {
        int count = 0;
        if (runCount.get() != null) {
            // retryCounter already init for current thread
            count = runCount.get();
        }
        runCount.set(++count);
    }

    public void resetCounter() {
        // explicitly set runCount to 0 for current thread
        runCount.set(0);
    }

}
