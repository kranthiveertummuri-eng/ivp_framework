package domain.web.pageobjects.components;

public enum RelatedList {

    ATTACHMENTS("Attachments"),
    PRODUCTS("Products"),
    ROUTING_HISTORY("Routing History"),
    EVENTS("Events"),
    STUDY("Study"),
    EVENT_PRODUCT_ASSESSMENT("Event - Product Assessments"),
    REPORTERS("Reporters"),
    STUDY_ARMS("Study Arm(s)"),
    INITIAL_FOLLOW_UP("Initial / Follow Up"),
    PATIENT("Patient"),
    PATIENTS_LAB_TESTS("Patient Lab Tests"),
    PATIENTS_PRODUCTS_HISTORY("Patient's Product History"),
    PATIENTS_MEDICAL_HISTORY("Patient's Medical History"),
    PATIENTS_VACCINE_HISTORY("Patient's Vaccine History"),
    CAUSE_OF_DEATH_AUTOPSY("Cause of Death / Autopsy"),
    PRIOR_VACCINE_RELATED_ADVERSE_EVENTS("Prior Vaccine Related Adverse Events"),
    PRODUCT_DEVICE_CODES("Product Device Codes"),
    PARENT("Parent"),
    QA_INVESTIGATIONS("QA Investigations"),
    NARRATIVE_AND_CASE_COMMENTS("Narrative and Case Comments"),
    NEONATES("Neonates"),
    PARENTS_MEDICAL_HISTORY("Parent's Medical History"),
    PARENTS_PRODUCT_HISTORY("Parent's Product History"),
    PARENTS_PRODUCT_HISTORY__TILTED_APOSTROPHE("Parent’s Product History"),
    SUBSTANCE_INFORMATION("Substance Information"),
    SUBSTANCE_NAME("Substance Name"),
    EVENT_HOSPITALIZATIONS("Event Hospitalizations"),
    STUDY_PRODUCTS("Study Product(s)"),
    STUDY_ARM_NAME("Study Arm Name"),
    PRODUCT_INDICATION("Product Indication"),
    DOSAGE_INFORMATION("Dosage Information"),
    COMPANY_DIAGNOSIS("Company Diagnosis"),
    CONSTITUENT_INFORMATION("Constituent Information"),
    ADDITIONAL_PRODUCT_CATEGORIES("Additional Product Categories"),
    BATCH_INFORMATION("Batch Information"),
    UPCOMING_AND_OVERDUE("Upcoming & Overdue"),
    BUSINESS_UNIT_CHANGE_HISTORY("Business Unit Change History"),
    INTERMEDIARY_REPORTERS("Intermediary Reporters"),
    POTENTIAL_DUPLICATES("Potential Duplicates"),
    CSR_PRODUCT_LOCALS("CSR Product Locals"),
    LOCAL_EVENT_PRODUCT_ASSESSMENT("Local Event-Product Assessments"),
    VACCINE("Vaccine"),
    DEVICE("Device"),
    COI("Country of Incidence"),
    REFERENCES("References"),
    IMPUTABILITY_ASSESSMENT("Imputability Assessment"),
    GLOBAL_FORMS("Global Forms"),
    PRIOR_VACCINE_RELATED_ADVERSE_EVENTS__RSMALL("Prior Vaccine related Adverse Events"),
    CSR_VERSION("CSR Version");
    private final String text;

    RelatedList(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
