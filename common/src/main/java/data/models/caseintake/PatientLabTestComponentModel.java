package data.models.caseintake;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Builder
@Data
public class PatientLabTestComponentModel {
    private String testName;
    private String labTestDate;
    private String result;
    private String labTestAsReported;
    private String labTestUnit;
    private String normalRangeLow;
    private String normalRangeHigh;

    private String evaluation;
    private String medDRARefId;
    private String notes;
    private String resultUnit;
    private String testCoded;
    private LocalDate labTestDateLocalDate;
}
