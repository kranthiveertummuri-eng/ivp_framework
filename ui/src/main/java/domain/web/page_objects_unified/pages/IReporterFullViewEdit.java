package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.ICPReporterBrowserOverlay;

import java.util.List;

public interface IReporterFullViewEdit {

    IReporterFullViewEdit clickPrimaryReporterCheckBox();

    IReporterFullViewEdit clickOnEditButtonReporterGrid();

    IReporterFullViewEdit selectContactForCorrespondence(String fvecontactforcorrespondence);

    IReporterFullViewEdit clearTitleSaluation();

    IReporterFullViewEdit enterTitleSalutation(String title);

    IReporterFullViewEdit selectTitleSaluationNFValue(String nfValue);

    IReporterFullViewEdit clearFirstName();

    IReporterFullViewEdit enterFirstName(String fvefirstname);

    IReporterFullViewEdit selectFirstNameNFValue(String nfValue);

    IReporterFullViewEdit clearMiddleName();

    IReporterFullViewEdit enterMiddleName(String fvemiddlename);

    IReporterFullViewEdit selectMiddleNameNFValue(String nfValue);

    IReporterFullViewEdit clearLastName();

    IReporterFullViewEdit enterLastName(String fvelastname);

    IReporterFullViewEdit selectLastNameNFValue(String nfValue);

    IReporterFullViewEdit clearOrganization();

    IReporterFullViewEdit enterOrganization(String fveorg);

    IReporterFullViewEdit selectOrganizationNFValue(String nfValue);

    IReporterFullViewEdit verifyOrganizationNFValue();

    IReporterFullViewEdit clickOrganizationNFToggleButton(String nfValue);

    IReporterFullViewEdit clearDepartment();

    IReporterFullViewEdit enterDepartment(String fvedep);

    IReporterFullViewEdit selectDepartmentNFValue(String nfValue);

    IReporterFullViewEdit clearStreetAddress();

    IReporterFullViewEdit enterStreetAddress(String fvestreet);

    IReporterFullViewEdit enterStreetAddress2(String streetAddress2);

    IReporterFullViewEdit selectStreetAddressNFValue(String nfValue);

    IReporterFullViewEdit clearCity();

    IReporterFullViewEdit enterCity(String fvecity);

    IReporterFullViewEdit selectCityNFValue(String nfValue);

    IReporterFullViewEdit clearPostalCode();

    IReporterFullViewEdit enterPostalCode(String fvepostcode);

    IReporterFullViewEdit selectPostalCodeNFValue(String nfValue);

    IReporterFullViewEdit clearCountry();

    IReporterFullViewEdit enterCountry(String fvecountry);

    IReporterFullViewEdit selectCountryNFValue(String nfValue);

    IReporterFullViewEdit clearStateProvince();

    IReporterFullViewEdit enterStateProvince(String fvestate);

    IReporterFullViewEdit selectStateProvinceNFValue(String nfValue);

    IReporterFullViewEdit clearCounty();

    IReporterFullViewEdit enterCounty(String fvecounty);

    IReporterFullViewEdit clearQualification();

    IReporterFullViewEdit enterQualification(String fvequl);

    IReporterFullViewEdit selectQualificationNFValue(String nfValue);

    IReporterFullViewEdit clearQualificationDetail();

    IReporterFullViewEdit verifyQualificationPickListValues(List<String> qualificationDetailValues);

    IReporterFullViewEdit clearFaxNumber();

    IReporterFullViewEdit enterQualificationDetail(String fvequldetl);

    IReporterFullViewEdit enterFaxNumber(String fvefax);

    IReporterFullViewEdit enterPhoneNumber(String phNum);

    IReporterFullViewEdit selectPhoneNumberNFValue(String nfValue);

    IReporterFullViewEdit clearEmailAddress();

    IReporterFullViewEdit enterEmailAddress(String fveemail);

    IReporterFullViewEdit verifyEmailAddressWarningMessage(String warningMessage);

    IReporterFullViewEdit clickProtectConfidentiality();

    IReporterFullViewEdit clickReportsenttoHAbyReporter();

    ICPReporterBrowserOverlay clickReporterBrowserIcon();

    IReporterFullViewEdit verifyCounty(String firstname);

    IReporterFullViewEdit verifyReporterInstitutionOrganizationBrowserIcon();

    IReporterFullViewEdit verifyReporterInstitutionOrganizationBrowserIconIsNotDisplayed();

    IReporterFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue);

    ICaseDetails clickSave();

    IReporterFullViewEdit selectReportSentToHaByReporter(String reportSentToHaByReporter);

    IReporterFullViewEdit enterReporterID(String reporterId);

    IReporterFullViewEdit enterInstitutionID(String institutionId);

    IReporterFullViewEdit verifyTitleSalutation(String titleSalutation);

    IReporterFullViewEdit verifyFirstName(String firstName);

    IReporterFullViewEdit verifyLastName(String lastName);

    IReporterFullViewEdit verifyReporterID(String reporterID);

    IReporterFullViewEdit verifyStreetAddress(String streetAddress);

    IReporterFullViewEdit verifyCountry(String country);

    IReporterFullViewEdit verifyStateProvince(String stateProvince);

    IReporterFullViewEdit verifyCity(String city);

    IReporterFullViewEdit verifyQualification(String qualification);

    IReporterFullViewEdit verifyPostalCode(String postalCode);

    IReporterFullViewEdit verifyOrganization(String organization);

    IReporterFullViewEdit verifyInstitutionID(String institution);
}
