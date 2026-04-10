package data.enums.casesubmission;

import lombok.AllArgsConstructor;
import lombok.Getter;
@AllArgsConstructor
@Getter
public enum SubmissionsWorklistColumns {
    CASE_NUMBER_VERSION("Case Number|Version"),
    CASE_NUMBER("Case Number"),
    VERSION("Version"),
    REPORT_NAME("Report Name"),
    NAME("Name"),
    REPORT_STATUS("Report Status"),
    COMPLIANCE_STATUS("Compliance Status"),
    DUE_DATE("Due Date"),
    MDN_RECEIVED_DATE("MDN Received Date (GMT)"),
    TIMELINE("Timeline"),
    SERIOUSNESS("Seriousness"),
    SUBMISSION_DATE("Submission Date (GMT)"),
    DATE_TYPE("Date Type"),
    REPORTING_DESTINATION("Reporting Destination"),
    REPORT_VERSION("Report Version"),
    REPORT_FORM("Report Form"),
    PRODUCT("Product"),
    LICENSE_NAME("License Name"),
    LICENSE_TYPE("License Type"),
    LICENSE_CATEGORY("License Category"),
    LICENSE_NUMBER("License Number"),
    LICENSE_COUNTRY("License Country/Region"),
    LICENSE("License Name | Country/Region | Number | Category"),
    LATE_SUBMISSIONS("Late Submission Justification"),
    REPORT_TYPE("Report Type"),
    FOLLOW_UP_TYPE("Follow Up Type");


    private final String column;
}
