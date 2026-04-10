package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class IntakeSearchResultsDto {
    private String intakeNumber;
    private String manufacturerReceiptDate;
    private String sourceOfCase;
    private String assignedUser;
    private String intakeUser;
    private String caseCategory;
    private String primarySuspectProductName;
    private String primaryEventAsReported;
    private String organizationInstitution;
    private String institutionId;
}