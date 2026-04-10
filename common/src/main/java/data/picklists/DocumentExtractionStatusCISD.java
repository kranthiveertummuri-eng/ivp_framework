package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DocumentExtractionStatusCISD {
    SUCCESS("Success"),
    FAIL("FAIL"),
    SYSTEM_ERROR("System Error"),
    TRANSFORMATION_FAILED("Transformation Failed"),
    DATA_VALIDATION_FAILED("Data Validation Failed"),
    DUPLICATE("Duplicate");

    private String name;
}
