package data.picklists;

public enum Justification {
    INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED("Incoming file is not related to existing case selected"),
    INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED("Incoming file contains followup information to existing case selected"),
    INCOMING_CASE_DATA_IS_DUPLICATE_TO_EXISTING_CASE_DATA("Incoming case data is duplicate to existing case data"),
    CASE_RECORD_AUTO_ASSIGNED_TO_ROW_BU("Case Record was auto assigned to ROW BU"),
    CASE_RECORD_AUTO_ASSIGNED_ON_BU_ASSIGNMENT_CONFIGURATION("Case Record was auto assigned based on BU assignment configuration PAS-001"),
    UPDATING_TO_DATE_WHEN_RECORD_WAS_RECEIVED_BY_COMPANY_REPRESENTATIVE("Updating to date when record was received by company representative"),
    NOT_REQUIRED("Not Required"),
    OTHER("Other");
    private final String justification;

    Justification(String justification) {
        this.justification = justification;
    }

    public String getValue() {
        return justification;
    }
}
