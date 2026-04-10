package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;


@Builder
@Getter
@EqualsAndHashCode
@ToString
public class BatchInformationComponentModel {
    String batchLotNumber;
    String expirationDate;
}
