package data.dto;

import data.enums.E2bType;
import lombok.*;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class RecordPageHeaderDto {
    private String inbox;
    private String caseNumber;
    private String businessUnit;
    private String ackStatus;
    private String mdnStatus;
    private String owner;
}
