package data.enums.casesubmission;

public enum ReportFields {
    REPORTING_DESTINATION("Reporting Destination"),
    FOLLOW_UP_TYPE("Follow Up Type"),
    REPORT_FORM("Report Form"),
    JUSTIFICATION("Justification"),
    PRODUCT("Product"),
    JUSTIFICATION_DETAILS("Justification Details"),
    LICENSE_COUNTRY_NUMBER_CATEGORY("License Name | Country/Region | Number | Category"),
    FINAL_COMPLETE_REPORT("Final/Complete Report"),
    REPORT_TIMELINE("Report Timeline"),
    REPORT_TYPE("Report Type"),
    APPROVAL_REQUIRED("Approval Required"),
    SUPPRESS_LOCAL_PACKAGE("Suppress Local Package"),
    PROTECT_CONFIDENTIALITY("Protect Confidentiality"),
    PROTECT_UNBLINDED_INFORMATION("Protect Unblinded Information"),
    MRD("MRD"),
    CSR_NUMBER("CSR Number"),
    VERSION_NUMBER("Version Number");

    private final String reportFields;

    ReportFields(String reportFields) {
        this.reportFields = reportFields;
    }

    public String getReportFields() {
        return reportFields;
    }
    }