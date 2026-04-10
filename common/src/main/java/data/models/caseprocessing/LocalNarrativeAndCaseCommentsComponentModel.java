package data.models.caseprocessing;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalNarrativeAndCaseCommentsComponentModel {

    private String caseNarrative;
    private String narrativeReportingLanguage;
    private String narrativeSupplement;
    private String narrativeSupplementReportingLanguage;
    private String reporterComments;
    private String reporterCommentsReportingLanguage;
    private String localComments;

}
