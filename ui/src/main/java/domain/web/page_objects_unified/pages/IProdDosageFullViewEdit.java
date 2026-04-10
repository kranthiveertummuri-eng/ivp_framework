package domain.web.page_objects_unified.pages;


import data.models.caseintake.DosageComponentModel;

import java.util.List;

public interface IProdDosageFullViewEdit {


    IProdDosageFullViewEdit clearDose();

    IProdDosageFullViewEdit clearDoseNumber();

    IProdDosageFullViewEdit clearDoseUnit();

    IProdDosageFullViewEdit clearDoseStartDate();

    IProdDosageFullViewEdit clearDosage();

    IProdDosageFullViewEdit enterDosage(String Dosage);

    IProdDosageFullViewEdit enterDoseNumber(String Dosage);

    IProdDosageFullViewEdit clearDoseEndDate();

    IProdDosageFullViewEdit clearFrequency();

    IProdDosageFullViewEdit enterDoseStartDate(String DoseStartDate);

    IProdDosageFullViewEdit enterDurationOfDrugAdministration(String DoseStartDate);

    IProdDosageFullViewEdit verifyToolTip(String label, String toolTip);

    IProdDosageFullViewEdit verifyWarningDVC(String label, String expectedDVC);

    IProdDosageFullViewEdit verifyHelperMessageExist(String expectedDVC);

    IProdDosageFullViewEdit enterDoseEndDate(String DoseEndDate);

    IProdDosageFullViewEdit enterDose(String Dose);

    IProdDosageFullViewEdit setDoseAndUnit();

    IProdDosageFullViewEdit setFrequency(String value);

    IProdDosageFullViewEdit setRouteAdministration(String routeAdministration);

    IProdDosageFullViewEdit verifyRouteAdministrationEDQMIsDisabled();


    IProdDosageFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue);

    IProdDosageFullViewEdit verifyParentRouteAdministrationEDQMIsDisabled();

    IProdDosageFullViewEdit verifyNFListAndSelectRouteAdministrationNFValue(String nfValue);

    IProdDosageFullViewEdit setParentRouteAdministration(String parentRouteAdministration);

    IProdDosageFullViewEdit verifyNFListAndSelectParentRouteAdministrationNFValue(String nfValue);

    IProdDosageFullViewEdit verifyDoseSequencePickListValue(String label, List<String> expectedList);


    IProdDosageFullViewEdit verifyVaccinationSitePickListValue(String label, List<String> expectedList);

    IProdDosageFullViewEdit verifyHomeInfusionPickListValue(List<String> expectedList);

    IProdDosageFullViewEdit setCycleSeries(String value);

    IProdDosageFullViewEdit selectVaccinationSitePickListValue(String value);

    IProdDosageFullViewEdit selectDoseSequencePickListValue(String value);

    IProdDosageFullViewEdit selectDurationOfDrugAdminUnitPickListValue(String value);

    IProdDosageFullViewEdit selectDoseUnitPickListValue(String value);

    IProdDosageFullViewEdit selectHomeInfusionPickListValue(String value);

    IProdDosageFullViewEdit verifyLabel(String label);

    IProdDosageFullViewEdit clickProdDosageNewButton();

    IProdDosageFullView clickProdDosageGridLink(String gridLink);

    IProdDosageFullViewEdit clickProdDosageGridEditIcon(String gridLink);

    IProdDosageFullViewEdit clickProdDosageGridDeleteIcon(String gridLink);

    IProdDosageFullViewEdit clickProdDosageSaveButton();

    IProdDosageFullViewEdit clickOnSaveButtonToVerifyDVC();

    IProdDosageFullViewEdit checkContinuingBox();

    IProdDosageFullViewEdit selectActionTaken(String value);

    IProdDosageFullViewEdit fillDosageInformationFields(DosageComponentModel dosageModel);
}
