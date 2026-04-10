package domain.web.featuresimpl.whole_test.actinium;


import data.constans.UIErrors;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static data.constans.UIStrings.CLICK_TO_VIEW;

public class Verify_DVC_Strength_And_Strength_Unit_For_Patient_And_Parent implements Feature {


    String strength = UiSheetLabelsFromSnowflake_M_Z.STRENGTH__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel();
    String strength_dvc = String.format(UIErrors.UNIT_ASSOCIATED_ENTERED_BUT_NO_UNIT_IS_SELECTED,strength);
    String strength_Unit = UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel();
    String strength_Unit_dvc = String.format(UIErrors.UNIT_IS_SELECTED_BUT_VALUE_IS_NOT_ENTERED,strength_Unit.replace(" [Unit]",""));

    @Override
    public void init() {
    }

    @Override
    public void execute() {




        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .clickSaveButton();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(CLICK_TO_VIEW)
                .clickNewPatientsProductHistory()
                .clickSave()
                .clickOnPatientsProductHistoryOnGrid(CLICK_TO_VIEW)
                .clickNewSubstanceInformation()
                .enterSubstanceStrength("1")
                .clickOnSave()
                .clickOnSubstanceInformationInGrid(CLICK_TO_VIEW)
                .verifyWarningMessage(strength, strength_dvc,true)
                .clickOnEditButton()
                .selectSubstanceUnit("%")
                .clickOnFullViewEditSaveButton()
                .verifyWarningMessage(strength, strength_dvc,false)
                .clickOnEditButton()
                .enterSubstanceStrength("")
                .clickOnFullViewEditSaveButton()
                .verifyWarningMessage(strength_Unit, strength_Unit_dvc,true)
                .clickOnEditButton()
                .enterSubstanceStrength("2")
                .clickOnFullViewEditSaveButton()
                .verifyWarningMessage(strength_Unit, strength_Unit_dvc,false);


        UnifiedPageFactory.getCaseProcessingComponents().closeAllCaseTabs();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewParent()
                .clickSave();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnParentInGrid(CLICK_TO_VIEW)
                .clickNewParentProductHistory()
                .clickOnSaveProductHistory()
                .clickOnParentsProductHistoryOnGrid(CLICK_TO_VIEW)
                .clickNewSubstanceInformation()
                .enterSubstanceStrength("1")
                .clickOnSave()
                .clickOnSubstanceInformationInGrid(CLICK_TO_VIEW)
                .verifyWarningMessage(strength, strength_dvc,true)
                .clickOnEditButton()
                .selectSubstanceUnit("%")
                .clickOnFullViewEditSaveButton()
                .verifyWarningMessage(strength, strength_dvc,false)
                .clickOnEditButton()
                .enterSubstanceStrength("")
                .clickOnFullViewEditSaveButton()
                .verifyWarningMessage(strength_Unit, strength_Unit_dvc,true)
                .clickOnEditButton()
                .enterSubstanceStrength("2")
                .clickOnFullViewEditSaveButton()
                .verifyWarningMessage(strength_Unit, strength_Unit_dvc,false);

    }
}
