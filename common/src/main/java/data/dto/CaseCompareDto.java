package data.dto;

import data.enums.caseintake.ItemStatus;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class CaseCompareDto {
    private String relationship;
    private String justification;
    private ItemStatus intakeStatus;
}
