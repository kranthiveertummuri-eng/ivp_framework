package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;


public enum PatientDropOutReasonSnowflake implements PicklistFromSnowflake {




    ADVERSE_EVENT("PATIENT_DROPOUT_REASON.1"),
    COMPLETED_STUDY_TREATMENT_PERIOD("PATIENT_DROPOUT_REASON.2"),
    POOR_COMPLIANCE_PROTOCOL("PATIENT_DROPOUT_REASON.3"),
    DISEASE_PROGRESSION("PATIENT_DROPOUT_REASON.4"),
    COMPLETED_FOLLOW_UP_PERIOD("PATIENT_DROPOUT_REASON.5"),
    REQUEST_FROM_INVESTIGATOR("PATIENT_DROPOUT_REASON.6"),
    LACK_OF_EFFICACY("PATIENT_DROPOUT_REASON.7"),
    NOT_APPLICABLE("PATIENT_DROPOUT_REASON.8"),
    NONE("PATIENT_DROPOUT_REASON.9"),
    OTHER_REASON("PATIENT_DROPOUT_REASON.10"),
    REQUEST_FROM_SUBJECT_INVESTIGATOR_REQUEST("PATIENT_DROPOUT_REASON.11"),
    REQUEST_FROM_SUBJECT("PATIENT_DROPOUT_REASON.12"),
    UNKNOWN("PATIENT_DROPOUT_REASON.13"),
    LOST_FOLLOW_UP("PATIENT_DROPOUT_REASON.14"),
    INVESTIGATIONAL_PRODUCT_DISCONTINUATION("PATIENT_DROPOUT_REASON.15");

    final String code;

    PatientDropOutReasonSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefPicklistValueQueries.getValueByCode(code).getLabelLocalized();
    }

    @Override
    public String getRecordId() {
        return VwRefPicklistValueQueries.getValueByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }
}
