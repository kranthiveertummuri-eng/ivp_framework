package data.enums.casesubmission;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum CPReportColumns {
    REPORT_TYPE("Report Type"),
    INITIAL_FOLLOW_UP("Initial / Follow Up"),
    REPORT_STATUS("Report Status"),
    PREVIEW("Preview"),
    VERSION("Version"),
    PRODUCT("Product"),
    LICENSE("License Name | Country/Region | Number | Category"),
    ACKNOWLEDGMENT_STATUS("Acknowledgment Status"),
    REPORT_NAME("Report Name"),
    COUNTRY_OF_INCEDENCE("Country of Incidence"),
    CENTRAL_RECEIPT_DATE("Central Receipt Date"),
    DESTINATION("Destination"),
    REPORT_FORM("Report Form"),
    DUE_DATE("Due Date"),
    SCHEDULED_ON("Scheduled Date (GMT)"),
    JUSTIFICATION("Justification"),
    APPROVAL_DATE("Approval Date (GMT)"),
    TRANSMISSION_DATE("Transmission Date (GMT)"),
    SUBMISSION_DATE("Submission Date (GMT)"),
    ACKNOWLEDGEMENT("Acknowledgement"),
    FOLLOW_UP_TYPE("Follow Up Type"),
    SELECT_ALL("Select All"),
    ACTION("Action"),
    CHOOSE_A_ROW("Choose a Row");


    private final String column;

    public static List<String> getValuesAsList() {
        return Stream.of(CPReportColumns.values())
                .map(CPReportColumns::getColumn)
                .collect(Collectors.toList());
    }
}
