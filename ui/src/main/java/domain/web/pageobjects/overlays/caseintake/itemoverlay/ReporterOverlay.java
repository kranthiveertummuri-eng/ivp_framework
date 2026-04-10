package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.picklists.CountrySnowflake;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.overlays.caseintake.ICPOverlayTemplate;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import data.models.caseintake.ReportersComponentModel;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.Select;
import utils.*;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static data.enums.caseintake.Elements.COMBOBOX;
import static data.enums.caseintake.Elements.INPUT;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class ReporterOverlay implements IReporterOverlay {

    private final SelenideElement parent = $$("h1").find(Condition.or("parent", Condition.exactText(LocalizationUtils.translate("New Reporter")), Condition.exactText(LocalizationUtils.translate("Edit Reporter")))).closest(".modal-container");
    private final ICPOverlayTemplate reporterOverlay = CaseIntakePageFactory.getIntakePageOverlay(parent);
    private final String fieldFormat = ".//div/*[text()='%s']/..//lightning-formatted-text";
    private SelenideElement cancelButton = parent.$$("button").find(attribute("title",CANCEL.getName())),
            reporterParent = $x("//div[@class='wsTabset oneConsoleTabset navexConsoleTabset' or @class='modal-body scrollable slds-modal__content slds-p-around--medium']"),
            saveButton = parent.$$("button").find(Condition.attribute("title", SAVE.getName())),
            saveOnEditPage = reporterParent.$$("button").find(Condition.exactText(SAVE.getName())),
            primaryReporter = parent.$x(".//input[contains(@name,'Primary_Reporter')]"),
            countryInput = parent.$x(".//label[text()='" + LocalizationUtils.translate(UIStrings.COUNTRY)+ "']").parent().$x(".//input"),
            qualificationInput = parent.$x(".//button[contains(@name, 'Qualification_v1__c')]"),
            countryNFDropdown = parent.$x(".//input[contains(@name, 'Country_NF__c')]"),
            qualificationNFDropdown = parent.$x(".//input[contains(@name, 'Qualification_NF__c')]"),
            phoneNumberNFDropdown = parent.$$x("(.//span[text() = 'Phone Number (NullFlavor)']/../..//select)").find(visible),
            firstName = parent.$$x(".//input[@type='text' and contains(@name,'First_Name')]").find(visible),
            firstNameTranslationEntry = reporterParent.$$x(".//label[text()='First Name']/..//input[@type='text' and contains(@name,'First_Name')]").find(visible),
            lastNameTranslationEntry = reporterParent.$$x(".//label[text()='Last Name']/..//input[@type='text' and contains(@name,'Last_Name')]").find(visible),
            middleNameTranslationEntry = reporterParent.$$x(".//label[text()='Middle Name']/..//input[@type='text' and contains(@name,'Middle_Name')]").find(visible),
            departmentTranslationEntry = reporterParent.$$x(".//label[text()='Department']/..//input[@type='text' and contains(@name,'Department_EN__c')]").find(visible),
            organizationTranslationEntry = reporterParent.$$x(".//label[text()='Organization / Institution']/..//input[@type='text' and contains(@name,'Organization_EN__c')]").find(visible),
            addReporterButton = parent.$x(".//button[@title = 'Move selection to Chosen']"),
            lastName = parent.$$x(".//input[@type='text' and contains(@name,'Last_Name')]").find(visible),
            middleName = parent.$$x(".//input[@type='text' and contains(@name,'Middle_Name')]").find(visible),
            title = parent.$$x(".//span[text()='" + UiSheetLabelsFromSnowflake_M_Z.TITLE_SALUTATION__REPORTER__NA.getLocalizedLabel() + "']//ancestor::div//select").find(visible),
            qualificationDetail = parent.$$x(".//button[contains(@name, 'Qualification_Detail_v1__c')]").find(visible),
            reporterSourceOtherFld = parent.$x(".//input[contains(@name, 'Reporter_Source_Other_EN__c')]"),
            correspondenceContactDropdown = parent.$x(".//button[contains(@name, 'Correspondence_Contact__c')]"),
            phoneNumberField = parent.$$x(".//span[text() = '" + LocalizationUtils.translate("Phone Number") + "']/..//input[contains(@name, '__Phone_Number__c')]").find(visible),
            titleSalutation = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_M_Z.TITLE_SALUTATION__REPORTER__NA.getLocalizedLabel())),
            countryField = reporterParent.$x(".//div/label[text()='" + LocalizationUtils.translate(UIStrings.COUNTRY) + "']/..//lightning-formatted-text"),
            countyField = reporterParent.$x(String.format(fieldFormat, LocalizationUtils.translate(UIStrings.COUNTY))),
            stateOrProvince1 = reporterParent.$x(".//div/label[text()='" + UiSheetLabelsFromSnowflake_M_Z.STATE_OR_PROVINCE__REPORTER__NA.getLocalizedLabel() + "']/..//lightning-formatted-text"),
            stateOrProvince2 = reporterParent.$x(".//div/span[text()='" + UiSheetLabelsFromSnowflake_M_Z.STATE_OR_PROVINCE_OTHER__REPORTER__NA.getLocalizedLabel() + "']/..//lightning-formatted-text"),
            city = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_A_C.CITY__REPORTER__NA.getLocalizedLabel())),
            postalCode = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_M_Z.POSTAL_CODE__REPORTER__NA.getLocalizedLabel())),
            firstNameValue = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__REPORTER__NA.getLocalizedLabel())),
            middleNameValue = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_M_Z.MIDDLE_NAME__REPORTER__NA.getLocalizedLabel())),
            lastNameValue = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_D_L.LAST_NAME__REPORTER__NA.getLocalizedLabel())),
            department = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_D_L.DEPARTMENT__REPORTER__NA.getLocalizedLabel())),
            organization = reporterParent.$x(" .//span[text()='" + UiSheetLabelsFromSnowflake_M_Z.ORGANIZATION_INSTITUTION__REPORTER__NA.getLocalizedLabel() + "']/..//lightning-formatted-text"),
            phoneNumber = reporterParent.$x(" .//span[text()='" + UiSheetLabelsFromSnowflake_M_Z.PHONE_NUMBER__REPORTER__NA.getLocalizedLabel() + "']/..//lightning-formatted-phone"),
            primaryReporter_checkBox = reporterParent.$x(" .//span[text()='" + UiSheetLabelsFromSnowflake_M_Z.PRIMARY_REPORTER__REPORTER__NA.getLocalizedLabel() + "']/..//lightning-input//input"),
            street = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_M_Z.STREET_ADDRESS__REPORTER__NA.getLocalizedLabel())),
            streetAddress2 = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_M_Z.STREET_ADDRESS_2__REPORTER__NA.getLocalizedLabel())),
            qualification = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_M_Z.QUALIFICATION__REPORTER__NA.getLocalizedLabel())),
            faxNumber = reporterParent.$x(String.format(fieldFormat, UiSheetLabelsFromSnowflake_D_L.FAX_NUMBER__REPORTER__NA.getLocalizedLabel())),
            emailAddress = reporterParent.$x(".//div[contains(@class, 'customShow')][.//*[text()='" + UiSheetLabelsFromSnowflake_D_L.EMAIL_ADDRESS__REPORTER__NA.getLocalizedLabel() + "']]//lightning-formatted-text"),
            firstNameTranslation = $x("//div/*[text()='First Name']"),
            middleNameTranslation = $x("//div/*[text()='Middle Name']"),
            lastNameTranslation = $x("//div/*[text()='Last Name']"),
            departmentTranslation = $x("//div/*[text()='Department']"),
            organizationTranslation = $x("//div/*[text()='Organization / Institution']"),
            streetAddressTranslation = $x("//div/*[text()='Street Address']"),
            streetAddress2Translation = $x("//div/*[text()='Street Address 2']"),
            cityTranslation = $x("//div/*[text()='City']"),
            countryTranslation = $x("//div/*[text()='County']"),
            otherContactTranslation = $x("//div/*[text()='Other Contact Report Source']"),
            firstNameTranslationValue = reporterParent.$x(String.format(fieldFormat, "First Name")),
            middleNameTranslationValue = reporterParent.$x(String.format(fieldFormat, "Middle Name")),
            lastNameTranslationValue = reporterParent.$x(String.format(fieldFormat, "Last Name")),
            departmentTranslationValue = reporterParent.$x(String.format(fieldFormat, "Department")),
            organizationTranslationValue = reporterParent.$x(String.format(fieldFormat, "Organization / Institution")),
            streetAddressTranslationValue = reporterParent.$x(String.format(fieldFormat, "Street Address")),
            streetAddress2TranslationValue = reporterParent.$x(String.format(fieldFormat, "Street Address 2")),
            cityTranslationValue = reporterParent.$x(String.format(fieldFormat, "City")),
            countryTranslationValue = reporterParent.$x(String.format(fieldFormat, "County")),
            otherContactTranslationValue = reporterParent.$x(String.format(fieldFormat, "Other Contact Report Source")),
            translationOn = reporterParent.$$x(".//button//span[text()='" + LocalizationUtils.translate("translation on") + "'][1]").last(),
            translationOff = reporterParent.$$x(".//span[text()='" + LocalizationUtils.translate("translation off") + "']").last();

    @Override
    public IReporterOverlay checkPrimaryReporter(ReportersComponentModel reportersComponentModel) {
        if (reportersComponentModel.getPrimaryReporter())
            primaryReporter.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillCountry(CountrySnowflake country) {
        countryInput.setValue(country.getLabelLocalized());
        SeleniumUtils.selectFirstItemFromDropDown();
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillPhoneNumber(String phoneNumber) {
        phoneNumberField.setValue(phoneNumber);
        return this;
    }

    @Override
    public IReporterOverlay verifyTitleSalutation(String field) {
        titleSalutation.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(field));
        return CaseIntakePageFactory.getReportOverlay();
    }
    @Override
    public IReporterOverlay verifyCountry(String country) {
        countryField.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(country));
        return this;
    }
    @Override
    public IReporterOverlay verifyCounty(String country) {
        countyField.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(country));
        return this;
    }

    @Override
    public IReporterOverlay verifyStateOrProvince1(String country) {
        stateOrProvince1.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(country));
        return this;
    }

    @Override
    public IReporterOverlay verifyStateOrProvince2(String country) {
        stateOrProvince2.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(country));
        return this;
    }

    @Override
    public IReporterOverlay verifyFirstName(final String value) {
        firstNameValue.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyMiddleName(final String value) {
        middleNameValue.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyLastName(final String value) {
        lastNameValue.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyStreet(final String value) {
        street.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyStreetAddress2(final String value) {
        streetAddress2.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyCity(final String value) {
        city.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyDepartment(final String value) {
        department.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyOrganization(String value) {
        organization.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyPhoneNumber(String value) {
        phoneNumber.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }
    @Override
    public IReporterOverlay verifyFaxNumber(String value) {
        faxNumber.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }
    @Override
    public IReporterOverlay verifyEmailAddress(String value) {
        emailAddress.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyPrimaryReporterState(boolean expectedState) {
        if (expectedState)
            primaryReporter_checkBox.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(selected);
        else
            primaryReporter_checkBox.shouldBe(visible, Duration.ofSeconds(30)).shouldNotBe(selected);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyQualification(final String value) {
        qualification.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyPostalCode(final String value) {
        postalCode.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyCountryWarningMessage(String field) {
        String errorLocator = String.format(".//*[text() = '%s']/ancestor::div[contains(@class, 'warnings')]//li[text()]", field);
        reporterParent.$x(errorLocator).shouldNot(visible);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillQualification(String qualification) {
        qualificationInput.shouldBe(enabled).execute(jsClick());
        $x(String.format("//span[text()= '%s']", qualification)).shouldBe(visible, TimeUtils.TIMEOUT_L).execute(jsClick());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay setCountryNFValue(String dropdownValue) {
        countryNFDropdown.execute(jsClick());
        SelenideElement countryNFNoneValue = parent.$x(".//label[text() = 'Country NF']/..//span[@title = '" + dropdownValue + "']");
        countryNFNoneValue.shouldBe(visible).execute(jsClick());
        return this;
    }

    @Override
    public IReporterOverlay setQualificationNoneValue(String dropdownValue) {
        qualificationNFDropdown.execute(jsClick());
        SelenideElement qualificationNFNoneValue = parent.$x(".//label[text() = 'Qualification NF']/..//span[@title = '" + dropdownValue + "']");
        qualificationNFNoneValue.shouldBe(visible).execute(jsClick());
        return this;
    }

    @Override
    public IReporterOverlay setPhoneNumberNoneValue(String dropdownValue) {
        phoneNumberNFDropdown.selectOption(dropdownValue);
        return this;
    }

    @Override
    public IReporterOverlay setReportSectionValue(String reportSectionValue) {
        SelenideElement reportValue = parent.$x(".//div[text() = 'Report Source']/..//span[text() = '" + reportSectionValue + "']");
        reportValue.scrollIntoView(true).execute(jsClick());
        addReporterButton.execute(jsClick());
        return this;
    }

    @Override
    public IReporterOverlay setContactCorrespondenceValue(String contactCorrespondence) {
        correspondenceContactDropdown.shouldBe(visible).execute(jsClick());
        Selenide.sleep(1000);
        SelenideElement correspondenceContactValue = parent.$x(".//label[text() = 'Contact for Correspondence']/..//*[text() = '" + contactCorrespondence + "']/../..");
        correspondenceContactValue.execute(jsClick());
        return this;
    }

    @Override
    public IReporterOverlay isContactCorrespondenceChosen(String contactCorrespondence) {
        correspondenceContactDropdown.execute(jsClick());
        SelenideElement choseValue = parent.$x(".//label[text() = 'Contact for Correspondence']/..//span[text() = '" + contactCorrespondence + "']/../preceding-sibling::span/lightning-icon");
        choseValue.shouldBe(exist);
        actions().sendKeys(Keys.ESCAPE).perform();
        sleep(500);
        return this;
    }

    @Override
    public IReporterOverlay fillReporterSourceOther(String value) {
        reporterSourceOtherFld.setValue(value);
        return this;
    }


    @Override
    public IReporterOverlay fillFirstName(ReportersComponentModel reportersComponentModel) {
        firstName.setValue(reportersComponentModel.getFirstName());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillFirstNameTranslation(ReportersComponentModel reportersComponentModel) {
        firstNameTranslationEntry.should(visible, TimeUtils.TIMEOUT_L).setValue(reportersComponentModel.getFirstName());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillLastNameTranslation(ReportersComponentModel reportersComponentModel) {
        lastNameTranslationEntry.should(visible, TimeUtils.TIMEOUT_L).setValue(reportersComponentModel.getLastName());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillMiddleNameTranslation(ReportersComponentModel reportersComponentModel) {
        middleNameTranslationEntry.should(visible, TimeUtils.TIMEOUT_L).setValue(reportersComponentModel.getMiddleName());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillDepartmentTranslation(ReportersComponentModel reportersComponentModel) {
        departmentTranslationEntry.should(visible, TimeUtils.TIMEOUT_L).setValue(reportersComponentModel.getDepartment());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillOrganizationTranslation(ReportersComponentModel reportersComponentModel) {
        organizationTranslationEntry.should(visible, TimeUtils.TIMEOUT_L).setValue(reportersComponentModel.getOrganisation());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillLastName(ReportersComponentModel reportersComponentModel) {
        lastName.setValue(reportersComponentModel.getLastName());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay countryOfIncidenceIsEqualTo(CountrySnowflake country) {
        countryInput.setValue(country.getLabelLocalized());
        SeleniumUtils.selectFirstItemFromDropDown();
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyInputFieldsDisabled() {
        EnumUtil.getEnumString(ReporterOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> reporterOverlay.verifyInputFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyInputFieldsEnabled() {
        EnumUtil.getEnumString(ReporterOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> reporterOverlay.verifyInputFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyComboboxFieldsDisabled() {
        EnumUtil.getEnumString(ReporterOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> reporterOverlay.verifyComboboxFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyAllFieldsDisabled() {
        verifyInputFieldsDisabled();
        verifyComboboxFieldsDisabled();
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyAllFieldsEnabled() {
        verifyInputFieldsEnabled();
        verifyComboboxFieldsEnabled();
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyComboboxFieldsEnabled() {
        EnumUtil.getEnumString(ReporterOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> reporterOverlay.verifyComboboxFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IIntakeItemRecordPage save() {
        saveButton.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage saveOnEditPage() {
        saveOnEditPage.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IReporterOverlay verifyPopupDisplayed() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getReportOverlay();
    }

    private IReporterOverlay switchToogleButton(ReporterOverlayFields label) {
        SelenideElement element = parent.$x(".//*[text()='" + label.getName() + "']/ancestor::div[@role = 'combobox' or @class = 'customShow']//span[@class = 'slds-checkbox_faux_container']");
        element.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillMiddleName(ReportersComponentModel reportersComponentModel) {
        middleName.setValue(reportersComponentModel.getMiddleName());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay fillTitle(ReportersComponentModel reportersComponentModel) {
        Select titleDropdown = new Select(title);
        titleDropdown.selectByVisibleText(reportersComponentModel.getTitle());
        return CaseIntakePageFactory.getReportOverlay();
    }

    public IReporterOverlay fillQualificationDetail(ReportersComponentModel reportersComponentModel) {
        qualificationDetail.shouldBe(enabled).execute(jsClick());
        $x(String.format("//span[text()= '%s']", reportersComponentModel.getQualificationDetail())).shouldBe(visible, TimeUtils.TIMEOUT_L).execute(jsClick());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyTranslationOnDisplayed(boolean isDisplayed) {
        waitForHTML();
        verifyElementDisplayed(translationOn, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyTranslationOffDisplayed(boolean isDisplayed) {
        waitForHTML();
        Selenide.sleep(10000);
        verifyElementDisplayed(translationOff, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay clickOnTranslationOn() {
        translationOn.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay clickOnTranslationOff() {
        waitForHTML();
        translationOff.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyDepartmentOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(departmentTranslation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyFirstNameOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(firstNameTranslation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyLastNameOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(lastNameTranslation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyMiddleNameOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(middleNameTranslation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyOrganizationOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(organizationTranslation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyCityOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(cityTranslation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyCountryOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(countryTranslation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyStreetAddressOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(streetAddressTranslation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyStreetAddress2OnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(streetAddress2Translation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyCityTranslationValue(final String value) {
        cityTranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyCountryTranslationValue(String value) {
        countryTranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyStreetAddressTranslationValue(String value) {
        streetAddressTranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyStreetAddress2TranslationValue(String value) {
        streetAddress2TranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyMiddleNameTranslationValue(String value) {
        middleNameTranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyFirstNameTranslationValue(String value) {
        firstNameTranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyLastNameTranslationValue(String value) {
        lastNameTranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyDepartmentTranslationValue(String value) {
        departmentTranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyOrganizationTranslationValue(String value) {
        organizationTranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyOtherContactOnTranslationValue(String value) {
        otherContactTranslationValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(value(value));
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay verifyOtherContactOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(otherContactTranslation, isDisplayed);
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Getter
    @AllArgsConstructor
    public enum ReporterOverlayFields {
        TITLE_SALUTATION(INPUT.getName(), "Title / Salutation"),
        FIRST_NAME(INPUT.getName(), "First Name"),
        MIDDLE_NAME(INPUT.getName(), "Middle Name"),
        LAST_NAME(INPUT.getName(), "Last Name"),
        ORGANISATION_INSTITUTION(INPUT.getName(), "Organization / Institution"),
        DEPARTAMENT(INPUT.getName(), "Department"),
        STREET_ADDRESS(INPUT.getName(), "Street Address"),
        CITY(INPUT.getName(), "City"),
        POSTAL_CODE(INPUT.getName(), "Postal Code"),
        COUNTRY(INPUT.getName(), "Country"),
        STATE_OF_PROVINCE(INPUT.getName(), "State or Province"),
        QUALIFICATION(INPUT.getName(), "Qualification"),
        QUALIFICATION_DETAIL(INPUT.getName(), "Qualification Detail"),
        PHONE_NUMBER(INPUT.getName(), "Phone Number"),
        FAX_MODEM(INPUT.getName(), "Fax Number"),
        EMAIL_ADDRESS(INPUT.getName(), "Email Address"),
        PROTECT_CONFIDENTIALITY(INPUT.getName(), "Protect Confidentiality"),
        REPORT_SENT_TO_HA_BY_REPORTER(INPUT.getName(), "Report sent to HA by Reporter"),
        CONTACT_FOR_CORESPONDENCE(COMBOBOX.getName(), "Contact for Correspondence"),
        HEALTH_CARE_PROFESSIONAL(COMBOBOX.getName(), "Health Care Professional");

        public final String key;
        public final String name;
    }
}
