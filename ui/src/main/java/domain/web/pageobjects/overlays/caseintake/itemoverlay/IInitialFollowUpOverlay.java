package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import data.picklists.*;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InitialFollowUpComponentModel;

public interface IInitialFollowUpOverlay {

    IInitialFollowUpOverlay fillManufacturerReceiptDate(String mrd);

    IInitialFollowUpOverlay fillLocalReceiptDate(String initialFollowUpModel);

    IInitialFollowUpOverlay clickCaseSeriousCheckbox();

    IInitialFollowUpOverlay clickMedicallyCheckbox();

    IInitialFollowUpOverlay clickRequiringInterventionCheckbox();

    IInitialFollowUpOverlay clickHospitalizationCheckbox();

    IInitialFollowUpOverlay clickLifeThreateningCheckbox();

    IInitialFollowUpOverlay clickResultInDeathCheckbox();

    IInitialFollowUpOverlay clickDisablingCheckbox();

    IInitialFollowUpOverlay clickCongenitalAnomaly();

    IInitialFollowUpOverlay clickOtherSeriousCheckbox();

    IInitialFollowUpOverlay fillCentralReceiptDate(String initialFollowUpModel);

    IInitialFollowUpOverlay fillChangeSummary(String initialFollowUpModel);

    IInitialFollowUpOverlay verifyMRDisEqualTo(InitialFollowUpComponentModel initialFollowUpModel);

    IInitialFollowUpOverlay verifyLRDisEqualTo(InitialFollowUpComponentModel initialFollowUpModel);

    IInitialFollowUpOverlay verifyCRDisEqualTo(InitialFollowUpComponentModel initialFollowUpModel);

    IInitialFollowUpOverlay verifyMRDFutureErrorDisplayed();

    IInitialFollowUpOverlay verifyMRDEventErrorDisplayed();

    IInitialFollowUpOverlay verifyMRDPatientErrorDisplayed();

    IInitialFollowUpOverlay verifyEmptyLocalANDCentralErrorDisplayed();

    IInitialFollowUpOverlay verifyLessCentralErrorDisplayed();

    IInitialFollowUpOverlay verifyFutureCentralErrorDisplayed();

    IInitialFollowUpOverlay selectCaseValidity(String caseValidity);

    IInitialFollowUpOverlay selectCaseClassification(CaseClassificationValues caseClassificationValue);

    IInitialFollowUpOverlay selectCaseType(CaseTypeSnowflake caseType);

    IInitialFollowUpOverlay selectMedicallyConfirmed(MedicallyConfirmedSnowflake medicallyConfirmedValue);

    IInitialFollowUpOverlay selectCaseCausality(CaseCausalitySnowflake caseCausalityValue);

    IInitialFollowUpOverlay selectCaseListedness(CaseListednessSnowflake listednessValue);

    IInitialFollowUpOverlay clickOverrideCaseSeriousnessCheckbox();

    IIntakeItemRecordPage save();

    IIntakeItemRecordPage cancel();

    IInitialFollowUpOverlay fillCaseCategory(CaseCategorySnowflake caseCategoryValue);

    IInitialFollowUpOverlay fillCountryOfIncidence(CountrySnowflake country);

    IInitialFollowUpOverlay verifyWarningMessage(String field, String errorMessage, boolean isDisplayed);

    void verifyFieldShouldNotBeEmptyAlertMessage(String fieldLabel);

    IInitialFollowUpOverlay verifyCheckBoxDisplayed(boolean isDisplayed);
}
