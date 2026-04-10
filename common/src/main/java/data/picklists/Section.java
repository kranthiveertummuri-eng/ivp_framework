package data.picklists;

public enum Section {
    CASE_OVERVIEW("Case Overview"),
    REPORTER("Reporter"),
    PARENT("Parent"),
    STUDY("Study"),
    PATIENT("Patient"),
    PATIENT_LAB_TEST("Patient Lab Test"),
    EVENT("Event"),
    EVENTS("Event(s)"),
    EVENTS_WITHOUT_BRACKETS("Events"),
    PRODUCT("Product"),
    PRODUCTS("Products"),
    REFERENCES("References"),
    INTERMEDIARY_REPORTERS("Intermediary Reporters"),
    EVENT_PRODUCT_ASSESSMENT("Event - Product Assessment"),
    EVENT_PRODUCT_ASSESSMENTS("Event - Product Assessments"),
    SUMMARY_OF_FOLLOW_UP("Summary of Follow-Up"),
    DIFFERENCE_REPORT("Difference Report"),
    CASE_ASSESSMENT("Case Assessment"),
    ATTACHMENTS("Attachments"),
    LITERATURE("Literature"),
    DOSAGE_INFORMATION("Dosage Information");

    private final String section;

    Section(String section) {
        this.section = section;
    }

    public String getValue() {
        return section;
    }
}