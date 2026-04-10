package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.picklists.Gender;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import utils.LocalizationUtils;

public class ELEM137472_Impl implements Feature {

    final String fullDate = "20240130";
    final String expectedFullDate = "2024-01-30";
    final String partialDate_1 = "202401##";
    final String expectedPartialDate_1 = "2024-01";
    final String partialDate_2 = "2024####";
    final String expectedPartialDate_2 = "2024";
    final String errorDate = "20241313";
    final String errorMessage = LocalizationUtils.translate("Incorrect Date DVC Message");

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        // Adding event
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReported("test")
                .searchOutcome(UIStrings.FATAL)
                .clickResultsinDeathCB()
                .clickOnSaveButton();
        // Adding patient
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .setInitial("Mr")
                .selectPatientGender(LocalizationUtils.translate(Gender.FEMALE.getText()))
                .selectPregnantValue(UIStrings.YES)
                .clickSaveButton();

      // verifying patient date full date and error message
        UnifiedPageFactory.getCaseDetailsPage().clickPatientEditIcon("Mr")

                .setDateOfBirth(errorDate).verifyDATEErrorMessage(errorMessage).setDateOfBirth(fullDate)
                .setLMPDate(errorDate).verifyDATEErrorMessage(errorMessage).setLMPDate(fullDate)
                .expandDeathDetailsSection()
                .setDateOfDeath(errorDate).verifyDATEErrorMessage(errorMessage).setDateOfDeath(fullDate)
                .setDueDate(errorDate).verifyDATEErrorMessage(errorMessage).setDueDate(fullDate)
                .clickSaveButton();

        UnifiedPageFactory.getCaseDetailsPage().clickOnPatientInGrid("Mr")

                .verifyDateOfBirth(expectedFullDate)
                .verifyLMPDate(expectedFullDate)
                .expandDeathDetailsSection()
                .verifyDateOfDeath(expectedFullDate)
                .verifyDateOfBirth(expectedFullDate);
        UnifiedPageFactory.getCaseProcessingComponents().closeAllCaseTabs();

        // verifying patient partial date 1
        verifyDates(partialDate_1, expectedPartialDate_1);
        UnifiedPageFactory.getCaseProcessingComponents().closeAllCaseTabs();

        // verifying patient partial date 2
        verifyDates(partialDate_2, expectedPartialDate_2);


        // Medical history full date and error
       UnifiedPageFactory.getCaseProcessingComponents().clickGridNewButton(LocalizationUtils.translate(UIStrings.MEDICAL_HISTORY));
        UnifiedPageFactory.getPatientMedicalHistoryOverlay()
                .fillStartDate(errorDate).verifyDATEErrorMessage(errorMessage).fillStartDate(fullDate)
                .fillEndDate(errorDate).verifyDATEErrorMessage(errorMessage).fillEndDate(fullDate)
                .save();
        UnifiedPageFactory.getCaseProcessingComponents().clickGridLink(
                LocalizationUtils.translate(UIStrings.CONDITION_TYPE),
                LocalizationUtils.translate(UIStrings.CLICK_TO_VIEW));

        // verify expected full date and partial date 1 and partial date 2
        UnifiedPageFactory.getPatientMedicalHistoryFullView()
                .verifyStartDate(expectedFullDate).verifyEndDate(expectedFullDate)
                .clickOnEditButtonFullView()
                .setStartDate(partialDate_1).setEndDate(partialDate_1)
                .clickOnSaveButton()
                .verifyStartDate(expectedPartialDate_1).verifyEndDate(expectedPartialDate_1)
                .clickOnEditButtonFullView()
                .setStartDate(partialDate_2).setEndDate(partialDate_2)
                .clickOnSaveButton()
                .verifyStartDate(expectedPartialDate_2).verifyEndDate(expectedPartialDate_2);
                UnifiedPageFactory.getCaseProcessingComponents().closeAllCaseTabs();




        // Medical PRODUCT full date and error
        UnifiedPageFactory.getCaseDetailsPage().clickOnPatientInGrid("Mr");
        UnifiedPageFactory.getCaseProcessingComponents().clickGridNewButton(LocalizationUtils.translate(UIStrings.PRODUCT_HISTORY));
        UnifiedPageFactory.getPatientProductHistoryOverlay()
                .fillStartDate(errorDate).verifyDATEErrorMessage(errorMessage).fillStartDate(fullDate)
                .fillEndDate(errorDate).verifyDATEErrorMessage(errorMessage).fillEndDate(fullDate).save();

        UnifiedPageFactory.getCaseProcessingComponents().clickGridLink(
                LocalizationUtils.translate(UIStrings.PRODUCT_NAME_AS_REPORTED),
                LocalizationUtils.translate(UIStrings.CLICK_TO_VIEW));

        // verify expected full date and partial date 1 and partial date 2
        UnifiedPageFactory.getPatientProductHistoryFullView()
                .verifyStartDate(expectedFullDate).verifyEndDate(expectedFullDate)
                .clickOnEditButtonFullView()
                .setStartDate(partialDate_1).setEndDate(partialDate_1)
                .clickOnSaveButton()
                .verifyStartDate(expectedPartialDate_1).verifyEndDate(expectedPartialDate_1)
                .clickOnEditButtonFullView()
                .setStartDate(partialDate_2).setEndDate(partialDate_2)
                .clickOnSaveButton()
                .verifyStartDate(expectedPartialDate_2).verifyEndDate(expectedPartialDate_2);

    }


    void verifyDates(String date, String expectedDate) {
        UnifiedPageFactory.getCaseDetailsPage().clickPatientEditIcon("Mr")

                .setDateOfBirth(date)
                .setLMPDate(date)
                .expandDeathDetailsSection()
                .setDateOfDeath(date)
                .setDueDate(date)
                .clickSaveButton();

        UnifiedPageFactory.getCaseDetailsPage().clickOnPatientInGrid("Mr")

                .verifyDateOfBirth(expectedDate)
                .verifyLMPDate(expectedDate)
                .expandDeathDetailsSection()
                .verifyDateOfDeath(expectedDate)
                .verifyDateOfBirth(expectedDate);
    }
}
