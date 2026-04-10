package domain.web.page_objects_unified.pages;

import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;

import java.util.List;

public interface ICaseOverviewFullViewEdit {

    ICaseOverviewFullViewEdit clickOnCancelButtonFullView();

    ICaseOverviewFullViewEdit clickOnSaveButtonFullView();

    ICaseOverviewFullViewEdit verifyNumberofPatientDisable();

    ICaseOverviewFullViewEdit verifyLiteraturePopMessage();

    ICaseOverviewFullViewEdit verifyStudyPopMessage();

    ICaseOverviewFullViewEdit verifyDeleteMsg();

    ICaseOverviewFullViewEdit clickStudyPopMessageYesBtn();

    ICaseOverviewFullViewEdit clickLiteraturePopMessageYesBtn();

    ICaseOverviewFullViewEdit clearCaseType();

    ICaseOverviewFullViewEdit clearCaseCat();
    ICaseOverviewFullViewEdit clearCountryOfIncidence();

    ICaseOverviewFullViewEdit enterJustificatonText(String JustiText);

    ICaseOverviewFullViewEdit clickOverrideCSCB();

    ICaseOverviewFullViewEdit clickNonseriousCB();

    ICaseOverviewFullViewEdit clickMedicallySignificantCB();

    ICaseOverviewFullViewEdit clickRequiringInterventionCB();

    ICaseOverviewFullViewEdit clickCausedProlongedHospitalizationCB();

    ICaseOverviewFullViewEdit clickLifeThreateningCB();

    ICaseOverviewFullViewEdit unCheckLifeThreateningCB();

    ICaseOverviewFullViewEdit clickResultsinDeathCB();

    ICaseOverviewFullViewEdit clickDisablingIncapacitatingCB();

    ICaseOverviewFullViewEdit clickCongenitalAnomalyBirthDefectCB();

    ICaseOverviewFullViewEdit selectCountryOfIncidence(String countryOfIncidence);

    ICaseOverviewFullViewEdit verifyCOIChange(String val);

    ICaseOverviewFullViewEdit selectCaseType(String caseType);

    ICaseOverviewFullViewEdit selectCaseValidity(String caseValidity);

    ICaseOverviewFullViewEdit selectCaseCategory(String caseCategory);

    ICaseOverviewFullViewEdit verifyCaseCategoryPickListValues(List<String> expectedValues);

    ICaseOverviewFullViewEdit selectMrdJustification(String mrdJustification);

    ICaseOverviewFullViewEdit verifyIfMrdJustificationOtherIsEnabled(Boolean shouldBeEnabled);

    ICaseOverviewFullViewEdit setMrdJustificationDescription(String mrdJustification);
    ICaseOverviewFullViewEdit setMrdAsToday();

    ICaseOverviewFullViewEdit setMrd(String date);

    ICaseOverviewFullViewEdit waitUntilLoaded();

    ICaseOverviewFullViewEdit fillFields(IntakeComponentModel intakeComponentModel);

    ICaseOverviewFullViewEdit fillFields(CaseComponentModel caseComponentModel);
}
