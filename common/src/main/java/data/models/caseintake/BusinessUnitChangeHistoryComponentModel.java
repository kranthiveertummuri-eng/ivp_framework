package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class BusinessUnitChangeHistoryComponentModel {
    LocalDateTime dateTime;
    String originBusinessUnit;
    String targetBusinessUnit;
    String assignedBy;
    String justification;
}
