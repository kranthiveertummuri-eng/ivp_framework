package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.IReporterFullViewEdit;

import java.util.List;

public interface ICPReporterBrowserOverlay {

    ICPReporterBrowserOverlay clickReporterSearchTab();

    ICPReporterBrowserOverlay clickInstitutionLookUpTab();

    ICPReporterBrowserOverlay setInstitutionID(String institutionID);

    ICPReporterBrowserOverlay setOrganizationInstitution(String organizationInstitution);

    ICPReporterBrowserOverlay setDepartment(String department);

    ICPReporterBrowserOverlay setHealthCareProfessional(String healthCareProfessional);

    ICPReporterBrowserOverlay setQualification(String qualification);

    ICPReporterBrowserOverlay setQualificationDetail(String qualificationDetail);

    ICPReporterBrowserOverlay setPhoneNumber(String phoneNumber);

    ICPReporterBrowserOverlay setEmailAddress(String emailAddress);

    ICPReporterBrowserOverlay setStreetAddress(String streetAddress);

    ICPReporterBrowserOverlay setStreetAddress2(String streetAddress2);

    ICPReporterBrowserOverlay setCity(String city);

    ICPReporterBrowserOverlay setPostalCode(String postalCode);

    ICPReporterBrowserOverlay setCountry(String country);

    ICPReporterBrowserOverlay setStateOrProvince(String stateOrProvince);

    ICPReporterBrowserOverlay setCounty(String county);

    ICPReporterBrowserOverlay setFirstName(String firstName);

    ICPReporterBrowserOverlay setLastName(String county);

    ICPReporterBrowserOverlay setReporterId(String reporterId);

    ICPReporterBrowserOverlay expandInstitutionInformation();

    ICPReporterBrowserOverlay expandQualificationInformation();

    ICPReporterBrowserOverlay expandContactInformation();

    ICPReporterBrowserOverlay expandAddressInformation();

    ICPReporterBrowserOverlay expandPersonalInformation();

    ICPReporterBrowserOverlay clickSearchButton();

    ICPReporterBrowserOverlay clickClearAllButton();

    ICPReporterBrowserOverlay verifyThatSearchResultsGridIsNotEmpty();

    ICPReporterBrowserOverlay setTitle(String postalCode);

    ICPReporterBrowserOverlay verifyLabelText(String labelName);

    IReporterFullViewEdit clickSelectionButton();

    ICPReporterBrowserOverlay selectReporterRecordByFieldValue(String fieldValue);

    ICPReporterBrowserOverlay clearFieldTitle();


    ICPReporterBrowserOverlay clickOnSettingIcon();

    ICPReporterBrowserOverlay checkRemovedColumnDisappeared(String column);

    ICPReporterBrowserOverlay checkAddedColumnAppeared(String column);

    ICPReporterBrowserOverlay checkDefaultColumnNotCustomizable(String column);

    ICustomizeColumnsOverlay clickGearIcon();

    ICPReporterBrowserOverlay verifyIfTableContainsSpecifiedColumns(List<String> listOfSpecifiedColumns, boolean shouldContain);

    ICPReporterBrowserOverlay verifyResultSectionColumns(List<String> listOfExpectedColumns);
}
