package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import data.picklists.CountrySnowflake;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.ReportersComponentModel;

public interface IReporterOverlay {
    IReporterOverlay checkPrimaryReporter(ReportersComponentModel reportersComponentModel);

    IReporterOverlay fillCountry(CountrySnowflake country);

    IReporterOverlay fillFirstName(ReportersComponentModel reportersComponentModel);
    IReporterOverlay fillFirstNameTranslation(ReportersComponentModel reportersComponentModel);
    IReporterOverlay fillLastNameTranslation(ReportersComponentModel reportersComponentModel);
    IReporterOverlay fillMiddleNameTranslation(ReportersComponentModel reportersComponentModel);
    IReporterOverlay fillDepartmentTranslation(ReportersComponentModel reportersComponentModel);
    IReporterOverlay fillOrganizationTranslation(ReportersComponentModel reportersComponentModel);
    IReporterOverlay fillLastName(ReportersComponentModel reportersComponentModel);

    IReporterOverlay countryOfIncidenceIsEqualTo(CountrySnowflake country);

    IReporterOverlay verifyInputFieldsDisabled();

    IReporterOverlay verifyInputFieldsEnabled();

    IReporterOverlay verifyComboboxFieldsDisabled();

    IReporterOverlay verifyAllFieldsDisabled();

    IReporterOverlay verifyAllFieldsEnabled();

    IReporterOverlay verifyComboboxFieldsEnabled();

    IIntakeItemRecordPage save();
    IIntakeItemRecordPage saveOnEditPage();

    IIntakeItemRecordPage cancel();

    IReporterOverlay verifyPopupDisplayed();

    IReporterOverlay setCountryNFValue(String dropdownValue);

    IReporterOverlay setQualificationNoneValue(String dropdownValue);

    IReporterOverlay setPhoneNumberNoneValue(String dropdownValue);

    IReporterOverlay setReportSectionValue(String reportSectionValue);

    IReporterOverlay fillReporterSourceOther(String value);

    IReporterOverlay verifyTitleSalutation(String field);

    IReporterOverlay fillQualification(String qualification);

    IReporterOverlay isContactCorrespondenceChosen(String contactCorrespondence);

    IReporterOverlay setContactCorrespondenceValue(String contactCorrespondence);

    IReporterOverlay fillPhoneNumber(String phoneNumber);
    IReporterOverlay verifyCountry(String country);

    IReporterOverlay verifyCounty(String country);

    IReporterOverlay verifyStateOrProvince1(String value);
    IReporterOverlay verifyStateOrProvince2(String value);
    IReporterOverlay verifyFirstName(String value);
    IReporterOverlay verifyMiddleName(String value);
    IReporterOverlay verifyLastName(String value);
    IReporterOverlay verifyStreet(String value);

    IReporterOverlay verifyStreetAddress2(String value);

    IReporterOverlay verifyCity(String value);
    IReporterOverlay verifyDepartment(String value);
    IReporterOverlay verifyOrganization(String value);
    IReporterOverlay verifyPhoneNumber(String value);

    IReporterOverlay verifyFaxNumber(String value);

    IReporterOverlay verifyEmailAddress(String value);

    IReporterOverlay verifyPrimaryReporterState(boolean expectedState);
    IReporterOverlay verifyQualification(String value);
    IReporterOverlay verifyPostalCode(String value);
    IReporterOverlay verifyCountryWarningMessage(String field);
    IReporterOverlay fillMiddleName(ReportersComponentModel reportersComponentModel);
    IReporterOverlay fillTitle(ReportersComponentModel reportersComponentModel);
    IReporterOverlay fillQualificationDetail(ReportersComponentModel reportersComponentModel);
    IReporterOverlay verifyTranslationOnDisplayed(boolean isDisplayed);
    IReporterOverlay verifyTranslationOffDisplayed(boolean isDisplayed);
    IReporterOverlay clickOnTranslationOn();
    IReporterOverlay clickOnTranslationOff();
    IReporterOverlay verifyDepartmentOnTranslation(boolean isDisplayed);
    IReporterOverlay verifyFirstNameOnTranslation(boolean isDisplayed);
    IReporterOverlay verifyLastNameOnTranslation(boolean isDisplayed);
    IReporterOverlay verifyMiddleNameOnTranslation(boolean isDisplayed);
    IReporterOverlay verifyOrganizationOnTranslation(boolean isDisplayed);
    IReporterOverlay verifyCityOnTranslation(boolean isDisplayed);
    IReporterOverlay verifyCountryOnTranslation(boolean isDisplayed);
    IReporterOverlay verifyStreetAddressOnTranslation(boolean isDisplayed);
    IReporterOverlay verifyStreetAddress2OnTranslation(boolean isDisplayed);
    IReporterOverlay verifyOtherContactOnTranslation(boolean isDisplayed);
    IReporterOverlay verifyCityTranslationValue(String value);
    IReporterOverlay verifyCountryTranslationValue(String value);
    IReporterOverlay verifyStreetAddressTranslationValue(String value);
    IReporterOverlay verifyStreetAddress2TranslationValue(String value);
    IReporterOverlay verifyOrganizationTranslationValue(String value);
    IReporterOverlay verifyMiddleNameTranslationValue(String value);
    IReporterOverlay verifyFirstNameTranslationValue(String value);
    IReporterOverlay verifyLastNameTranslationValue(String value);
    IReporterOverlay verifyDepartmentTranslationValue(String value);
    IReporterOverlay verifyOtherContactOnTranslationValue(String value);
}
