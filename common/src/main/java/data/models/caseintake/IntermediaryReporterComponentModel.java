package data.models.caseintake;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class IntermediaryReporterComponentModel {
    private String intermediaryReporterParty;
    private String caseVersion;
    private Boolean reportToIntermediary;
    private String intermediarySourceParty;
    private String title;
    private Boolean reportToIntermediarySource;
}