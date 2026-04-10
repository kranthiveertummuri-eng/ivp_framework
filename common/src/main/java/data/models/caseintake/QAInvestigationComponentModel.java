package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;


@Builder
@Getter
@EqualsAndHashCode
@ToString
public class QAInvestigationComponentModel {
    String type;
    String status;
    String qaReceivedDate;
    String batchLot;
    Boolean batchLotTested;
    String withinSpecification;
    String batchLotResults;
    String qaInvestigationResultDate;
    String qaInvestigationResult;
    String pqcNumber;
    String qaConclusion;
}
