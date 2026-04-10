package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;


public enum VaccineFacilityTypeSnowflake{

    DOC_OFFICE("Doctor's office, Urgent care"),
    PHARMACY("Pharmacy or drug store"),
    WORK_CLINIC("Workplace Clinic"),
    PUB_CLINIC("Public Health Clinic"),
    NURSING_HOME("Nursing Home or senior living facility"),
    OTHER("Other"),
    UNKNOWN("Unknown"),
    PHYSICIAN_OFFICE("Physician Office"),
    HOSPITAL("Hospital"),
    CLINIC("Clinic"),
    SCHOOL_STUDENT_HEALTH_CLINIC("School/Student Health Clinic"),
    Long_Term_Care_for_Elderly("Long-Term Care for Elderly");


     String value;

    VaccineFacilityTypeSnowflake(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}
