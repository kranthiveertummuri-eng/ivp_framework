package data.picklists;

public enum HCPOtherQualificationDetailValues {

    AUDIOLOGIST("Audiologist"),
    DENTAL_ASSISTANT("Dental Assistant"),
    DENTAL_HYGIENIST("Dental Hygienist"),
    DENTIST("Dentist"),
    DIETICIAN("Dietician"),
    MEDICAL_ASSISTANT("Medical Assistant"),
    MEDICAL_TECHNOLOGIST("Medical Technologist"),
    NUCLEAR_MEDICINE_TECHNOLOGIST("Nuclear Medicine Technologist"),
    OCCUPATIONAL_THERAPIST("Occupational Therapist"),
    OTHER_UNKNOWN_HEALTH_CARE_PROFESSIONAL("Other or unknown Health Care Professional"),
    PARAMEDIC("Paramedic"),
    PHLEBOTOMIST("Phlebotomist"),
    PHYSICAL_THERAPIST("Physical Therapist"),
    RADIOLOGIC_TECHNOLOGIST("Radiologic Technologist"),
    RESPIRATORY_THERAPIST("Respiratory Therapist"),
    SPEECH_THERAPIST("Speech Therapist");

    String value;

    HCPOtherQualificationDetailValues(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}