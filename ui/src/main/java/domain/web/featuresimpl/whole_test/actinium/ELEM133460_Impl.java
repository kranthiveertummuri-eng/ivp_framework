package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.picklists.Gender;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IPatientFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import utils.LocalizationUtils;

import java.util.*;

public class ELEM133460_Impl implements Feature {

    Map<String, String> dvcMessages = new LinkedHashMap<>();

    @Override
    public void init() {

        dvcMessages = Map.of(
                UIStrings.WEIGHT, LocalizationUtils.translate(UIStrings.UNIT_IS_SELECTED_BUT_WEIGHT_VALUE_IS_NOT_ENTERED),
                UIStrings.HEIGHT, LocalizationUtils.translate(UIStrings.UNIT_IS_SELECTED_BUT_HEIGHT_VALUE_IS_NOT_ENTERED),
                UIStrings.AGE_AT_Vaccination, LocalizationUtils.translate(UIStrings.UNIT_IS_SELECTED_BUT_AGE_AT_VACCINATION_IS_NOT_ENTERED),
                UIStrings.AGE_AT_ONSET, LocalizationUtils.translate(UIStrings.UNIT_IS_SELECTED_BUT_AGE_AT_ONSET_VALUE_IS_NOT_ENTERED),
                UIStrings.GESTATION_PERIOD, LocalizationUtils.translate(UIStrings.UNIT_IS_SELECTED_BUT_GESTATION_PERIOD_VALUE_IS_NOT_ENTERED)
        );


    }

    @Override
    public void execute() {


        // Adding patient
        IPatientFullViewEdit iPatientFullViewEdit =
                UnifiedPageFactory.getCaseDetailsPage()
                        .clickNewPatient()
                        .setInitial("Miss")
                        .selectPatientGender(LocalizationUtils.translate(Gender.FEMALE.getText()))
                        .selectPregnantValue(UIStrings.YES)
                        .setWeightUnit(UIStrings.WEIGHT, "Kg")
                        .setHeightUnit(UIStrings.HEIGHT, "cm")
                        .setAgeAtVaccination(UIStrings.AGE_AT_Vaccination, LocalizationUtils.translate(UIStrings.DAY))
                        .setAgeAtOnSet(UIStrings.AGE_AT_ONSET, LocalizationUtils.translate(UIStrings.DAY))
                        .setGestationPeriodValue(UIStrings.GESTATION_PERIOD, LocalizationUtils.translate(UIStrings.DAY));
        // verifying DVC in Patient screen
        dvcMessages.forEach((label, message) ->
                CaseProcessingPageFactory.getCaseProcessingComponents().verifyDVC(
                        LocalizationUtils.translate(label),
                        "warnings",
                        message
                ));
        iPatientFullViewEdit.clickSaveButton();

        // verifying DVC in Neonates screen
        UnifiedPageFactory.getCaseDetailsPage().clickOnPatientInGrid("Miss");
        CaseIntakePageFactory.getPatientNeonate().clickOnNewButton().selectWeightUnit("kg");

        CaseProcessingPageFactory.getCaseProcessingComponents().verifyDVC(
                LocalizationUtils.translate(UIStrings.WEIGHT),
                "warnings",
                LocalizationUtils.translate("Unit is selected but Weight value is not entered"));


    }
}
