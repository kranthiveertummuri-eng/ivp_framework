package data.enums.caseintake;

public enum DuplicateSearchResultColumns {

    CASE_NUMBER("Case Number"),
    CASE_STATUS("Case Status"),
    LOCAL_RECIEPT_DATE("Local Receipt Date"),
    COUNTRY_OF_INCIDENCE("Country of Incidence"),
    BUSINESS_UNIT("Business Unit"),
    PRIMARY_EVENT("Primary Event"),
    PRIMARY_PRODUCT("Primary Product"),
    PRIMARY_REPORTER("Primary Reporter"),
    PRIMARY_REPORTER_COUNTRY("Primary Reporter Country"),
    ORGANIZATION_INSTITUTE("Organization / Institution"),
    PATIENT_INITIALS("Patient Initials"),
    PROJECT_ID_PATIENT_ID("Project ID / Patient ID"),
    INSTITUTE_ID("Institution ID"),
    CASE_CATEGORY("Case Category");

    private final String column;

    DuplicateSearchResultColumns(String column) {
        this.column = column;
    }

    public String getValue() {
        return column;
    }
}
