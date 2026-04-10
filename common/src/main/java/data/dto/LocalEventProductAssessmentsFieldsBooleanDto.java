package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalEventProductAssessmentsFieldsBooleanDto {

    private Boolean eventAsReportedEventMedDraPT;
    private Boolean seriousness;
    private Boolean productName;
    private Boolean reporterCausality;
    private Boolean companyCausality;
    private Boolean datasheet;
    private Boolean listednessAsDetermined;
    private Boolean listednessAssessmentJustification;
    private Boolean listednessAssessmentJustificationText;

}
