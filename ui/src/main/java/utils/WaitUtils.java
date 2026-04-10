package utils;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import lombok.extern.java.Log;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

@Log
public class WaitUtils {
    private static final SelenideElement spinner = $x(".//lightning-spinner[not(contains(@class,'slds-hide'))]");
    private static final SelenideElement stencil = $("ivpcint-detail-placeholder");

    public static void until(Duration duration, Duration polling, Runnable runnable) {
        long end = laterBy(duration.toMillis());
        while (true) {
            try {
                runnable.run();
                return;
            } catch (AssertionError | RuntimeException e) {
                if (!isNowBefore(end)) {
                    throw new RuntimeException(e);
                }
            }
            try {
                Thread.sleep(polling.toMillis());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void until(Runnable runnable) {
        until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), runnable);
    }

    public static void until(Runnable runnable, Duration duration) {
        until(duration, Duration.ofMillis(200), runnable);
    }

    public static void tryUntil(Runnable runnable, Duration duration) {
        try{
            until(duration, Duration.ofMillis(200), runnable);
        }catch (Exception e){
            log.info("Event is not happened!");
        }
    }

    public static void waitForSpinnerToDisappear() {
        waitForSpinnerToDisappear(90000);
    }

    public static void waitForSpinnerToDisappear(long millis) {
        spinner.shouldBe(disappear, Duration.ofMillis(millis));
    }
    public static void waitForStencilToDisappear() {
        stencil.shouldBe(disappear, Duration.ofSeconds(50));
    }
    private static long laterBy(long durationInMillis) {
        return System.currentTimeMillis() + durationInMillis;
    }

    private static boolean isNowBefore(long endInMillis) {
        return System.currentTimeMillis() < endInMillis;
    }

    public static boolean isElementPresent(SelenideElement element, Duration duration) {
        try {
            return element.should(Condition.exist, duration).exists();
        } catch (Error e) {
            log.info(e.getLocalizedMessage());
            return false;
        }
    }
}
