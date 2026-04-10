package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.IEPALicensesOverlay;

public interface IEventProductAssessmentFullView {

    IEventProductAssessmentFullView verifyCausalityAssessmentSection();

    IEventProductAssessmentFullView verifyFirstDoseToOnsetDetails(String value, String unit);

    IEventProductAssessmentFullView verifyLastDoseToOnsetDetails(String value, String unit);

    IEventProductAssessmentFullView verifyDechallenge(String value);

    IEventProductAssessmentFullView verifyrechallenge(String value);

    IEventProductAssessmentFullView verifyreporterCausalitySource(String value);

    IEventProductAssessmentFullView verifyreporterCausalityMethod(String value);

    IEventProductAssessmentFullView verifyreporterCausality(String value);

    IEventProductAssessmentFullView verifycompanyCausality(String value);

    IEventProductAssessmentFullView verifycompanyCausalityMethod(String value);

    IEventProductAssessmentFullView verifycompanyCausalitySource(String value);

    IEventProductAssessmentFullView verifyPartnerCausalitySource(String value);

    IEventProductAssessmentFullView verifyPartnerCausality(String value);

    IEventProductAssessmentFullView verifyPartnerCausalityMethod(String value);


    IEventProductAssessmentFullView verifyDechallengecomboSize(int value);

    IEventProductAssessmentFullView verifyrechallengecomboSize(int value);

    IEventProductAssessmentFullView verifycompanyCausalitySourcecomboSize(int value);

    IEventProductAssessmentFullView verifyreporterCausalitySourcecomboSize(int value);

    IEventProductAssessmentFullView verifycompanyCausalitycomboSize(int value);

    IEventProductAssessmentFullView verifyreporterCausalitycomboSize(int value);

    IEventProductAssessmentFullView verifycompanyCausalityMethodcomboSize(int value);

    IEventProductAssessmentFullView verifyUnsavedDataMessage(String message, String buttonName);

    IEventProductAssessmentFullView verifynoAssessmentRecordMessage(String value);

    IEventProductAssessmentFullView clickOnEditButoon();


    IEventProductAssessmentFullView verifyProductInformation(String field, String expValue);

    IEventProductAssessmentFullView verifyThatListednessAssessmentIsNotEmpty();

    IEventProductAssessmentFullView verifyListednessValueForDataSheet(String datasheet, String expValue);

    IEventProductAssessmentFullView clickOnRadioButton(String eventPT);

    IEventProductAssessmentFullView verifyDataSheetRowValues(String datasheet, String expValue);

    IEPALicensesOverlay verifyModelWindowIsOpenUpOnLicenseButtonClick(String dataSheet);
}
