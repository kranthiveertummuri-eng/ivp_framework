package domain.web.page_objects_unified.pages;


public interface IIntermediaryReportersFullViewEdit {
    IIntermediaryReportersFullViewEdit clickOnEditButtonFullView();

    IIntermediaryReportersFullViewEdit verifyFieldValue(String field, String value);

    IIntermediaryReportersFullViewEdit setPartyName(String value);

    IIntermediaryReportersFullViewEdit setFirstName(String value);

    IIntermediaryReportersFullViewEdit setMiddleName(String value);

    IIntermediaryReportersFullViewEdit setLastName(String value);

    IIntermediaryReportersFullViewEdit setOrganization(String value);

    IIntermediaryReportersFullViewEdit setDepartment(String value);

    IIntermediaryReportersFullViewEdit setStreetAddress(String value);

    IIntermediaryReportersFullViewEdit setCity(String value);

    IIntermediaryReportersFullViewEdit setStateText(String value);

    IIntermediaryReportersFullViewEdit setPostalCode(String value);

    IIntermediaryReportersFullViewEdit setOccupation(String value);

    IIntermediaryReportersFullViewEdit setPhoneNumber(String value);

    IIntermediaryReportersFullViewEdit setFaxNumber(String value);

    IIntermediaryReportersFullViewEdit setIntermediaryReporterComments(String value);

    IIntermediaryReportersFullViewEdit selectCountryName(String countryName);

    IIntermediaryReportersFullViewEdit selectStateName(String stateName);

    IIntermediaryReportersFullViewEdit selectRegionName(String regionName);

    IIntermediaryReportersFullViewEdit setTitle(String titleNAme);

    IIntermediaryReportersFullViewEdit setEmail(String emailID);

    IIntermediaryReportersFullViewEdit verifyTitleIsVisible();

    IIntermediaryReportersFullViewEdit verifyStateNameIsVisible();

    IIntermediaryReportersFullViewEdit verifyCountryNameIsVisible();

    IIntermediaryReportersFullViewEdit verifyRegionNameIsVisible();

    IIntermediaryReportersFullViewEdit verifyCaseVersionIsDisabled();

    IIntermediaryReportersFullViewEdit verifyPartyNameFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyFirstNameFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyMiddleNameFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyLastNameFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyOrganizationFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyDepartmentFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyStreetAddressFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyCityFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyStateTextFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyPostalCodeFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyOccupationFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyEmailAddressFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyPhoneNumberFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyFaxNumberFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit verifyIntermediaryReporterCommentsFieldMaxLength(String value);

    IIntermediaryReportersFullViewEdit selectIntermediaryReporterParty(String intermediaryReporterParty);

    IIntermediaryReportersFullViewEdit selectReportToIntermediary(Boolean isSelected);

    IIntermediaryReportersFullViewEdit selectReportToIntermediarySource(Boolean isSelected);

    IIntermediaryReportersFullViewEdit selectIntermediarySourceParty(String intermediarySourceParty);

    ICaseDetails clickSaveOnNewForm();

    abstract IIntermediaryReportersFullViewEdit clickSaveOnEditForm();

    ICaseDetails clickOkOnEditConfirmationPopUp();
}
