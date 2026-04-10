package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.Keys;
import data.sobjectfields.CSRReporterFields;
import data.picklists.NF_5_JP;
import domain.web.page_objects_unified.overlays.ICPReporterBrowserOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.LocalizationUtils.translate;
import static utils.TimeUtils.waitABit;

public class ReporterFullViewEdit implements IReporterFullViewEdit {
    private final SelenideElement parent = $x("//p[contains(@id, 'IVPBASE__CSR_Reporter__c')]");
    private final SelenideElement fvePrimaryReporterCB = parent.$$("label").findBy(text("Primary Reporter")).parent().$x(".//input");
    private final SelenideElement fveTitleSaluation = parent.$$("label").findBy(text("Title / Salutation")).parent().$x(".//input");
    private final SelenideElement fveFirstName = parent.$x(".//input[contains(@name, 'IVPBASE__First_Name')][@type='text'][not(ancestor::div[contains(@class,'Hide')])]");
    private final SelenideElement fveMiddleName = parent.$$("label").findBy(text("Middle Name")).parent().$x(".//input");
    private final SelenideElement fveLastName = parent.$$("label").findBy(text("Last Name")).parent().$x(".//input");
    private final SelenideElement fveOrganization = parent.$$("label").findBy(text("Organization / Institution")).parent().$x(".//input");
    private final SelenideElement fveDepartment = parent.$$("label").findBy(text("Department")).parent().$x(".//input");
    private final SelenideElement fveStreetAddress = parent.$$("label").findBy(text("Street Address")).parent().$x(".//input");
    private final SelenideElement fveCity = parent.$$("label").findBy(text("City")).parent().$x(".//input");
    private final SelenideElement fvePostalCode = parent.$$("label").findBy(text("Postal Code")).parent().$x(".//input");
    private final SelenideElement fveCountry = parent.$$("label").findBy(text("Country")).parent().$x(".//input");
    private final SelenideElement fveStateProvince = parent.$$("label").findBy(text("State or Province")).parent().$x(".//input");
    private final SelenideElement fveCounty = parent.$$("label").findBy(text("County")).parent().$x(".//input");
    private final SelenideElement fveQualification = parent.$$("label").findBy(text("Qualification")).parent().$x(".//input");
    private final SelenideElement fveQualificationDetail = parent.$$("label").findBy(text("Qualification Detail")).parent().$x(".//input");
    private final SelenideElement fveFaxNumber = parent.$$("label").findBy(text("Fax Number")).parent().$x(".//input");
    private final SelenideElement fvePhNumber = parent.$$("label").findBy(text("Phone Number")).parent().$x(".//input");
    private final SelenideElement fveEmailAddress = parent.$$("label").findBy(text("Email Address")).parent().$x(".//input");
    private final SelenideElement fveProtectConfidentiality = parent.$$("label").findBy(text(CSRReporterFields.PROTECT_CONFIDENTIALITY.getLabel())).parent().$x(".//input");
    private final SelenideElement fveReportsenttoHAbyReporter = parent.$$("label").findBy(text("Report sent to HA by Reporter")).parent().$x(".//input");
    private final SelenideElement primaryReporterCheckbox = $x("//input[contains(@name,'Primary_Reporter__c')]");
    private final SelenideElement reporterBrowserLauncherButton = parent.$x(".//button[@title='" + translate(UIStrings.REPORTER_BROWSER) + "']");
    private final SelenideElement reporterInstitutionOrganizationBrowserIcon = $x(".//button[@title='" + LocalizationUtils.translate("Reporter Institution Organization Browser Icon") + "']");
    FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(CSRReporterFields.CSR_REPORTER_SOBJECT_NAME);
    SelenideElement editReporterDetails_Btn = $x("//*[text()='" + LocalizationUtils.translate("Name") + "']/ancestor::div[@class='']//button[@name='edit']");
    private final SelenideElement email = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.EMAIL_ADDRESS) + "']/parent::*//input");

    @Override
    public IReporterFullViewEdit clickPrimaryReporterCheckBox() {
        primaryReporterCheckbox.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(primaryReporterCheckbox.isSelected())) {
            primaryReporterCheckbox.click(ClickOptions.usingJavaScript());
        }
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clickOnEditButtonReporterGrid() {
        CaseIntakePageFactory.getIntakeScreenPage().editReporter();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectContactForCorrespondence(String contactForCorrespondence) {
        fullViewEditComponent.setValueToComboBoxField(CSRReporterFields.CORRESPONDENCE_CONTACT.getLabel(), contactForCorrespondence);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearTitleSaluation() {
        fveTitleSaluation.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterTitleSalutation(String titleSalutation) {
        //fullViewEditComponent.fillAndSelectInputField(CSRReporterFields.TITLE, titleSalutation);
        fullViewEditComponent.setValueToSelectField(CSRReporterFields.TITLE.getLabel(), titleSalutation);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectTitleSaluationNFValue(String nfValue) {
        fullViewEditComponent.turnNFToggleOn(UiSheetLabelsFromSnowflake_M_Z.TITLE_SALUTATION__REPORTER__NA.getLocalizedLabel());
        fullViewEditComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_M_Z.TITLE_SALUTATION__REPORTER__NA.getLocalizedLabel(), nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearFirstName() {
        fveFirstName.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterFirstName(String firstName) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.FIRST_NAME_EN.getLabel(), firstName);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectFirstNameNFValue(String nfValue) {
        fullViewEditComponent.turnNFToggleOn(UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__REPORTER__NA.getLocalizedLabel());
        fullViewEditComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__REPORTER__NA.getLocalizedLabel(), nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearMiddleName() {
        fveMiddleName.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterMiddleName(String middleName) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.MIDDLE_NAME_EN.getLabel(), middleName);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectMiddleNameNFValue(String nfValue) {
        fullViewEditComponent.turnNFToggleOn(UiSheetLabelsFromSnowflake_M_Z.MIDDLE_NAME__REPORTER__NA.getLocalizedLabel());
        fullViewEditComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_M_Z.MIDDLE_NAME__REPORTER__NA.getLocalizedLabel(), nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearLastName() {
        fveLastName.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterLastName(String lastName) {
        //fullViewEditComponent.setValueToInputField(CSRReporterFields.LAST_NAME_JA, lastName);
        fullViewEditComponent.setValueToInputField(LocalizationUtils.translate(UIStrings.LAST_NAME), lastName);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectLastNameNFValue(String nfValue) {
        fullViewEditComponent.turnNFToggleOn(UiSheetLabelsFromSnowflake_D_L.LAST_NAME__REPORTER__NA.getLocalizedLabel());
        fullViewEditComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_D_L.LAST_NAME__REPORTER__NA.getLocalizedLabel(), nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearOrganization() {
        fveOrganization.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterOrganization(String organization) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.ORGANIZATION_JA, organization);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectOrganizationNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff(LocalizationUtils.translate("Organization / Institution"), "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions(LocalizationUtils.translate("Organization / Institution"), nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyOrganizationNFValue() {


        ElementsCollection field = $$x("//*[contains(text(),'" + LocalizationUtils.translate("Organization / Institution") + " (NullFlavor)')]/parent::* //button");
        field.get(field.size() - 1).execute(jsClick());
        ElementsCollection nfvalues = $$x("//*[contains(text(),'" + LocalizationUtils.translate("Organization / Institution") + " (NullFlavor)')]//parent::* //lightning-base-combobox-item //span[text()!='--None--']");
        List<String> values = nfvalues.stream().map(e -> e.getAttribute("textContent")).distinct().collect(Collectors.toList());
        field.get(field.size() - 1).execute(jsClick());

        Assert.assertEquals(values, Arrays.stream(NF_5_JP.values()).map(e -> e.getText()).collect(Collectors.toList())
                , "NF pick list values for Organization Institution not match --> " + values);

        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clickOrganizationNFToggleButton(String nfStatus) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff(LocalizationUtils.translate("Organization / Institution"), nfStatus);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearDepartment() {
        fveDepartment.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterDepartment(String department) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.DEPARTMENT_JA, department);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectDepartmentNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Department", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Department", nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearStreetAddress() {
        fveStreetAddress.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterStreetAddress(String streetAddress) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.STREET_ADDRESS_JA, streetAddress);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterStreetAddress2(String streetAddress2) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.STREET_ADDRESS_2_JA, streetAddress2);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectStreetAddressNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Street_Address", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Street_Address", nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearCity() {
        fveCity.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterCity(String city) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.CITY_JA, city);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectCityNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("City", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("City", nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearPostalCode() {
        fvePostalCode.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterPostalCode(String postalCode) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.POST_CODE, postalCode);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectPostalCodeNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Post_Code", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Post_Code", nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearCountry() {
        fveCountry.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterCountry(String country) {
        fullViewEditComponent.fillAndSelectInputField(CSRReporterFields.COUNTRY, country);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectCountryNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Country", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Country", nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearStateProvince() {
        fveStateProvince.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterStateProvince(String state) {
        fullViewEditComponent.fillAndSelectInputField(CSRReporterFields.STATE_OR_PROVINCE_JA, state);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectStateProvinceNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("State", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("State", nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearCounty() {
        fveCounty.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterCounty(String county) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.COUNTY_JA.getLabel(), county);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }


    @Override
    public IReporterFullViewEdit clearQualification() {
        fveQualification.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterQualification(String fvequl) {
        getLightingCombobox(parent, CSRReporterFields.QUALIFICATION_ID.getLabel(), this).selectItem(fvequl);

        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectQualificationNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Qualification", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Qualification", nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearQualificationDetail() {
        fveQualificationDetail.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterQualificationDetail(String qualificationDetail) {
        fullViewEditComponent.fillAndSelectInputField(CSRReporterFields.QUALIFICATION_DETAIL, qualificationDetail);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyQualificationPickListValues(List<String> qualificationDetailValues) {
        List<String> actualValues = fullViewEditComponent.getPickListValues(CSRReporterFields.QUALIFICATION_DETAIL.getLabel())
                .stream().sorted().collect(Collectors.toList());
        Assert.assertEquals(actualValues, qualificationDetailValues);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearFaxNumber() {
        fveFaxNumber.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterFaxNumber(String faxNumber) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.FAX, faxNumber);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterPhoneNumber(String phoneNumber) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.PHONE_NUMBER, phoneNumber);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit selectPhoneNumberNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Phone_Number", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Phone_Number", nfValue);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clearEmailAddress() {
        fveEmailAddress.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterEmailAddress(String emailAddress) {
        email.shouldBe(visible, Duration.ofSeconds(30)).setValue(emailAddress).sendKeys(Keys.TAB);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyEmailAddressWarningMessage(String warningMessage) {
        TimeUtils.tryWaitUntil(() -> !fullViewEditComponent.getFieldWarningMessage(CSRReporterFields.EMAIL_ADDRESS.getLabel()).isEmpty());
        Assert.assertEquals(fullViewEditComponent.getFieldWarningMessage(CSRReporterFields.EMAIL_ADDRESS.getLabel()), warningMessage, "Warning message for Email Address field does not match");
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clickProtectConfidentiality() {
        fveProtectConfidentiality.shouldBe(enabled, Duration.ofSeconds(10)).click();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clickReportsenttoHAbyReporter() {
        fveReportsenttoHAbyReporter.shouldBe(enabled, Duration.ofSeconds(10)).click();
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public ICPReporterBrowserOverlay clickReporterBrowserIcon() {
        reporterBrowserLauncherButton.shouldBe(enabled, TimeUtils.TIMEOUT_XL).click();
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }


    @Override
    public IReporterFullViewEdit verifyReporterInstitutionOrganizationBrowserIcon() {
        reporterInstitutionOrganizationBrowserIcon.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyReporterInstitutionOrganizationBrowserIconIsNotDisplayed() {
        reporterInstitutionOrganizationBrowserIcon.shouldNotBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue) {
        fullViewEditComponent.turnNFToggleOn(label);
        waitForHTML();
        waitABit();
        List<String> actual = new ArrayList<>();
        try { // select drop down
            actual = fullViewEditComponent.getSelectPicklistValues(label.concat(UIStrings.NULL_FLAVOR_PREFIX));
            Assert.assertEquals(actual, nfValues);
            fullViewEditComponent.setValueToSelectField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        } catch (Throwable t) { // picklist drop down
            actual = fullViewEditComponent.getPickListValues(label.concat(UIStrings.NULL_FLAVOR_PREFIX));
            Assert.assertEquals(actual, nfValues);
            fullViewEditComponent.setValueToComboBoxField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        }
        return UnifiedPageFactory.getReporterFullViewEdit();

    }


    @Override
    public ICaseDetails clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IReporterFullViewEdit selectReportSentToHaByReporter(String reportSentToHaByReporter) {
        fullViewEditComponent.setValueToComboBoxField(UIStrings.REPORTER_SENT_TO_HA, reportSentToHaByReporter);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterReporterID(String reporterId) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.REPORTER_ID, reporterId);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit enterInstitutionID(String institutionId) {
        fullViewEditComponent.setValueToInputField(CSRReporterFields.INSTITUTION_ID, institutionId);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyTitleSalutation(String titleSalutation) {
        TimeUtils.tryWaitUntil(() -> titleSalutation.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.TITLE.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.TITLE.getLabel()), titleSalutation);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyFirstName(String firstName) {
        TimeUtils.tryWaitUntil(() -> firstName.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.FIRST_NAME_EN.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.FIRST_NAME_EN.getLabel()), firstName);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyLastName(String lastName) {
        TimeUtils.tryWaitUntil(() -> lastName.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.LAST_NAME_JA.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.LAST_NAME_JA.getLabel()), lastName);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyReporterID(String reporterID) {
        TimeUtils.tryWaitUntil(() -> reporterID.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.REPORTER_ID)));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.REPORTER_ID), reporterID);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyStreetAddress(String streetAddress) {
        TimeUtils.tryWaitUntil(() -> streetAddress.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.STREET_ADDRESS_JA.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.STREET_ADDRESS_JA.getLabel()), streetAddress);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyCountry(String country) {
        TimeUtils.tryWaitUntil(() -> country.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.COUNTRY.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.COUNTRY.getLabel()), country);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyStateProvince(String stateProvince) {
        TimeUtils.tryWaitUntil(() -> stateProvince.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.STATE_OR_PROVINCE_JA.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.STATE_OR_PROVINCE_JA.getLabel()), stateProvince);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyCity(String city) {
        TimeUtils.tryWaitUntil(() -> city.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.CITY_JA.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.CITY_JA.getLabel()), city);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyCounty(String county) {
        TimeUtils.tryWaitUntil(() -> county.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.COUNTY_JA.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.COUNTY_JA.getLabel()), county);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyPostalCode(String postalCode) {
        TimeUtils.tryWaitUntil(() -> postalCode.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.POST_CODE)));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.POST_CODE), postalCode);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyQualification(String qualification) {
        TimeUtils.tryWaitUntil(() -> qualification.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.QUALIFICATION_ID)));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.QUALIFICATION_ID), qualification);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyOrganization(String organization) {
        TimeUtils.tryWaitUntil(() -> organization.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.ORGANIZATION_JA)));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.ORGANIZATION_JA), organization);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit verifyInstitutionID(String institution) {
        TimeUtils.tryWaitUntil(() -> institution.equals(fullViewEditComponent.getFieldInputText(CSRReporterFields.INSTITUTION_ID)));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(CSRReporterFields.INSTITUTION_ID), institution);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }
}
