package data.picklists;

public enum PhysicianQualificationDetailValues {

    COSMETIC_SURGEON("Cosmetic Surgeon"),
    DERMATOLOGIST("Dermatologist"),
    ENDOCRINOLOGIST("Endocrinologist"),
    GENERAL_PRACTITIONER("General Practitioner"),
    GERIATRICS("Geriatrics"),
    HEALTH_CARE_PROFESSIONAL("Health Care Professional"),
    OB_GYN("OB/GYN"),
    ONCOLOGIST("Oncologist"),
    OTHER_OR_UNKNOWN_PHYSICIAN("Other or unknown Physician"),
    PEDIATRICIAN("Pediatrician"),
    PHYSICIAN("Physician"),
    PHYSICIAN_ASSISTANT("Physician Assistant"),
    PSYCHIATRIST("Psychiatrist");

    String value;

    PhysicianQualificationDetailValues(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}