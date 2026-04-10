package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.LocalizationUtils;

@Getter
@AllArgsConstructor
public enum DocumentExtractionStatusCIIB {
    NOT_STARTED("Not Started"),
    REQUESTED("Requested"),
    IN_PROGRESS("In Progress"),
    EXCEPTION_VALIDATION("Exception: Validation"),
    EXCEPTION_CLASSIFICATION("Exception: Classification"),
    COMPLETE("Complete"),
    E2B_DTD_XSD_VALIDATION_FAILED("Exception: E2B DTD/XSD Validation Failed"),
    SYSTEM_ERROR("System Error"),
    DATA_VALIDATION_FAILED("Data Validation Failed"),
    TRANSFORMATION_FAILED("Transformation Failed"),
    EXTRACTED("Extracted"),
    XML_VAL_FAILED("XML_VAL_FAILED");

    private final String name;

    public String getName(){
        return LocalizationUtils.translate(name);
    }
}
