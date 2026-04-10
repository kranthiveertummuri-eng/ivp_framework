package data.enums.casesubmission;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum SubmissionsWorklistTabColumns {
    REPORT_NAME("Name"),
    INITIAL_FOLLOW_UP("Initial / Follow Up"),
    REPORT_STATUS("Report Status"),
    EMPTY(""),
    PRODUCT("Product"),
    LICENSE("License Name | Country/Region | Number | Category"),
    REPORT_FORM("Report Form"),
    DESTINATION("Destination"),
    DUE_DATE("Due Date"),
    SUBMISSION_DATE("Submission Date (GMT)"),
    COMPLIANCE_STATUS("Compliance Status"),
    PROTECT_CONFIDENTIALITY("Protect Confidentiality"),
    PROTECT_UNBLINDED_INFORMATION("Protect Unblinded Information"),
    REPORT_TYPE("Report Type"),
    FOLLOW_UP_TYPE("Follow Up Type"),
    ACTION("Action"),
    SELECT_ALL("Choose a Row");

    private final String column;

    public static List<String> getValuesAsList() {
        return Stream.of(SubmissionsWorklistTabColumns.values())
                .map(SubmissionsWorklistTabColumns::getColumn)
                .collect(Collectors.toList());
    }
}
