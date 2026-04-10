package reporting;

import data.SystemProperties;
import io.qameta.allure.Allure;
import io.qameta.allure.AllureLifecycle;
import io.qameta.allure.model.Parameter;
import io.qameta.allure.model.StepResult;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static io.qameta.allure.model.Status.FAILED;
import static io.qameta.allure.model.Status.PASSED;

public class AllureLogger implements ILogger {

    private final AllureLifecycle lifecycle;

    AllureLogger() {
        this.lifecycle = Allure.getLifecycle();
    }

    @Override
    public void step(ILogger.Status status, String message, long startMillis, long endMillis, Object[] args, byte[] screenshot) {

        final String stepUUID = UUID.randomUUID().toString();

        lifecycle.startStep(stepUUID, new StepResult()
                .withName(message)
                .withStatus(status == Status.PASSED ? PASSED : FAILED));

        if (message.toLowerCase().contains("verify") && SystemProperties.SCREENSHOT_ON_EVERY_STEP) {
            lifecycle.addAttachment("Screenshot", "image/png", "png", screenshot);
        }

        lifecycle.updateStep(stepResult -> stepResult
                .withParameters(convertArgsToParameters(args))
                .withStart(startMillis)
                .withStop(endMillis));
        lifecycle.stopStep(stepUUID);

    }

    @Override
    public void step(Status status, String message, long startMillis, long endMillis, Object[] args) {
        final String stepUUID = UUID.randomUUID().toString();

        lifecycle.startStep(stepUUID, new StepResult()
                .withName(message)
                .withStatus(status == Status.PASSED ? PASSED : FAILED));

        lifecycle.updateStep(stepResult -> stepResult
                .withParameters(convertArgsToParameters(args))
                .withStart(startMillis)
                .withStop(endMillis));
        lifecycle.stopStep(stepUUID);
    }

    private List<Parameter> convertArgsToParameters(Object[] args) {
        if (args == null) {
            return List.of();
        } else {
            return Arrays.stream(args)
                    .map(arg -> new Parameter().withName(arg.toString()))
                    .collect(Collectors.toList());
        }
    }
}