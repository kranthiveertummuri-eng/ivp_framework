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
public class PatientMedicalHistoryComponentModel {
    String continuing;
    String itemReportedEn;
    String conditionType;
    String medDRARefId;
    LocalDate startDate;
    LocalDate endDate;
}