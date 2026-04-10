package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CaseErrors {
    COUNTRY_OF_INCIDENCE_IS_MISSING("\"Country of Incidence\" is missing."),
    INVALID_CASE_JUSTIFICATION("Case is invalid, but not at least one invalid Justification has been selected"),
    OVERRIDE_CASE_SERIOUSNESS_JUSTIFICATION("'Override Case Seriousness' is checked but no 'Justification' is provided"),
    CASE_CATEGORY("'Case Category' is blank"),
    CASE_TYPE("'Case Type' is blank"),
    LITERATURE_ARTICLE("Literature article' is blank but the 'Case Category' is 'Solicited Literature' or 'Unsolicited Literature'"),
    PROTOCOL_ID_IS_BLANK("'Protocol ID' is blank but is required based on the selected Case Category."),
    PRIMARY_REPORTER("No reporter is marked as 'Primary Reporter'"),
    COUNTRY_REPORTER("Reporter 'Country' is blank"),
    QUALIFICATION("Reporter 'Qualification' is blank"),
    START_DATE_OR_DURATION_BLANK("Event Seriousness Criteria 'Hospitalization' is checked, but the 'Start Date' or the 'Duration' are blank"),
    EVENT_DIAGNOSIS("\"Event\" is marked as a Symptom, but no Diagnosis is linked."),
    HOSPITAL_NAME_IS_BLANK("Event Seriousness Criteria 'Hospitalization' is checked, but the 'Hospital Name' is blank"),
    MANDATORY_INFORMATION_REPORTER("Missing mandatory Reporter Information"),
    REPORT_SOURCE_OTHER_REPORTER("The Report Source Other is updated, but no Other Contact Report Source description has been entered."),
    MRD_LESS_THAN_EVENT_START_DATE("The 'MRD' cannot be lesser than the Earliest 'Event Onset Date'"),
    CRD_LESS_THAN_EVENT_START_DATE("Earliest event onset date/time is after the initial central receipt date"),
    PATIENT_DOB_LESS_THAN_CRD("Patient's 'Date of Birth' is after the Initial 'Central Receipt Date'"),
    CASE_SERIOSNESS_CRITERIA("Please select seriousness criteria"),
    EVENT_SERIOSNESS_CRITERIA("Please select seriousness criteria."),
    RECORD_MISSING_DETAILS("The record is missing details."),
    MISSING_MANDATORY_PRODUCT_INFORMATION ("Missing mandatory Product Information"),
    PRODUCT_NAME_AS_REPORTED_BLANK("\"Product Name as Reported\" is missing."),
    SUSPECT_PRODUCT_IS_NOT_ENCODED ("\"Suspect Product\" is not encoded."),
    SUSPECT_PRODUCT_IS_NOT_SELECTED("Suspect product is not selected from the company dictionary."),
    STUDY_IS_NOT_ENCODED("Study is not encoded.");

    private String name;
}