package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalImputabilityAssessmentFieldsBooleanDto {

    private Boolean event;
    private Boolean product;
    private Boolean chronology;
    private Boolean semiology;
    private Boolean bibliography_Extrinsic_Accountability;
    private Boolean algorithmic_Assessment;
    private Boolean imputabilityScore;

}
