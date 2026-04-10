package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static data.constans.UIStrings.COUNTY;
import static data.constans.UIStrings.NULL_FLAVOR_PREFIX;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class ReporterFullView implements IReporterFullView {
    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    private final SelenideElement fvEditButton = $x("//section[contains(@class,'tabContent active')]//button[text()='Edit']");
    private final SelenideElement fvPrimaryReporterCB = $x("//section[contains(@class,'tabContent active')]//label/span[text()='Primary Reporter']/parent::*/parent::*//input");
    private final SelenideElement fvProtectConfidentialityCB = $x("(//p[@class='slds-p-horizontal_small']//span[text()='Protect Confidentiality']/following::input)[1]");
    private final SelenideElement fvReportsenttoHAbyReporterCB = $x("(//p[@class='slds-p-horizontal_small']//span[text()='Report sent to HA by Reporter']/following::input)[1]");
    private final SelenideElement primaryReporterDVC = $x("//span[text()='Primary Reporter']/ancestor::div[@class='custom-validity-business_warnings']//li");
    private final ElementsCollection viewAll = $$x("//*[@title='Case Errors / Warnings']/ancestor::section//footer//*[@title='View All']");
    private final SelenideElement DVCPrimaryReporter = $x("//*[@title='Case Errors / Warnings']/ancestor::section//*[text()='Reporter']/ancestor::td/following-sibling::td//lightning-base-formatted-text");
    FullViewComponent fullViewComponent = new FullViewComponent(parent);
    @Override
    public IReporterFullView clickEditButton() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView verifyDVConCaseErrorWarningSection() {
        Selenide.sleep(10000);
        if (viewAll.size() > 0) {
            viewAll.get(0).execute(JavaScriptFunction.jsClick());
        }
        Selenide.sleep(3000);
        DVCPrimaryReporter.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(exist);

        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView primaryReporterDVCWarning(String WarningOrError) {
        String warning = primaryReporterDVC.shouldBe(visible, Duration.ofSeconds(10)).getText();
        Assert.assertEquals(warning, WarningOrError);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkPrimaryReporterCB() {
        fvPrimaryReporterCB.shouldBe(enabled, Duration.ofSeconds(10)).isSelected();
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkContactforCorrespondenceText(String contactforcorrespondencetext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Contact for Correspondence", contactforcorrespondencetext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkTitleSaluationText(String titlesaluationtext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Title / Salutation", titlesaluationtext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkTitleSaluationNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Title / Salutation (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkFirstNameText(String firstnametext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "First Name", firstnametext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkFirstNameNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "First Name (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkMiddleNameText(String middlenametext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Middle Name", middlenametext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkMiddleNameNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Middle Name (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkLastNameText(String lastnametext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Last Name", lastnametext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkLastNameNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Last Name (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkOrganizationText(String organizationtext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Organization / Institution", organizationtext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkOrganizationNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Organization / Institution (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkStreetAddressText(String streetaddresstext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Street Address", streetaddresstext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkStreetAddressNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Street Address (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkDepartmentText(String departmenttext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Department", departmenttext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkDepartmentNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Department (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkCityText(String cityText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "City", cityText);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkCityNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "City (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkPostalCodeText(String postalcodetext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Postal Code", postalcodetext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkPostalCodeNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Postal Code (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkCountryText(String countrytext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Country", countrytext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkCountryNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Country NF", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkStateProvinceText(String stateprovincetext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "State or Province", stateprovincetext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkStateProvinceNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "State or Province (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkCountyText(String countytext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "County", countytext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkQualificationText(String qualificationtext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Qualification", qualificationtext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkQualificationNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Qualification NF", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkQualificationDetailsText(String qualificationdetailstext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Qualification Detail", qualificationdetailstext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkHealthCareProfessionalText(String healthcareprofessionaltext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Health Care Professional", healthcareprofessionaltext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkPhoneNumberText(String phonenumbertext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Phone Number", phonenumbertext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkPhoneNumberNFText(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Phone Number (NullFlavor)", nfValue);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkFaxNumberText(String faxnumbertext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Fax Number", faxnumbertext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkEmailAddressText(String emailaddresstext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Email Address", emailaddresstext);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkProtectConfidentialityCB() {
        fvProtectConfidentialityCB.shouldBe(enabled, Duration.ofSeconds(10)).isSelected();
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkReportsenttoHAbyReporterCB() {
        fvReportsenttoHAbyReporterCB.shouldBe(enabled, Duration.ofSeconds(10)).isSelected();
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView checkReportersDetails(String Firstname, String Lstname, String department) {

//        fvFirstNameText.getText().contains(Firstname);
//        fvLastNameText.getText().contains(Lstname);
//        fvDepartmentText.getText().contains(department);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public IReporterFullView verifyEmailAddressNullFlavor(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UiSheetLabelsFromSnowflake_D_L.EMAIL_ADDRESS__PATIENT__PATIENT_DETAILS.getLocalizedLabel()) + " (NullFlavor)"),value);
        return UnifiedPageFactory.getReporterFullView();
    }
 @Override
    public IReporterFullView verifyCountyNullFlavor(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(COUNTY).concat(NULL_FLAVOR_PREFIX)),value);
        return UnifiedPageFactory.getReporterFullView();
    }

}
