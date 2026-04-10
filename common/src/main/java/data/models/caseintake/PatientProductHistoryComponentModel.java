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
public class PatientProductHistoryComponentModel {
    String indicationAsReportedEn;
    String eventMedDRARefId;
    String medicinalProductId;
    String productDictionary;
    String productNameAsReportedEn;
    String productNameEn;
    String genericNameEn;
    LocalDate startDate;
    LocalDate endDate;
}