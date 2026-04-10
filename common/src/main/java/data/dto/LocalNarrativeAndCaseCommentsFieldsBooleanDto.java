package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalNarrativeAndCaseCommentsFieldsBooleanDto {

    private Boolean caseNarrative;
    private Boolean caseNarrativeReportingLanguage;
    private Boolean narrativeSupplement;
    private Boolean narrativeSupplementReportingLanguage;
    private Boolean reporterComments;
    private Boolean reporterCommentsReportingLanguage;
    private Boolean localComments;

}
