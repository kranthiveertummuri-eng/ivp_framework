package data.picklists;

public enum ConsumerQualificationDetailValues {


    ADMINISTRATOR_SUPERVISOR("Administrator/Supervisor"),
    BIOMEDICAL_ENGINEER("Biomedical Engineer"),
    DEVICE_UNATTENDED("Device Unattended"),
    EMERGENCY_MEDICAL_TECHNICIAN("Emergency Medical Technician"),
    HOSPITAL_SERVICE_TECHNICIAN("Hospital Service Technician"),
    MEDICAL_EQUIPMENT_COMPANY_TECHNICIAN_REPRESENTATIVE("Medical Equipment Company Technician or Representative"),
    NON_HEALTHCARE_PROFESSIONALOR("Non-Healthcare Professional"),
    OTHER_CAREGIVER("Other Caregiver"),
    OTHER_UNKNOWN_CONSUMER("Other or unknown Consumer"),
    PATIENT("Patient"),
    PATIENT_FAMILY_MEMBER_FRIEND("Patient Family Member Or Friend"),
    PHYSICIST("Physicist"),
    RISK_MANAGER("Risk Manager"),
    SERVICE_TESTING_PERSONNEL("Service and Testing Personnel"),
    SERVICE_PERSONNEL("Service Personnel"),
    THIRD_PARTY_SERVICER("Third Party Servicer"),
    LAY_USER("Lay User");

    String value;

    ConsumerQualificationDetailValues(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}