package domain.web.page_objects_unified.pages;


import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;

public interface IProdDosageFullView {

    IProdDosageFullViewEdit clickOnEditButtonFullView();

    IProdDosageFullView clickOnSaveButtonFullView();


    IProdDosageFullView verifyStartDate(String startDate);

    IProdDosageFullView verifyEndDate(String endDate);

    IProdDosageFullView verifyStartDateNFValue(String nfValue);

    IProdDosageFullView verifyEndDateNFValue(String nfValue);

    IProdDosageFullView verifyContinuingCB(String value);

    IProdDosageFullView verifyDurationDrugAdministration(String value);

    IProdDosageFullView verifyDosage(String value);

    IProdDosageFullViewEdit verifyLabel(String label);

    IProdDosageFullView verifyRouteAdministrationEDQM(String value);

    IProdDosageFullView verifyParentRouteAdministrationEDQM(String value);

    IProdDosageFullView verifyDose(String value);
    IProdDosageFullView verifyDoseSequence(String value);

    IProdDosageFullView verifyDurationDrugAdministrationUnit(String value);

    IProdDosageFullView verifyDoseUnit(String value);

    IProdDosageFullView verifyFrequency(String value);

    IProdDosageFullView verifyNumberUnitsInterval(String value);

    IProdDosageFullView verifyInterval(String value);

    IProdDosageFullView verifyDailyDose(String value);

    IProdDosageFullView verifyRouteAdministration(String value);

    IProdDosageFullView verifyRouteAdministrationNF(String valueNF);

    IProdDosageFullView verifyParentRouteNF(String valueNF);

    IProdDosageFullView verifyParentRoute(String value);

    IProdDosageFullView verifyActionTaken(String value);

    IBatchInformationFullViewEdit clickNewBatchInformation();

    IBatchInformationFullViewEdit clickBatchInformationEditIcon(String cellText);

    IBatchInformationFullView clickOnBatchInformationInGrid(String cellText);


    IProdDosageFullView verifyExpDateInBatchInformationGrid(String batchNumber, String expDate);

    IDeleteRowOverlay clickBatchInformationDeleteButton(String batchInformation);

    IProdDosageFullView verifyBatchInfoRecordCount(int count);

    IProdDosageFullView verifyHomeInfusion(String value);
    IProdDosageFullView verifyDoseNumber(String value);
    IProdDosageFullView verifyVaccinationSite(String value);

    IProdDosageFullView verifyVaccinationSiteNFValue(String value);

    IProdDosageFullView verifyCycleSeries(String value);
}
