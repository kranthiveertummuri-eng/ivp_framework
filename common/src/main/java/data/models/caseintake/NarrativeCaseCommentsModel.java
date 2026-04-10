package data.models.caseintake;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class NarrativeCaseCommentsModel {

    private String caseComment;
    private String reporterComment;
    private String senderComment;
    private String caseNarrative;
    private String narrativeSupplement;
    private String companyDiagnosis;
    private String companyComments;
    private String analysisOfSimilarEvents;
}
