package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import helpers.DateHelper;
import utils.LocalizationUtils;

import java.time.LocalDateTime;

import static data.enums.caseintake.EventEncodingTerms.HEPATIC_NECROSIS;

public class ELEM157999_Impl implements Feature {

    final String emailIDIncorrect = "abc---@gmail.com";
    final String emailDVC = "\"Email ID\" is not formatted correctly.";
    final String emailID = "test@gmail.com";
    final String country = "United States";
    final String region = "World";
    final String state = "Alabama";
    final String partyName = "Test";
    final String firstName = "FName";
    final String lastName = "LName";
    final String middleName = "Mname";
    final String orginazation = "Iqvia";
    final String department = "QA";
    final String street = "street1";
    final String city = "city1";
    final String statetext = "state";
    final String occupation = "engg";
    final String postalCode = "111111";
    final String phoneNumber = "99999999";
    final String faxNumber = "88888";
    final String interComment = "testing";
    final String title = "Mr";

    final String updatedEmailID = "test1@gmail.com";
    final String updatedCountry = "Canada";
    final String updatedRegion = "North America";
    final String updatedState = "Alberta";
    final String updatedPartyName = "party1";
    final String updatedFirstName = "FN";
    final String updatedLastName = "Last";
    final String updatedMiddleName = "Mid";
    final String updatedOrginazation = "Foresight";
    final String updatedDepartment = "Mgr";
    final String updatedStreet = "str";
    final String updatedCity = "BLR";
    final String updatedStatetext = "BH";
    final String updatedOccupation = "Helper";
    final String updatedPostalCode = "111222";
    final String updatedPhoneNumber = "99999111";
    final String updatedFaxNumber = "7777";
    final String updatedInterComment = "testing1";
    final String updatedTitle = "Ms";

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewIntermediaryReporters()
                .verifyTitleIsVisible()
                .verifyStateNameIsVisible()
                .verifyCountryNameIsVisible()
                .verifyRegionNameIsVisible()
                .verifyPartyNameFieldMaxLength("2000")
                .verifyFirstNameFieldMaxLength("60")
                .verifyMiddleNameFieldMaxLength("60")
                .verifyLastNameFieldMaxLength("60")
                .verifyOrganizationFieldMaxLength("60")
                .verifyDepartmentFieldMaxLength("100")
                .verifyStreetAddressFieldMaxLength("100")
                .verifyCityFieldMaxLength("100")
                .verifyStateTextFieldMaxLength("100")
                .verifyPostalCodeFieldMaxLength("15")
                .verifyOccupationFieldMaxLength("100")
                .verifyEmailAddressFieldMaxLength("80")
                .verifyPhoneNumberFieldMaxLength("40")
                .verifyFaxNumberFieldMaxLength("40")
                .verifyIntermediaryReporterCommentsFieldMaxLength("2000")
                .setTitle(title)
                .selectCountryName(country)
                .selectRegionName(region)
                .selectStateName(state)
                .setEmail(emailID)
                .setPartyName(partyName)
                .setFirstName(firstName)
                .setMiddleName(middleName)
                .setLastName(lastName)
                .setOrganization(orginazation)
                .setDepartment(department)
                .setStreetAddress(street)
                .setCity(city)
                .setStateText(statetext)
                .setPostalCode(postalCode)
                .setOccupation(occupation)
                .setPhoneNumber(phoneNumber)
                .setFaxNumber(faxNumber)
                .setIntermediaryReporterComments(interComment)
                .setEmail(emailIDIncorrect);

        UnifiedPageFactory.getCaseProcessingComponents().verifyDVC(
                UIStrings.EMAIL_ADDRESS,
                "warnings",
                emailDVC);
        UnifiedPageFactory.getIntermediaryReportersFullViewEdit()
                .setEmail(emailID)
                .clickSaveOnNewForm()
                .clickOnIntermediaryReporterInGridByIntermediaryReporterParty("");

