package data.enums.caseintake;

public enum ReferenceType {
    COMPANION_CASE("Companion Case"),
    AFFILIATE_NUMBER("Affiliate Number"),
    CASE_COPY("Case Copy"),
    CALL_CENTER_NUMBER("Call Center Number"),
    ADDITIONAL_STUDY_ID("Additional Study ID"),
    IVP_INTAKE_NUMBER("IVP Intake Number"),
    PREVIOUS_PATIENT_ID("Previous Patient ID"),
    SPECIALIST_NUMBER("Specialist Number"),
    TREATMENT_NUMBER("Treatment Number"),
    WORLDWIDE_UNIQUE_IDENTIFIER("Worldwide Unique Identifier");
    private final String item;

    ReferenceType(String item) {
        this.item = item;
    }

    public String getValue() {
        return item;
    }
}