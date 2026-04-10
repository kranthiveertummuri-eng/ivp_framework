package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.picklists.CaseCategorySnowflake;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.SearchPagesComponent;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.SystemProperties.CORE_PACKAGE;
import static data.SystemProperties.IN_PACKAGE;
import static utils.JSONUtils.getIntakeJSON;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForPageLoad;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class IntakeSearchPage implements IIntakeSearchPage {

    int timeout = 50;
    public String hyperlinkText;
    SelenideElement
            parent = $("div.slds-p-bottom--medium.slds-size_12-of-12");
    SelenideElement searchButton = parent.$$("button").findBy(text(LocalizationUtils.translate("Search")));
    SelenideElement modalParent = $x("//article[contains(@class, '" + IN_PACKAGE + "IntakeSearchScreenMultiLang')]");
    SelenideElement includeArchiveRecords_Chkbox = parent.$x(".//span[text()='" + LocalizationUtils.translate("Include Archive Records") + "']/ancestor::lightning-input//input");
    SelenideElement clearButton = $x("//button[contains(text(),'Clear')]");

    //Case Overview Section
    public static final SelenideElement parent1 = $("div.csrform." + CORE_PACKAGE + "CSRForm");
    SelenideElement caseOverviewParent = parent.$$("div").findBy(text("Case Overview"));
    SelenideElement todaysDate_Lnk = parent.$x(".//button[@name='today']");
    SelenideElement caseOverviewCaseCategory_Txt = caseOverviewParent.$$("label").findBy(text("Case Category")).parent().$x(".//input");
    SelenideElement caseOverviewCaseCategoryText = $x("//input[contains(@id,'text-input-id') and contains(@placeholder,'Search Case Category')]");
    SelenideElement caseOverviewCaseType_Txt = caseOverviewParent.$$("label").findBy(text("Case Type")).parent().$x(".//input");
    SelenideElement caseOverviewCaseTypeText = $x("//input[contains(@id,'text-input-id') and contains(@placeholder,'Search Case Type')]");
    SelenideElement caseOverviewLocalReceiptDate_Txt = caseOverviewParent.$x(".//label[contains(text(),'Local Receipt Date')]/..//input");
    SelenideElement caseOverviewCountryOfIncidence_Txt = caseOverviewParent.$$("label").findBy(text("Country Of Incidence")).parent().$x(".//input");
    SelenideElement caseOverviewManufacturerReceiptDate_Txt = caseOverviewParent.$x(".//label[contains(text(),'Manufacturer Receipt Date')]/..//input");
    SelenideElement caseOverviewCaseSeriousness_Txt = caseOverviewParent.$$("label").findBy(text("Case Seriousness")).parent().$x(".//input");
    SelenideElement caseOverviewIntakeStatus_Txt = parent.$x(".//div[.//label[@for=\"refPicklist\"]]//select");
    SelenideElement caseCategoryName = $$x(".//label").find(text("Case Category")).parent().$x(".//input");
    SelenideElement caseCategorySuggestion = $$x(".//label").find(text("Case Category")).parent().$x(".//input");


    //Patient Section
    SelenideElement patientParent = parent.$$("div").findBy(text(LocalizationUtils.translate("Patient")));
    SelenideElement patientFirstName_Txt = $x("//div[@class='slds-is-open slds-section'][.//span[text()='" + LocalizationUtils.translate("Patient") + "']]//div[@part=\"input-text\"][.//label[text()='" + LocalizationUtils.translate("First Name") + "']]//input");
    SelenideElement patientLastName_Txt = $x("//div[@class='slds-is-open slds-section'][.//span[text()='" + LocalizationUtils.translate("Patient") + "']]//div[@part=\"input-text\"][.//label[text()='" + LocalizationUtils.translate("Last Name") + "']]//input");
    SelenideElement patientInitials_Txt = patientParent.$$("label").findBy(text("Initials")).parent().$x(".//input");
    SelenideElement patientDateOfBirth_Txt = patientParent.$$("label").findBy(text(LocalizationUtils.translate("Date of Birth"))).parent().$x(".//input");
    SelenideElement patientAgeAtOnset_Txt = patientParent.$$("label").findBy(text("Age at Onset")).parent().$x(".//input");
    SelenideElement patientUnit_Txt = patientParent.$$("label").findBy(text("Unit")).parent().$x(".//input");
    SelenideElement patientGender_Txt = patientParent.$$("label").findBy(text("Gender")).parent().$x(".//input");
    SelenideElement patientSubjectID_Txt = patientParent.$$("label").findBy(text(LocalizationUtils.translate("Patient / Subject ID"))).parent().$x(".//input");


    //Reporter Section
    SelenideElement reporterParent = parent.$$("div").findBy(text("Reporter"));
    SelenideElement reporterFirstName_Txt = $x("//div[@class='slds-is-open slds-section'][.//span[text()='" + LocalizationUtils.translate("Reporter") + "']]//div[@part=\"input-text\"][.//label[text()='" + LocalizationUtils.translate("First Name") + "']]//input");
    SelenideElement reporterLastName_Txt = $x("//div[@class='slds-is-open slds-section'][.//span[text()='" + LocalizationUtils.translate("Reporter") + "']]//div[@part=\"input-text\"][.//label[text()='" + LocalizationUtils.translate("Last Name") + "']]//input");
    SelenideElement reporterCountry_Txt = $x("//div[@class='slds-is-open slds-section']//h3//span[text()='Reporter']//parent::*//parent::*//parent::*//div[@class=' slds-section__content']//label[text()='Country']//parent::*//div//input");
    SelenideElement reporterInstitutionId_Txt = $x("//div[@class='slds-is-open slds-section']//h3//span[text()='Reporter']//parent::*//parent::*//parent::*//div[@class=' slds-section__content']//label[text()='Institution Id']//parent::*//div//input");
    SelenideElement reporterOrganisationTxt = $x("//div[@class='slds-is-open slds-section']//h3//span[text()='Reporter']//parent::*//parent::*//parent::*//div[@class=' slds-section__content']//label[text()='Organization / Institution']//parent::*//div//input");


    //Event Section
    SelenideElement eventParent = parent.$$("div").findBy(text(LocalizationUtils.translate("Event")));
    SelenideElement eventAsReported_Txt = eventParent.$$("label").findBy(text(LocalizationUtils.translate("Event As Reported"))).parent().$x(".//input");
    SelenideElement eventPT_Txt = $x("//div[@class='slds-is-open slds-section']//h3//span[text()='Event']//parent::*//parent::*//parent::*//div[@class=' slds-section__content']//label[text()='PT']//parent::*//div//input");
    SelenideElement eventStartDate_Txt = eventParent.$$("label").findBy(text(LocalizationUtils.translate("Start Date"))).parent().$x(".//input");


    //Study Section
    SelenideElement studyParent = parent.$$("div").findBy(text(LocalizationUtils.translate("Study")));
    SelenideElement studyProtocolID_Txt = studyParent.$$("label").findBy(text(LocalizationUtils.translate("Protocol ID"))).parent().$x(".//input");

    //Product Section
    SelenideElement productParent = parent.$$("div").findBy(text("Product"));
    SelenideElement productName_Txt = productParent.$$("label").findBy(text("Product Name")).parent().$x(".//input");
    SelenideElement productGenericName_Txt = productParent.$$("label").findBy(text("Generic Name")).parent().$x(".//input");

    //References Section
    SelenideElement referencesParent = parent.$$("div").findBy(text(LocalizationUtils.translate("References")));
    SelenideElement referenceType_Txt = referencesParent.$$("label").findBy(exactText("Type")).parent().$x(".//input");
    SelenideElement referenceId_Txt = referencesParent.$$("label").findBy(exactText("Reference Id")).parent().$x(".//input");
    SelenideElement caseNumber_Txt = referencesParent.$$("label").findBy(exactText(LocalizationUtils.translate("Case Number"))).parent().$x(".//input");


    //Literature Section
    SelenideElement literatureParent = parent.$$("div").findBy(text("Literature"));
    SelenideElement literatureAuthor_Txt = literatureParent.$$("label").findBy(text("Author")).parent().$x(".//input");
    SelenideElement literatureTitle_Txt = literatureParent.$$("label").findBy(text("Title")).parent().$x(".//input");
    SelenideElement literatureJournal_Txt = literatureParent.$$("label").findBy(text("Journal")).parent().$x(".//input");
    SelenideElement literatureYear_Txt = literatureParent.$$("label").findBy(text("Year")).parent().$x(".//input");
    SelenideElement literatureVolume_Txt = literatureParent.$$("label").findBy(text("Volume")).parent().$x(".//input");
    SelenideElement literatureDigitalObjectIdentifier_Txt = literatureParent.$$("label").findBy(text("Digital Object Identifier")).parent().$x(".//input");
    SelenideElement literaturePages_Txt = literatureParent.$$("label").findBy(text("Pages")).parent().$x(".//input");

    //Added by Chromium
    SelenideElement[] value = {caseOverviewCaseCategoryText, caseOverviewCaseTypeText, caseOverviewLocalReceiptDate_Txt, caseOverviewCountryOfIncidence_Txt, caseOverviewIntakeStatus_Txt, caseOverviewManufacturerReceiptDate_Txt, caseOverviewCaseSeriousness_Txt, patientFirstName_Txt, patientLastName_Txt, patientInitials_Txt, patientDateOfBirth_Txt, patientAgeAtOnset_Txt, patientUnit_Txt, patientGender_Txt, patientSubjectID_Txt
            , eventAsReported_Txt, eventPT_Txt, eventStartDate_Txt, studyProtocolID_Txt, reporterFirstName_Txt, reporterLastName_Txt, reporterCountry_Txt, productName_Txt, productGenericName_Txt, literatureAuthor_Txt, literatureTitle_Txt, literatureJournal_Txt, literatureYear_Txt, literatureVolume_Txt, literatureDigitalObjectIdentifier_Txt, literaturePages_Txt, referenceType_Txt, referenceId_Txt, caseNumber_Txt, includeArchiveRecords_Chkbox};

    SelenideElement intakeNumberHyperlink = $x("//tr[1]//div[@class='slds-truncate']//a");
    SelenideElement noRecordFoundMessage_Txt = $x("//div[@class='slds-card__body']//h1[text()='No Record Found']");
    SelenideElement MessageSearch50_Txt = $x("//div[@class='slds-card__body']//lightning-badge[text()='Search results are more than 50, Narrow down Search Criteria']");

    private final SelenideElement parentTable = $("div.slds-template__container");
    private final SelenideElement intakeRecordsTable = $x("//lightning-datatable");
    ElementsCollection listOFColumns = parentTable.$$x(".//div[@class='slds-cell-fixed slds-has-button-menu']//span[@class='slds-truncate']");
    ElementsCollection listOfIntakesInSearchResults = parentTable.$$x(".//table//a[starts-with(text(), 'IT-')]");

    SearchPagesComponent searchPagesComponent = new SearchPagesComponent(modalParent);

    @Override
    public IIntakeSearchPage verifyIntakeNumberInNewTab() {
        SelenideElement intakeNumberNewTab = $x(".//span[@class='slds-page-header__title slds-truncate'][text()='" + hyperlinkText + "']");
        Selenide.sleep(10000);
        JavaScriptFunction.scrollIntoView(intakeNumberNewTab);
        intakeNumberNewTab.shouldBe(visible);
        return UnifiedPageFactory.getIntakeSearchPage();
    }


    @Override
    public IIntakeSearchPage clickOnIntakeNumber() {
        JavaScriptFunction.scrollIntoView(intakeNumberHyperlink);
        intakeNumberHyperlink.shouldBe(visible);
        hyperlinkText = intakeNumberHyperlink.getText();
        intakeNumberHyperlink.execute(jsClick());

        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyListColumnsInIntakeSearch(List<String> expectedColumnValue) {

        List<String> actualColumnValue = new ArrayList<>();
        Selenide.sleep(20000);
        for (SelenideElement columnElement : listOFColumns) {
            columnElement.scrollIntoView(true);
            actualColumnValue.add(columnElement.getText());
        }
        System.out.println("actualColumnValue" + actualColumnValue);
        System.out.println("expectedColumnValue" + expectedColumnValue);
        Assert.assertEquals(actualColumnValue, expectedColumnValue);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage selectIntakeStatusData(String IntakeStatus) {
        parent.shouldBe(visible, Duration.ofSeconds(30));
        Select selectIntakeStatusData = new Select(caseOverviewIntakeStatus_Txt);
        selectIntakeStatusData.selectByVisibleText(LocalizationUtils.translate(IntakeStatus));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifySelectedIntakeStatus(String expectedStatus) {
        Select selectIntakeStatusData = new Select(caseOverviewIntakeStatus_Txt);
        Assert.assertEquals(selectIntakeStatusData.getFirstSelectedOption().getText(), LocalizationUtils.translate(expectedStatus));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = $x("//label[text()='" + comboboxName + "']").parent().parent().parent().$x(".//input");
        comboboxInput.shouldBe(visible, Duration.ofSeconds(60));
        JavaScriptFunction.scrollIntoView(comboboxInput);
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    @Override
    public IIntakeSearchPage selectCaseCategory(String caseCategory) {
        selectItem(parent, "Case Category", caseCategory);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage selectCaseType(String caseType) {
        selectItem(parent, "Case Type", caseType);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyClearButtonShouldBeEnabled() {
        clearButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage clickOnClearButton() {
        clearButton.shouldBe(visible, Duration.ofSeconds(timeout)).scrollIntoView(true);
        Selenide.sleep(10000);
        clearButton.execute(jsClick());
        waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage caseNumberShouldDisplay() {
        caseNumber_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage patientSubjectIDShouldDisplay() {
        patientSubjectID_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyMessageGridMorethan50Result() {
        MessageSearch50_Txt.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyMessageNoRecordFound() {
        noRecordFoundMessage_Txt.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyTextboxEmpty() {
        List<SelenideElement> value = $$x("//div[@class='slds-card__body']//input");
        for (int i = 0; i <= value.size() - 1; i++) {
            SelenideElement str = value.get(i);
            Assert.assertEquals(str.getText(), "");
        }
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyTextboxReferenceEmpty() {
        referenceId_Txt.shouldHave(empty);
        caseNumber_Txt.shouldHave(empty);
        referenceType_Txt.shouldHave(empty);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyTextboxLiteratureauthorEmpty() {
        Selenide.sleep(10000);
        literatureAuthor_Txt.shouldHave(empty);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyDateEventStartDateEmpty() {
        Selenide.sleep(5000);
        eventStartDate_Txt.shouldHave(empty);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyDropdownOverviewIntakeStatusEmpty() {

        caseOverviewIntakeStatus_Txt.shouldHave(text("None"));
        return UnifiedPageFactory.getIntakeSearchPage();
    }


    @Override
    public IIntakeSearchPage verifyIntegerPatientAgeAtOnsetEmpty() {

        patientAgeAtOnset_Txt.shouldHave(empty);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyCheckboxIncludeArhciveEmpty() {

        includeArchiveRecords_Chkbox.shouldHave(empty);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage checkIncludeArchiveRecordsCheckbox() {
        Selenide.sleep(5000);
        includeArchiveRecords_Chkbox.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.sleep(5000);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyIncludeArchiveRecordsCheckboxShouldDisplay() {
        includeArchiveRecords_Chkbox.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyIncludeArchiveRecordsCheckboxIsNotChecked() {
        includeArchiveRecords_Chkbox.shouldBe(visible, Duration.ofSeconds(timeout)).shouldNot(selected);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyIncludeArchiveRecordsCheckboxIsChecked() {
        includeArchiveRecords_Chkbox.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(selected);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage caseOverviewCaseTypeShouldDisplay() {
        caseOverviewCaseType_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage caseOverviewCaseCategoryShouldDisplay() {
        caseOverviewCaseCategory_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage caseOverviewLocalReceiptDateShouldDisplay() {
        caseOverviewLocalReceiptDate_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage caseOverviewCountryOfIncidenceShouldDisplay() {
        caseOverviewCountryOfIncidence_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage caseOverviewIntakeStatusShouldDisplay() {
        caseOverviewIntakeStatus_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage caseOverviewManufacturerReceiptDateShouldDisplay() {
        caseOverviewManufacturerReceiptDate_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage caseOverviewCaseSeriousnessShouldDisplay() {
        caseOverviewCaseSeriousness_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage patientInitialShouldDisplay() {
        patientInitials_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage patientFirstNameShouldDisplay() {
        patientFirstName_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage patientLastNameShouldDisplay() {
        patientLastName_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage patientDateOfBirthShouldDisplay() {
        patientDateOfBirth_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage patientAgeShouldDisplay() {
        patientAgeAtOnset_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage patientUnitShouldDisplay() {
        patientUnit_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage patientGenderShouldDisplay() {
        patientGender_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }


    @Override
    public IIntakeSearchPage eventAsReportedShouldDisplay() {
        eventAsReported_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage eventMedDRAPTShouldDisplay() {
        eventPT_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage eventStartDateShouldDisplay() {
        eventStartDate_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage studyProtocolIDShouldDisplay() {
        studyProtocolID_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage productNameShouldDisplay() {
        productName_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage productGenericNameShouldDisplay() {
        productGenericName_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage reporterFirstNameShouldDisplay() {
        reporterFirstName_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage reporterLastNameShouldDisplay() {
        reporterLastName_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage reporterCountryShouldDisplay() {
        reporterCountry_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage referenceTypeShouldDisplay() {
        referenceType_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage referenceIDShouldDisplay() {
        referenceId_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }


    @Override
    public IIntakeSearchPage literatureAuthorShouldDisplay() {
        literatureAuthor_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage literatureTitleShouldDisplay() {
        literatureTitle_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage literatureJournalShouldDisplay() {
        literatureJournal_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage literatureYearShouldDisplay() {
        literatureYear_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage literatureVolumeShouldDisplay() {
        literatureVolume_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage literatureDigitalObjectIdentifierShouldDisplay() {
        literatureDigitalObjectIdentifier_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage literaturePagesShouldDisplay() {
        literaturePages_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    //CaseOverview
    @Override
    public IIntakeSearchPage fillOverviewCaseCategory(String CaseCategory) {
//        selectItem(parent, "Case Category", CaseCategory);
        caseOverviewCaseCategory_Txt.sendKeys(CaseCategory);
        $x("//li/div[@data-name='" + CaseCategory + "']").click();
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillOverviewCaseType(String CaseType) {
        selectItem(parent, "Case Type", CaseType);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillOverviewLocalReceiptDate(String LocalReceiptDate) {
        SelenideElement calender = $x("//label[contains(text(),'Local Receipt Date')]/ancestor::div[contains(@class,\"IntakeDate\")]//button");
        calender.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        todaysDate_Lnk.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillOverviewCountryOfIncidence(String CountryOfIncidence) {
        selectItem(parent, "Country Of Incidence", CountryOfIncidence);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillOverviewManufacturerReceiptDate(String ManufacturerReceiptDate) {
        SelenideElement calender = $x("//label[contains(text(),'Manufacturer Receipt Date')]/ancestor::div[contains(@class,\"IntakeDate\")]//button");
        calender.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        todaysDate_Lnk.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillOverviewCaseSeriousness(String CaseSeriousness) {
        caseOverviewCaseSeriousness_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        caseOverviewCaseSeriousness_Txt.clear();
        caseOverviewCaseSeriousness_Txt.setValue(CaseSeriousness);
        return UnifiedPageFactory.getIntakeSearchPage();
    }


    @Override
    public IIntakeSearchPage fillPatientFirstName(String FirstName) {
        patientFirstName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        patientFirstName_Txt.clear();
        patientFirstName_Txt.setValue(FirstName);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillPatientLastName(String LastName) {
        patientLastName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        patientLastName_Txt.clear();
        patientLastName_Txt.setValue(LastName);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillPatientInitials(String Initials) {
        patientInitials_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        patientInitials_Txt.clear();
        patientInitials_Txt.setValue(Initials);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillPatientDateOfBirth(String DateOfBirth) {
        patientDateOfBirth_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        patientDateOfBirth_Txt.clear();
        patientDateOfBirth_Txt.setValue(DateOfBirth);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillPatientAgeAtOnset(String AgeAtOnset) {
        patientAgeAtOnset_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        patientAgeAtOnset_Txt.clear();
        patientAgeAtOnset_Txt.setValue(AgeAtOnset);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillPatientUnit(String Unit) {
        selectItem(parent, "Unit", Unit);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillPatientGender(String Gender) {
        selectItem(parent, "Gender", Gender);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillPatientSubjectID(String PatientSubjectID) {
        patientSubjectID_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        patientSubjectID_Txt.clear();
        patientSubjectID_Txt.setValue(PatientSubjectID);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillEventAsReported(String EventAsReported) {
        eventAsReported_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        eventAsReported_Txt.clear();
        eventAsReported_Txt.setValue(EventAsReported);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillEventPT(String PT) {
        eventPT_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        eventPT_Txt.clear();
        eventPT_Txt.setValue(PT);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillEventStartDate(String StartDate) {
        eventStartDate_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        eventStartDate_Txt.clear();
        eventStartDate_Txt.setValue(StartDate);
        eventStartDate_Txt.sendKeys(Keys.ENTER);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillStudyProtocolID(String ProtocolID) {
        studyProtocolID_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        studyProtocolID_Txt.clear();
        studyProtocolID_Txt.setValue(ProtocolID);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    //
    @Override
    public IIntakeSearchPage fillReporterFirstName(String FirstName) {
        reporterFirstName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        reporterFirstName_Txt.clear();
        reporterFirstName_Txt.setValue(FirstName);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillReporterLastName(String LastName) {
        reporterLastName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        reporterLastName_Txt.clear();
        reporterLastName_Txt.setValue(LastName);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillReporterInstitutionId(String LastName) {
        reporterInstitutionId_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        reporterInstitutionId_Txt.clear();
        reporterInstitutionId_Txt.setValue(LastName);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillReporterCountry(String Country) {
        selectItem(parent, "Country", Country);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillReporterOrganisation(String organisation) {
        reporterOrganisationTxt.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled).execute(jsClick());
        reporterOrganisationTxt.clear();
        reporterOrganisationTxt.setValue(organisation);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillReferencesType(String Type) {
        referenceType_Txt.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled).execute(jsClick());
        referenceType_Txt.clear();
        referenceType_Txt.sendKeys(Type);
        Selenide.sleep(10000);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillReferencesReferenceId(String ReferenceId) {
        referenceId_Txt.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled).execute(jsClick());
        referenceId_Txt.clear();
        referenceId_Txt.setValue(ReferenceId);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillReferencesCaseNumber(String CaseNumber) {
        caseNumber_Txt.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled).execute(jsClick());
        caseNumber_Txt.clear();
        caseNumber_Txt.setValue(CaseNumber);
        return UnifiedPageFactory.getIntakeSearchPage();
    }


    @Override
    public IIntakeSearchPage fillIncludeArchiveRecords() {
        includeArchiveRecords_Chkbox.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        if (!(includeArchiveRecords_Chkbox.isSelected())) {
            JavaScriptFunction.scrollIntoView(includeArchiveRecords_Chkbox);
            includeArchiveRecords_Chkbox.execute(jsClick());
        }
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillLiteratureAuthor(String Author) {
        literatureAuthor_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        literatureAuthor_Txt.clear();
        literatureAuthor_Txt.setValue(Author);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillLiteratureTitle(String Title) {
        literatureTitle_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        literatureTitle_Txt.clear();
        literatureTitle_Txt.setValue(Title);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillLiteratureJournal(String Journal) {
        literatureJournal_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        literatureJournal_Txt.clear();
        literatureJournal_Txt.setValue(Journal);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillLiteratureYear(String Year) {
        literatureYear_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        literatureYear_Txt.clear();
        literatureYear_Txt.setValue(Year);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillLiteratureVolume(String Volume) {
        literatureVolume_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        literatureVolume_Txt.clear();
        literatureVolume_Txt.setValue(Volume);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillLiteraturePages(String Pages) {
        literaturePages_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        literaturePages_Txt.clear();
        literaturePages_Txt.setValue(Pages);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillProductName(String ProductName) {
        productName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        productName_Txt.clear();
        productName_Txt.setValue(ProductName);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillProductGenericName(String GenericName) {
        productGenericName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        productGenericName_Txt.clear();
        productGenericName_Txt.setValue(GenericName);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillLiteratureDigitalObjectIdentifier(String DigitalObjectIdentifier) {
        literatureDigitalObjectIdentifier_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        literatureDigitalObjectIdentifier_Txt.clear();
        literatureDigitalObjectIdentifier_Txt.setValue(DigitalObjectIdentifier);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeItemScreen openIntakeItem(String IntakeNumber) {
        $x(".//a[text()='" + IntakeNumber + "']").shouldBe(visible, Duration.ofSeconds(50));
        $x(".//a[text()='" + IntakeNumber + "']").shouldBe(Condition.enabled).execute(jsClick());
        waitForPageLoad();
        String url = WebDriverRunner.currentFrameUrl();
        String subUrl = url.substring(0, url.indexOf("?"));
        Selenide.open(subUrl);
        waitForPageLoad();
        Selenide.sleep(10000);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeSearchPage verifySearchButtonShouldBeDisabled() {
        searchButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(disabled);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyClearButtonShouldBeDisabled() {
        clearButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(disabled);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifySearchButtonShouldBeEnabled() {
        searchButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled);
        return UnifiedPageFactory.getIntakeSearchPage();
    }


    @Override
    public IIntakeSearchPage verifyRecordFound(String IntakeNumber) {
        waitForSpinnerToDisappear();
        SelenideElement resultGrid = $x("//div[contains(@class,'result-grid')]");
        resultGrid.shouldBe(visible, Duration.ofSeconds(50))
                .scrollIntoView(true);
        SelenideElement intakeNumber = $x("//a[text()='" + IntakeNumber + "']");
        if (!intakeNumber.isDisplayed()) {
            searchButton.execute(jsClick());
            waitForSpinnerToDisappear();
        }
        intakeNumber.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyRecordNotFound(String IntakeNumber) {
        $x(".//a[text()='" + IntakeNumber + "']").shouldNot(visible);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyRecords() {
        $x("//span[text()='Intake ID']").shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    //button methods
    @Override
    public IIntakeSearchPage clickOnSearchButton() {
        Selenide.sleep(20000);
        searchButton.shouldBe(visible, Duration.ofSeconds(timeout));
        searchButton.execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage clickOnSearchButtonUntilIntakeIsPresent(String intakeNumber) {
        for (int i = 0; i < 20; i++) {
            clickOnSearchButton();
            TimeUtils.tryWaitUntil(() -> listOfIntakesInSearchResults.size() > 0);
            List<String> actualIntakes = listOfIntakesInSearchResults.texts();
            if (actualIntakes.contains(intakeNumber)) {
                break;
            }
        }
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage caseCategory(CaseCategorySnowflake caseCategoryValue, InitialFollowUpComponentModel initialFollowUpModel) {
        caseCategoryName.sendKeys(caseCategoryValue.getLabelLocalized());
        SeleniumUtils.selectFirstItemFromDropDown();
        caseCategorySuggestion.execute(jsClick());
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyManufacturerReceiptDateResultGrid(String intakeId, String colName, String date) {
        SelenideElement manufacturerReceiptDate = $x("//a[text()='" + intakeId + "']//ancestor::tr//following-sibling::td/lightning-primitive-cell-factory[@data-label='" + colName + "']//div/lightning-base-formatted-text");
        boolean result = isValidFormat("dd-MMM-yyyy hh:mm aa", manufacturerReceiptDate.getText());
        Assert.assertTrue(result);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyGridValueForColumnOnIntakeSearch(String intakeNumber, String columnName, String columnValue) {
        SelenideElement dataTable = $("lightning-datatable");
        dataTable.scrollIntoView(true);
        SelenideElement gridElement = $x("//tr[.//a[text()='" + intakeNumber + "']]//td/lightning-primitive-cell-factory[@data-label='" + LocalizationUtils.translate(columnName) + "']//div/lightning-base-formatted-text");
        gridElement.shouldHave(text(columnValue));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    public static boolean isValidFormat(String format, String value) {
        Date date = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            date = sdf.parse(value);
            if (!value.equals(sdf.format(date))) {
                date = null;
            }
        } catch (ParseException ex) {
            ex.printStackTrace();
        }
        return date != null;
    }

    @Override
    public IIntakeSearchPage verifyPatientDateOfBirth(String DOB) {
        patientDateOfBirth_Txt.scrollIntoView(true).shouldHave(exactValue(DOB));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyPatientFirstName(String name) {
        patientFirstName_Txt.scrollIntoView(true).shouldHave(exactValue(name));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyPatientLastName(String name) {
        patientLastName_Txt.scrollIntoView(true).shouldHave(exactValue(name));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyPatientInitials(String initials) {
        patientInitials_Txt.scrollIntoView(true).shouldHave(exactValue(initials));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage validateLocalReceiptDateFormat(String todaysdate) {
        caseOverviewLocalReceiptDate_Txt.shouldHave(exactValue(todaysdate));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage validateManufactureReceiptDateFormat(String todaysdate) {
        caseOverviewManufacturerReceiptDate_Txt.shouldHave(exactValue(todaysdate));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyEventStartDate(String todaysdate) {
        eventStartDate_Txt.scrollIntoView(true).shouldHave(exactValue(todaysdate));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillPatientDateOfBirth(String date, String month, String year) {
        patientDateOfBirth_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        patientDateOfBirth_Txt.clear();
        patientDateOfBirth_Txt.sendKeys(date);
        patientDateOfBirth_Txt.sendKeys(month);
        patientDateOfBirth_Txt.sendKeys(year);
        patientDateOfBirth_Txt.sendKeys(Keys.ENTER);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillOverviewLocalReceiptDate(String date, String month, String year) {
        caseOverviewLocalReceiptDate_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        caseOverviewLocalReceiptDate_Txt.clear();
        caseOverviewLocalReceiptDate_Txt.sendKeys(date);
        caseOverviewLocalReceiptDate_Txt.sendKeys(month);
        caseOverviewLocalReceiptDate_Txt.sendKeys(year);
        caseOverviewLocalReceiptDate_Txt.sendKeys(Keys.ENTER);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillOverviewManufacturerReceiptDate(String date, String month, String year) {
        caseOverviewManufacturerReceiptDate_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        caseOverviewManufacturerReceiptDate_Txt.clear();
        caseOverviewManufacturerReceiptDate_Txt.sendKeys(date);
        caseOverviewManufacturerReceiptDate_Txt.sendKeys(month);
        caseOverviewManufacturerReceiptDate_Txt.sendKeys(year);
        caseOverviewManufacturerReceiptDate_Txt.sendKeys(Keys.ENTER);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillEventStartDate(String date, String month, String year) {
        eventStartDate_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        eventStartDate_Txt.clear();
        eventStartDate_Txt.sendKeys(date);
        eventStartDate_Txt.sendKeys(month);
        eventStartDate_Txt.sendKeys(year);
        eventStartDate_Txt.sendKeys(Keys.ENTER);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage fillCaseCategory(String value) {
        $x("//label[contains(text(),'Case Category')]/following::div[1]/input[contains(@id,'text-input-id-')]").shouldBe(visible, Duration.ofSeconds(20)).setValue(value);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage clearCaseSeriousness() {
        caseOverviewCaseSeriousness_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        caseOverviewCaseSeriousness_Txt.clear();
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyThatApplicationDropdownContainsOption(String optionNane) {
        SelenideElement applicationDropdown = $x("//button[@title=\"Show Navigation Menu\"]");
        applicationDropdown.shouldBe(visible, Duration.ofSeconds(10)).click();
        SelenideElement dropdownOption = $x("//li//span[text()='" + optionNane + "']");
        dropdownOption.shouldBe(visible, Duration.ofSeconds(10));
        applicationDropdown.shouldBe(visible).click();
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage clickOnCaseTypeDropdown() {
        //SelenideElement caseType = $x("//label[contains(text(),'Case Type')]/../div/input");
        SelenideElement caseType = $x("//div/label[contains(text(),'Case Type')]/following::div[1]/input[contains(@id,'text-input-id')]");
        caseType.shouldBe(visible, Duration.ofSeconds(30));
        caseType.click();
        sleep(5000);
        ElementsCollection caseTypeDropdownElements = $$x("//div[contains(@id,'listbox-id-') and contains(@role,'listbox')]/ul/li/div");
        System.out.println("Size of collection is:" + " " + caseTypeDropdownElements.size());
        for (int i = 0; i < caseTypeDropdownElements.size(); i++) {
            SelenideElement element = caseTypeDropdownElements.get(i);
            System.out.println(element.getText());
            if (element.getText().equalsIgnoreCase("Unsolicited")) {
                element.click();
                break;
            }
        }
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage clickOnPatientUse() {
        SelenideElement caseType = $x("//label[contains(text(),'Case Category')]/../div/input");
        caseType.shouldBe(visible, Duration.ofSeconds(10));
        caseType.click();
        sleep(2000);
        ElementsCollection caseTypeDropdownElements = $$x("//div[contains(@id,'listbox-id-') and contains(@role,'listbox')]/ul/li/div");
        for (int i = 0; i < caseTypeDropdownElements.size(); i++) {
            SelenideElement element = caseTypeDropdownElements.get(i);
            if (element.getText().equalsIgnoreCase("Spontaneous Named Patient Use")) {
                element.click();
                Selenide.sleep(5000);
                break;
            }
        }
        return UnifiedPageFactory.getIntakeSearchPage();

    }

    @Override
    public IIntakeSearchPage clickOnCompassionateUse() {
        SelenideElement clearButton = $x("//label[contains(text(),'Case Category')]/../div/input/../button");
        if (clearButton.isEnabled()) {
            clearButton.click();
        }
        SelenideElement caseType = $x("//label[contains(text(),'Case Category')]/../div/input");
        caseType.shouldBe(visible, Duration.ofSeconds(10));
        caseType.click();
        sleep(2000);
        ElementsCollection caseTypeDropdownElements = $$x("//div[contains(@id,'listbox-id-') and contains(@role,'listbox')]/ul/li/div");
        for (int i = 0; i < caseTypeDropdownElements.size(); i++) {
            SelenideElement element = caseTypeDropdownElements.get(i);
            if (element.getText().equalsIgnoreCase("Spontaneous Compassionate Use")) {
                element.click();
                Selenide.sleep(5000);
                break;
            }
        }
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyCaseCategory(String intakeNumber) {
        Selenide.sleep(5000);
        ElementsCollection listOFRows = $$x("//table/tbody/tr");
        for (int i = 1; i <= listOFRows.size(); i++) {
            SelenideElement element = $x("//table/tbody/tr[" + i + "]/th");
            String elementIntakeNumber = element.getText();
            if (elementIntakeNumber.equals(intakeNumber)) {
                SelenideElement element2 = $x("//table/tbody/tr[" + i + "]/td[5]");
                String elementCaseCategory = element2.getText();
                Assert.assertEquals("Spontaneous Named Patient Use", elementCaseCategory);
                break;
            }
        }
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyTextFieldShouldbeEmpty(String fieldname) {
        SelenideElement fieldnameElement = $x("//label[text()='" + fieldname + "']/..//input");
        Selenide.sleep(5000);
        fieldnameElement.scrollIntoView(true).shouldHave(empty);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyIntakeSearchPageIsLoaded() {
        waitForPageLoad();
        SelenideElement intakeSearchTab = $x("//div[@class=\"oneConsoleNav navexConsoleNav\"]//a[@title=\"Intake Search\"]");
        intakeSearchTab.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyIntakesInSearchResultsIgnoringOrder(List<String> expectedIntakes) {
        intakeRecordsTable.scrollIntoView(true);
        TimeUtils.tryWaitUntil(() -> listOfIntakesInSearchResults.size() > 0);
        List<String> actualIntakes = listOfIntakesInSearchResults.texts();
        Assert.assertTrue(actualIntakes.containsAll(expectedIntakes) && expectedIntakes.containsAll(actualIntakes), "Actual:" + actualIntakes.toString() + "but found" + expectedIntakes.toString());
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyIntakesIncludedInSearchResultsIgnoringOrder(List<String> expectedIntakes) {
        intakeRecordsTable.scrollIntoView(true);
        TimeUtils.tryWaitUntil(() -> listOfIntakesInSearchResults.size() > 0);
        List<String> actualIntakes = listOfIntakesInSearchResults.texts();
        Assert.assertTrue(actualIntakes.containsAll(expectedIntakes), "Actual: " + actualIntakes.toString() + ", but should be: " + expectedIntakes.toString());
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage waitUntilIntakeAddedToSnowflakeDB(String intakeNumber) {
        TimeUtils.tryWaitUntil(() -> !getIntakeJSON(intakeNumber).isBlank(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_L);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyThatDropdownContainsOptionAndSelect(String fieldname, String optionNane) {
        searchPagesComponent.verifyThatDropdownContainsOptionAndSelect(fieldname, optionNane);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage setValueToInputField(String section, String fieldLabel, String text) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(section, fieldLabel, text);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyReporterFirstName(String name) {
        String actual = searchPagesComponent.getFieldInputText(UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__REPORTER__NA.getLocalizedLabel());
        Assert.assertEquals(actual, name);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyReporterLastName(String name) {
        String actual = searchPagesComponent.getFieldInputText(UiSheetLabelsFromSnowflake_D_L.LAST_NAME__REPORTER__NA.getLocalizedLabel());
        Assert.assertEquals(actual, name);
        return UnifiedPageFactory.getIntakeSearchPage();
    }

    @Override
    public IIntakeSearchPage verifyReporterOrganisation(String organisation) {
        String actual = searchPagesComponent.getFieldInputText(UiSheetLabelsFromSnowflake_M_Z.ORGANIZATION_INSTITUTION__REPORTER__NA.getLocalizedLabel());
        Assert.assertEquals(actual, organisation);
        return UnifiedPageFactory.getIntakeSearchPage();
    }
}