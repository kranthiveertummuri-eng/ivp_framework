package domain.web.pageobjects.overlays.caseintake.recordinformation.product;


public interface IProdDosageFullView {

    IProdDosageFullView verifyStartDate(String startDate);

    IProdDosageFullView verifyEndDate(String endDate);

    IProdDosageFullView verifyDurationDrugAdministration(String value);

    IProdDosageFullView verifyDosage(String value);

    IProdDosageFullView verifyDose(String value);

    IProdDosageFullView verifyDurationDrugAdministrationUnit(String value);

    IProdDosageFullView verifyDoseUnit(String value);
    IProdDosageFullView verifyHomeInfusion(String value);

    IProdDosageFullView verifyFrequency(String value);

    IProdDosageFullView verifyRouteAdministration(String value);

    IProdDosageFullView verifyParentRoute(String value);

    IProdDosageFullView verifyBatchNumber(String value);
    void closeRecordTab();
}
