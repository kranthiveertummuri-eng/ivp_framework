package utils;

import java.time.Duration;
import java.util.function.Supplier;

public class TimeUtils {
    public static final Duration TIMEOUT_XS = Duration.ofMillis(200);
    public static final Duration TIMEOUT_S = Duration.ofSeconds(1);
    public static final Duration TIMEOUT_M = Duration.ofSeconds(2);
    public static final Duration TIMEOUT_L = Duration.ofSeconds(5);
    public static final Duration TIMEOUT_XL = Duration.ofSeconds(20);
    public static final Duration TIMEOUT_XXL = Duration.ofMinutes(1);
    public static final Duration TIMEOUT_XXXL = Duration.ofMinutes(3);
    public static final Duration TIMEOUT_4XL = Duration.ofMinutes(10);

    private static final Duration DEFAULT_POLL_INTERVAL = TIMEOUT_XS;
    private static final Duration DEFAULT_TIMEOUT = TIMEOUT_XL;

    private TimeUtils() {
    }

    public static void tryWaitUntil(Supplier<Boolean> condition) {
        tryWaitUntil(condition, DEFAULT_TIMEOUT);
    }

    public static void tryWaitUntil(Supplier<Boolean> condition, Duration timeout) {
        tryWaitUntil(condition, timeout, DEFAULT_POLL_INTERVAL);
    }

    public static void tryWaitUntil(Supplier<Boolean> condition, Duration timeout, Duration pollInterval) {
        long startTime = System.currentTimeMillis();
        while (System.currentTimeMillis() - startTime < timeout.toMillis()) {
            try {
                if (condition.get()) {
                    return;
                }
            } catch (Throwable ignored) {
            }
            waitABit(pollInterval);
        }
    }

    public static void waitABit() {
        waitABit(TIMEOUT_S);
    }

    public static void waitABit(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException ignored) {
        }
    }
}
