package data.models.caseprocessing;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalImputabilityAssessmentComponentModel {

    private String event;
    private String product;
    private String chronology;
    private String semiology;
    private String bibliography_Extrinsic_Accountability;
    private String algorithmic_Assessment;
    private String imputabilityScore;

}
