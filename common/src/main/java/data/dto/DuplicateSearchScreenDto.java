package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class DuplicateSearchScreenDto {
    private String reporterFirstName;
    private String reporterLastName;
    private String country;
    private String productName;
    private String genericName;
    private String eventAsReported;
    private String eventStartDate;
    private String pt;
    private String caseCategory;
    private String caseType;
    private String countryOfIncidence;
    private String localReceiptDate;
    private String workflowStatus;
    private String patientFirstName;
    private String patientLastName;
    private String patientInitials;
    private String patientDateOfBirth;
    private String patientAgeAtOnset;
    private String patientAgeAtOnsetUnit;
    private String patientGender;
    private String patientSubjectID;
    private String studyProtocolID;
    private String referenceType;
    private String referenceID;
    private String organizationInstitution;
    private String institutionID;
    private String author;
    private String title;
    private String journal;
    private String year;
    private String volume;
    private String digitalObjectIdentifier;
    private String pages;
    private String caseNumber;
}
