package repository.e2b;

public enum ReportSection {
    NONE(""),
    MESSAGE_HEADER("Safety Report Message Information"),
    SAFETY_REPORT_INFO("Safety Report Information"),
    PRIMARY_SOURCE_INFO("Primary source(s) of information"),
    SENDER_INFO("Sender Information"),
    RECEIVER_INFO("Receiver Information"),
    PATIENT_INFO("Patient Information"),
    MEDICAL_HISTORY("Relevant medical history and concurrent conditions"),
    DRUG_HISTORY("Relevant past drug history"),
    PARENT_INFO("Parent Information for parent-child report"),
    RELEVANT_MEDICAL_HISTORY_OF_PARENT("Relevant Medical History and Concurrent Conditions of Parent"),
    REACTION_INFO("Event Information"),
    LAB_TEST_INFO("Lab Tests Information"),
    DRUG_INFO("Drug(s) Information (B.4)"),
    ACTIVE_SUBSTANCE("Active Substance Information"),
    RELATEDNESS_OF_DRUG_REACTION("Relatedness of drug to reaction(s)/event(s)"),
    SUMMARY("Narrative Information"),
    IN_CASE_OF_DEATH("In case of death"),
    DUPLICATE_REPORT_INFORMATION("Duplicate Report Information");

    ReportSection(String sectionName) {
        this.sectionName = sectionName;
    }

    private String sectionName;

    public String getSectionName() {
        return this.sectionName;
    }
}
