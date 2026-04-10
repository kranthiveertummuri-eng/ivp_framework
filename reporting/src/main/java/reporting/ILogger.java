package reporting;

public interface ILogger {

    void step(Status status, String message, long startMillis, long endMillis, Object[] args, byte[] screenshot);

    void step(Status status, String message, long startMillis, long endMillis, Object[] args);

    enum Status {
        PASSED, FAILED
    }
}
