package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.sobjectfields.PatientFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Selenide.actions;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.JavaScriptFunction.waitForPageLoadNew;
import static utils.TimeUtils.waitABit;


public class IntermediaryReportersFullViewEdit implements IIntermediaryReportersFullViewEdit {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);


    @Override
    public IIntermediaryReportersFullViewEdit clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        JavaScriptFunction.waitForHTML(); waitABit();
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyFieldValue(String field, String value) {
        Assert.assertEquals(fullViewEditComponent.getFormattedTextAreaText(field),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }


    @Override
    public IIntermediaryReportersFullViewEdit setPartyName(String value) {
        fullViewEditComponent.setValueToTextAreaField(UIStrings.PARTY_NAME,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setFirstName(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.FIRST_NAME,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setMiddleName(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.MIDDLE_NAME,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setLastName(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.LAST_NAME,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setOrganization(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.ORGANIZATION,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setDepartment(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.DEPARTMENT,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setStreetAddress(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.STREET_ADDRESS,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setCity(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.CITY,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setStateText(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.STATE_TEXT,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setPostalCode(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.POSTAL_CODE,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setOccupation(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.OCCUPATION,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

   @Override
    public IIntermediaryReportersFullViewEdit setPhoneNumber(String value) {
       fullViewEditComponent.setValueToInputField(UIStrings.PHONE_NUMBER,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setFaxNumber(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.FAX_NUMBER,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setIntermediaryReporterComments(String value) {
        fullViewEditComponent.setValueToTextAreaField(UIStrings.INTERMEDIARY_REPORTER_COMMENTS,value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }


    @Override
    public IIntermediaryReportersFullViewEdit selectCountryName(String countryName) {
        fullViewEditComponent.fillAndSelectInputField(UIStrings.COUNTRY_NAME, countryName);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit selectStateName(String stateName) {
        fullViewEditComponent.fillAndSelectInputField(UIStrings.STATE_NAME, stateName);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit selectRegionName(String regionName) {
        fullViewEditComponent.fillAndSelectInputField(UIStrings.REGION_NAME, regionName);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }


    @Override
    public IIntermediaryReportersFullViewEdit setTitle(String titleNAme) {
        fullViewEditComponent.setValueToComboBoxField(UIStrings.TITLE, titleNAme);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit setEmail(String emailID) {
        fullViewEditComponent.setValueToInputField(PatientFields.EMAIL_ADDRESS, emailID);
                actions().sendKeys(Keys.TAB);;
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyTitleIsVisible() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.TITLE));
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyStateNameIsVisible() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.STATE_NAME));
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyCountryNameIsVisible() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.COUNTRY_NAME));
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyRegionNameIsVisible() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.REGION_NAME));
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyCaseVersionIsDisabled() {
        Assert.assertFalse(fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_A_C.CASE_VERSION__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel()));
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyPartyNameFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getTextFieldTextMaxLength(UIStrings.PARTY_NAME),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyFirstNameFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.FIRST_NAME),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyMiddleNameFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.MIDDLE_NAME),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyLastNameFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.LAST_NAME),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyOrganizationFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.ORGANIZATION),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyDepartmentFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.DEPARTMENT),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyStreetAddressFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.STREET_ADDRESS),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyCityFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.CITY),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyStateTextFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.STATE_TEXT),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyPostalCodeFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.POSTAL_CODE),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyOccupationFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.OCCUPATION),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyEmailAddressFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.EMAIL_ADDRESS),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyPhoneNumberFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.PHONE_NUMBER),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyFaxNumberFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.FAX_NUMBER),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit verifyIntermediaryReporterCommentsFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getTextFieldTextMaxLength(UIStrings.INTERMEDIARY_REPORTER_COMMENTS),value);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit selectIntermediaryReporterParty(String intermediaryReporterParty) {
        fullViewEditComponent.fillAndSelectInputField(UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_REPORTER_PARTY__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel(), intermediaryReporterParty);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit selectIntermediarySourceParty(String intermediarySourceParty) {
        fullViewEditComponent.fillAndSelectInputField(UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_SOURCE_PARTY__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel(), intermediarySourceParty);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit selectReportToIntermediary(Boolean isSelected) {
        fullViewEditComponent.setValueToCheckboxField(UiSheetLabelsFromSnowflake_M_Z.REPORT_TO_INTERMEDIARY__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel(), isSelected);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public IIntermediaryReportersFullViewEdit selectReportToIntermediarySource(Boolean isSelected) {
        fullViewEditComponent.setValueToCheckboxField(UiSheetLabelsFromSnowflake_M_Z.REPORT_TO_INTERMEDIARY_SOURCE__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel(), isSelected);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public ICaseDetails clickSaveOnNewForm() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public IIntermediaryReportersFullViewEdit clickSaveOnEditForm() {
        waitForPageLoadNew();
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }
    @Override
    public ICaseDetails clickOkOnEditConfirmationPopUp() {
        fullViewEditComponent.clickButton(UIStrings.OK);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
}
