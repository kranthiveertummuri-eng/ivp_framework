package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;


@Builder
@Getter
@EqualsAndHashCode
@ToString
public class DosageComponentModel {
    String startDate;
    String endDate;
    String dosageText;
    String dose;
    String doseUnit;
    String frequency;
    String routeOfAdministration;
    String routeOfAdministrationNF;
    String routeOfAdministrationEDQM;
    String parentRouteOfAdministration;
    String parentRouteOfAdministrationEDQM;
    String durationOfAdministration;
    String durationOfAdministrationUnit;
    String batchNumber;
    String doseSequence;
    String homeInfusion;
    String doseNumber;
    String vaccinationSite;
    String cycleSeries;
    String firstDose;
}
