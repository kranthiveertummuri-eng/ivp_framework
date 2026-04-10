package domain.web.page_objects_unified.pages;

public interface IReporterFullView {
    IReporterFullView clickEditButton();

    IReporterFullView verifyDVConCaseErrorWarningSection();

    IReporterFullView primaryReporterDVCWarning(String WarningOrError);

    IReporterFullView clickOnSaveButtonFullView();

    IReporterFullView checkPrimaryReporterCB();

    IReporterFullView checkContactforCorrespondenceText(String contactforcorrespondencetext);

    IReporterFullView checkTitleSaluationText(String titlesaluationtext);

    IReporterFullView checkTitleSaluationNFText(String nfValue);

    IReporterFullView checkFirstNameText(String firstnametext);

    IReporterFullView checkFirstNameNFText(String nfValue);

    IReporterFullView checkMiddleNameText(String middlenametext);

    IReporterFullView checkMiddleNameNFText(String nfValue);

    IReporterFullView checkLastNameText(String lastnametext);

    IReporterFullView checkLastNameNFText(String nfValue);

    IReporterFullView checkOrganizationText(String organizationtext);

    IReporterFullView checkOrganizationNFText(String nfValue);

    IReporterFullView checkStreetAddressText(String streetaddresstext);

    IReporterFullView checkStreetAddressNFText(String nfValue);

    IReporterFullView checkDepartmentText(String departmenttext);

    IReporterFullView checkDepartmentNFText(String nfValue);

    IReporterFullView checkCityText(String cityText);

    IReporterFullView checkCityNFText(String nfValue);

    IReporterFullView checkPostalCodeText(String postalcodetext);

    IReporterFullView checkPostalCodeNFText(String nfValue);

    IReporterFullView checkCountryText(String countrytext);

    IReporterFullView checkCountryNFText(String nfValue);

    IReporterFullView checkStateProvinceText(String stateprovincetext);

    IReporterFullView checkStateProvinceNFText(String nfValue);

    IReporterFullView checkCountyText(String countytext);

    IReporterFullView checkQualificationText(String qualificationtext);

    IReporterFullView checkQualificationNFText(String nfValue);

    IReporterFullView checkQualificationDetailsText(String qualificationdetailstext);

    IReporterFullView checkHealthCareProfessionalText(String healthcareprofessionaltext);

    IReporterFullView checkPhoneNumberText(String phonenumbertext);

    IReporterFullView checkPhoneNumberNFText(String nfValue);

    IReporterFullView checkFaxNumberText(String faxnumbertext);

    IReporterFullView checkEmailAddressText(String emailaddresstext);

    IReporterFullView checkProtectConfidentialityCB();

    IReporterFullView checkReportsenttoHAbyReporterCB();

    IReporterFullView checkReportersDetails(String Firstname, String Lstname, String city);

    IReporterFullView verifyEmailAddressNullFlavor(String value);

    IReporterFullView verifyCountyNullFlavor(String value);
}