         UnifiedPageFactory.getIntermediaryReportersFullViewEdit()
                .verifyFieldValue(UIStrings.COUNTRY_NAME,country)
                .verifyFieldValue(UIStrings.TITLE,title)
                .verifyFieldValue(UIStrings.REGION_NAME,region)
                .verifyFieldValue(UIStrings.STATE_NAME,state)
                .verifyFieldValue(UIStrings.PARTY_NAME,partyName)
                .verifyFieldValue(UIStrings.FIRST_NAME,firstName)
                .verifyFieldValue(UIStrings.MIDDLE_NAME,middleName)
                .verifyFieldValue(UIStrings.LAST_NAME,lastName)
                .verifyFieldValue(UIStrings.ORGANIZATION,orginazation)
                .verifyFieldValue(UIStrings.DEPARTMENT,department)
                .verifyFieldValue(UIStrings.STREET_ADDRESS,street)
                .verifyFieldValue(UIStrings.CITY,city)
                .verifyFieldValue(UIStrings.STATE_TEXT,statetext)
                .verifyFieldValue(UIStrings.POSTAL_CODE,postalCode)
                .verifyFieldValue(UIStrings.OCCUPATION,occupation)
                .verifyFieldValue(UIStrings.PHONE_NUMBER,phoneNumber)
                .verifyFieldValue(UIStrings.FAX_NUMBER,faxNumber)
                .verifyFieldValue(UIStrings.INTERMEDIARY_REPORTER_COMMENTS,interComment)
                .clickOnEditButtonFullView()
                .setTitle(updatedTitle)
                .selectCountryName(updatedCountry)
                .selectRegionName(updatedRegion)
                .selectStateName(updatedState)
                .setEmail(updatedEmailID)
                .setPartyName(updatedPartyName)
                .setFirstName(updatedFirstName)
                .setMiddleName(updatedMiddleName)
                .setLastName(updatedLastName)
                .setOrganization(updatedOrginazation)
                .setDepartment(updatedDepartment)
                .setStreetAddress(updatedStreet)
                .setCity(updatedCity)
                .setStateText(updatedStatetext)
                .setPostalCode(updatedPostalCode)
                .setOccupation(updatedOccupation)
                .setPhoneNumber(updatedPhoneNumber)
                .setFaxNumber(updatedFaxNumber)
                .setIntermediaryReporterComments(updatedInterComment)
                .clickSaveOnEditForm()
                .verifyFieldValue(UIStrings.COUNTRY_NAME,updatedCountry)
                .verifyFieldValue(UIStrings.TITLE,updatedTitle)
                .verifyFieldValue(UIStrings.REGION_NAME,updatedRegion)
                .verifyFieldValue(UIStrings.STATE_NAME,updatedState)
                .verifyFieldValue(UIStrings.PARTY_NAME,updatedPartyName)
                .verifyFieldValue(UIStrings.FIRST_NAME,updatedFirstName)
                .verifyFieldValue(UIStrings.MIDDLE_NAME,updatedMiddleName)
                .verifyFieldValue(UIStrings.LAST_NAME,updatedLastName)
                .verifyFieldValue(UIStrings.ORGANIZATION,updatedOrginazation)
                .verifyFieldValue(UIStrings.DEPARTMENT,updatedDepartment)
                .verifyFieldValue(UIStrings.STREET_ADDRESS,updatedStreet)
                .verifyFieldValue(UIStrings.CITY,updatedCity)
                .verifyFieldValue(UIStrings.STATE_TEXT,updatedStatetext)
                .verifyFieldValue(UIStrings.POSTAL_CODE,updatedPostalCode)
                .verifyFieldValue(UIStrings.OCCUPATION,updatedOccupation)
                .verifyFieldValue(UIStrings.PHONE_NUMBER,updatedPhoneNumber)
                .verifyFieldValue(UIStrings.FAX_NUMBER,updatedFaxNumber)
                .verifyFieldValue(UIStrings.INTERMEDIARY_REPORTER_COMMENTS,updatedInterComment)
                .clickOnEditButtonFullView()
                .setTitle("--None--")
                .setPartyName("")
                .setOrganization("")
                .setDepartment("")
                .setStreetAddress("")
                .clickSaveOnEditForm()
                .verifyFieldValue(UIStrings.PARTY_NAME,null)
                .verifyFieldValue(UIStrings.ORGANIZATION,null)
                .verifyFieldValue(UIStrings.DEPARTMENT,null)
                .verifyFieldValue(UIStrings.STREET_ADDRESS,null)
                .verifyFieldValue(UIStrings.TITLE,null);
    }
}
