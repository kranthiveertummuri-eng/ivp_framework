package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class MedicalHistoryComponentModel {
    private String conditionAsReported;
    private String startDate;
    private String endDate;
    private String continuing;
    private String conditionMedDraLlt;
    private String conditionMedDraPT;
    private String comments;
}
