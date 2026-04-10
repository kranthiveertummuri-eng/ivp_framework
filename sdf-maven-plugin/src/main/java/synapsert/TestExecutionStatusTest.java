package synapsert;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum TestExecutionStatusTest {
    PASSED("Passed"),
    FAILED("Failed");

    String status;
}