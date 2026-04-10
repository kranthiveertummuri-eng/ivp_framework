package data.enums.casesubmission;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum ReportColumns {
    EMPTY(""),
    ACKNOWLEDGEMENT("Acknowledgement"),
    ACKNOWLEDGMENT_STATUS("Acknowledgment Status"),
    APPROVAL_DATE("Approval Date"),
    CENTRAL_RECEIPT_DATE("Central Receipt Date"),
    DESTINATION("Destination"),
    DUE_DATE("Due Date"),
    INITIAL_FOLLOW_UP("Initial / Follow Up"),
    JUSTIFICATION("Justification"),
    LICENSE("License"),
    LOCAL_AWARE_DATE("Local Aware Date"),
    PRIMARY_REPORTED_COUNTRY("Primary Reported Country"),
    PRODUCT("Product"),
    REPORT_FORM("Report Form"),
    REPORT_NAME("Report Name"),
    REPORT_STATUS("Report Status"),
    REPORT_TYPE("Report Type"),
    SCHEDULED_ON("Scheduled on"),
    SELECT_ALL("Select All"),
    SUBMISSION_DATE("Submission Date"),
    TRANSMISSION_DATE("Transmission Date"),
    VERSION("Version");

    private final String column;

    public static List<String> getValuesAsList() {
        return Stream.of(ReportColumns.values())
                .map(ReportColumns::getColumn)
                .collect(Collectors.toList());
    }
}
