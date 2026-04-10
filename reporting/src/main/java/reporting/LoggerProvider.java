package reporting;

public class LoggerProvider {
    private final static ILogger LOGGER = new AllureLogger();

    public static ILogger getLogger() {
        return LOGGER;
    }
}
