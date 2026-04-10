package data.dto;

import lombok.*;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class DuplicateSearchResultsDto {
    private String intakeNumber;
    private String manufacturerReceiptDate;
    private String initialReceiptDate;
    private String sourceOfCase;
    private String assignedUser;
    private String intakeUser;
    private String caseCategory;
    private String primarySuspectProductName;
    private String primaryEventAsReported;
    private String organizationInstitution;
    private String institutionId;
    private String percentageResult;
    private String caseNumber;
    private String caseStatus;
    private String caseId;
    private String projectIdPatientId;
    private String confidenceScore;
    private String businessUnit;
    private String matchingCriteria;
    private String primaryReporter;
    private String patientInitials;
}