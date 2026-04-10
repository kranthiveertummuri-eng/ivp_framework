package domain.web.pageobjects.pages.IntakeItem;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementNotFound;
import data.SystemProperties;
import data.constans.TestDates;
import data.constans.UIStrings;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.enums.salesforce.SfAppName;
import data.sobjectfields.CaseFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.IntakeComponentModel;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import utils.*;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.SystemProperties.CORE_PACKAGE;
import static data.SystemProperties.IN_PACKAGE;
import static data.constans.UIStrings.CASE_CATEGORY;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class IntakeItemCreation implements IIntakeItemCreation {

    private static final String sfURL = SystemProperties.getValue("sf_url");
    public static final String INTAKE_URL = sfURL + "lightning/o/" + IN_PACKAGE + "__Intake__c/list";
    public static final String NEWINTAKE_URL = sfURL + "lightning/o/" + IN_PACKAGE + "__Intake__c/new?count=1";
    public final static SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    //SelenideElement localReceiptDate_Txt = $x("//label[contains(text(),'" + LocalizationUtils.translate("Local Receipt Date") + "')]/ancestor::div[@class='customShow']//button[@title]");
    // SelenideElement centralReceiptDate_Txt = $x("//label[contains(text(),'" + LocalizationUtils.translate("Central Receipt Date") + "')]/ancestor::div[@class=\"customShow\"]//button[@title]");
    SelenideElement localReceiptDate_Txt = $x("//*[contains(text(),'" + LocalizationUtils.translate("Local Receipt Date") + "')]/../../following-sibling::* //input");
    SelenideElement centralReceiptDate_Txt = $x("//*[contains(text(),'" + LocalizationUtils.translate("Central Receipt Date") + "')]/../../following-sibling::* //input");

    SelenideElement localReceiptDate = $x("//*[text()='" + LocalizationUtils.translate("Local Receipt Date") + "']/parent::*//input");
    SelenideElement centralReceiptDate = $x("//*[text()='" + LocalizationUtils.translate("Central Receipt Date") + "']/parent::*//input");


    SelenideElement manufacturerReceiptDate_Txt = $x("(//label[contains(text(),'" + LocalizationUtils.translate("Manufacturer Receipt Date") + "')]/ancestor::div[@class=\"customShow\"]//button[@title])[1]");
    SelenideElement invalidJustificationOptionsList = parent.$x(".//div[contains(@id,'" + CORE_PACKAGE + "__Invalid_Case_Justification__c')]");
    //SelenideElement todaysDate_Lnk = parent.$x(".//button[@name='today']");
    SelenideElement todaysDate_Lnk = $x("//button[@name='today']");
    private final SelenideElement caseOverviewOverrideCSCB = $x(".//span[text()='Override Case Seriousness']/parent::label/following-sibling::div/span/input[contains(@name,'__Override_Case_Seriousness__c')]");
    private final SelenideElement caseOverviewOtherSerious = $x(".//span[text()='Other Serious']/parent::label/following-sibling::div/span/input[contains(@name,'" + CORE_PACKAGE + "__Other_Serious__c')]");
    private final SelenideElement caseOverviewNonSeriousCB = $x(".//span[text()='Non-Serious']/parent::label/following-sibling::div/span/input[contains(@name,'__Non_Serious__c')]");
    private final SelenideElement caseOverviewMedicallySignificantCB = $x(".//span[text()='Medically Significant']/parent::label/following-sibling::div/span/input[contains(@name,'Medically_Significant__c')]");
    private final SelenideElement significantICSRCB = $x(".//span[text()='Significant for ICSR Reporting']/ancestor::lightning-input//input[contains(@name,'Significant__c')]");
    SelenideElement defaultTab = $x(".//div[contains(@class, 'selectedListItem')]//a[contains(@title, '')]/span");
    SelenideElement changeOwnerParent = $("div.slds-modal__container ");
    SelenideElement searchOwner = changeOwnerParent.$x(".//input[contains(@class,'input')]");
    SelenideElement cancelBtn = changeOwnerParent.$x(".//span[contains(text(),'Cancel')]");
    SelenideElement submitBtn = changeOwnerParent.$$("button").find(or("submitOrSave", exactText("Submit"), exactText("change owner")));
    SelenideElement intakeSubmitButton = parent.$x(". //*[text()='Submit']");
    SelenideElement caseTab = $x("//div//a[contains(@title, 'Cases')]");
    SelenideElement intakeItemsTab = $x("//div//a[contains(@title, 'Intake Items')]");
    SelenideElement clickVersionAmendment = $x("//span[@class='slds-media__body customPadding'and contains(text(), 'Amendment')]");
    SelenideElement clickVersionNullification = $x("//span[@class='slds-media__body customPadding'and contains(text(), 'Nullification')]");
    SelenideElement selectCase = $x("//button[@title='Show Navigation Menu']");
    SelenideElement appLauncher = $x("//span[text()='App Launcher']");
    SelenideElement chooseCase = $x("//span[@class='slds-media__body']/span[text()='Cases']");
    SelenideElement searchCaseTxt = $x("//div//input[contains(@placeholder,'Search this list')]");
    SelenideElement allCasesTab = $x("//div//span[contains(text(),'All Cases')]");
    SelenideElement appMenu = $x("//div[@class='slds-icon-waffle']");
    SelenideElement caseProcessing = $x("//p[contains(text(),'Case Processing')]");
    SelenideElement caseProcessingApp = $x("//input[@placeholder='Search apps and items...']");
    SelenideElement cPLink = $x("//a[@data-label='Case Processing']");
    SelenideElement globalSearch = $x("//button[@class='slds-button slds-button_neutral search-button slds-truncate']");
    SelenideElement navMenu = $x(".//div[contains(@class, 'navexAppNavMenu')]//button");
    SelenideElement casesOption = $x("//a[@class='menuItem']//span[text()='Cases']");
    SelenideElement IntakeItemsOption = $x("//a[@class='menuItem']//span[text()='Intake Items']");
    SelenideElement changeOwnerBtn = $x("//div[contains(@title,'Change Owner')]");
    private final SelenideElement allCasesFromList = $x("(//span[text()='All Cases']/ancestor::a)[1]");
    private final SelenideElement recentlyViewedFromList = $x("(//span[text()='Recently Viewed']/ancestor::a)[1]");
    ElementsCollection searchCaseId = $$x(".//table//a[@target='_self']");
    private final SelenideElement workListDropdown = $x("//div[@class=\"slds-page-header__name-title\"]//span[contains(@class,'slds-page-header__title')]");
    SelenideElement localReceiptDate_Txtbox = $x("//label[text()='Local Receipt Date']/parent::lightning-input//input");
    SelenideElement centralReceiptDate_Txtbox = $x("//label[text()='Central Receipt Date']/parent::lightning-input//input");
    SelenideElement manufacturerReceiptDate_Txtbox = $x("(//label[text()='Manufacturer Receipt Date']/parent::lightning-input//input)[2]");
    SelenideElement invalidNoncaseDescriptionInputField = $x("//label[contains(text(),'Invalid / Non-case Description')]/..//input");
    SelenideElement caseClassificationDropdown = $x("//label[contains(text(),'Case Classification')]/following-sibling::div//input");
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(CaseFields.CASE_SOBJECT_NAME);
    SelenideElement threeLinesButton = $x("//button[contains(@name,'IVPBASE__CSR_Version__c_childForm')]");
    SelenideElement threeLinesCloseButtonPopUp = $x("//section[contains(@role,'alert')]//button[text()='" + LocalizationUtils.translate("Close") + "']");
    private final SelenideElement saveButton = $x(".//button[@title='" + LocalizationUtils.translate("Save") + "']");
    private final SelenideElement selectCaseCategory = $x("//select[contains(@name, 'Case_Category')]");
    private final SelenideElement selectCountry = $x("//select[contains(@name, 'Country_Of_Incidence')]");

    @Override
    public IIntakeItemCreation selectCaseType(String caseType) {
        getCaseProcessingComponents(parent, "Case Type", this).selectItem(caseType);
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    @Override
    public IIntakeItemCreation closethreeLinesButtonPopUp() {
        threeLinesCloseButtonPopUp
                .shouldBe(visible, Duration.ofSeconds(25)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    @Override
    public IIntakeItemCreation verifyErrorMessageForInitialFollowUpSection(String... dvcs) {
        Selenide.executeJavaScript("arguments[0].click();", threeLinesButton.shouldBe(visible, Duration.ofSeconds(20)));
        Selenide.sleep(2000);
        for (String dvc : dvcs)
            $x("//section[contains(@role,'alert')]//*[text()='" + dvc + "']")
                    .shouldBe(exist, Duration.ofSeconds(45));
        return CaseIntakePageFactory.getIntakeCreationPage();
    }


    @Override
    public IIntakeItemCreation selectCaseCategory(String caseCategory) {
        selectCaseCategory.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .selectOption(caseCategory);
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    @Override
    public IIntakeItemCreation verifyCaseCategoryValues(List value) {
        List<String> actualValues = new Select(selectCaseCategory).getOptions().stream().map(e->e.getText()).sorted().
                collect(Collectors.toList());
        System.out.println("expected Value"+value);
        System.out.println("actual Value"+actualValues);
        actualValues.remove(0);
        Assert.assertEquals(value,actualValues);
        return CaseIntakePageFactory.getIntakeCreationPage();

    }


    @Override
    public IIntakeItemCreation selectCountryOfIncidence(String countryOfIncidence) {
        selectCountry.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .selectOption(countryOfIncidence);
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    //For Local Receipt Date -> Date Format to Follow -> Aug 1, 2020
    //Selecting date as today's date
    @Override
    public IIntakeItemCreation setLocalReceiptDate(String localReceiptDate) {
//        fullViewEditComponent.setValueToInputField(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel(), localReceiptDate);
        localReceiptDate_Txt.shouldBe(visible).shouldBe(enabled);
        JavaScriptFunction.scrollIntoView(localReceiptDate_Txt);
        localReceiptDate_Txt.execute(jsClick());
        todaysDate_Lnk.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        SelenideElement okButton = $x("//button//span[text()='OK']");
        if (okButton.isDisplayed()) {
            try {
                okButton.shouldBe(visible).execute(jsClick());
                okButton.should(disappear);
            } catch (ElementNotFound e) {
                System.out.println("Popup with 'OK' button is not displayed: " + e.getMessage());
            }
        }
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    @Override
    public IIntakeItemCreation enterLocalReceiptDate(String date) {
        localReceiptDate_Txt.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .setValue(date)
                .sendKeys(Keys.TAB);
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    @Override
    public IIntakeItemCreation enterCentralReceiptDate(String date) {
        centralReceiptDate_Txt.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue(date)
                .sendKeys(Keys.TAB);

        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    //For Central Receipt Date -> Date Format to Follow -> Aug 1, 2020
    //Selecting date as today's date
    @Override
    public IIntakeItemCreation setCentralReceiptDate(String centralReceiptDate) {
//        fullViewEditComponent.setValueToInputField(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel(), centralReceiptDate);
        centralReceiptDate_Txt.shouldBe(visible).shouldBe(enabled);
        JavaScriptFunction.scrollIntoView(centralReceiptDate_Txt);
        centralReceiptDate_Txt.execute(jsClick());
        todaysDate_Lnk.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        SelenideElement okButton = $x("//button//span[text()='OK']");
        if (okButton.isDisplayed()) {
            try {
                okButton.shouldBe(visible).execute(jsClick());
                okButton.should(disappear);
            } catch (ElementNotFound e) {
                System.out.println("Popup with 'OK' button is not displayed: " + e.getMessage());
            }
        }

        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    @Override
    public IIntakeItemCreation setManufacturerReceiptDate(String ManufacturerReceiptDate) {
        JavaScriptFunction.scrollIntoView(manufacturerReceiptDate_Txt);
        manufacturerReceiptDate_Txt.shouldBe(visible).shouldBe(enabled);
        manufacturerReceiptDate_Txt.execute(jsClick());
        todaysDate_Lnk.execute(jsClick());
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    @Override
    public String getLocalReceiptDate() {
        localReceiptDate_Txt.shouldBe(visible, Duration.ofSeconds(10));
        return localReceiptDate_Txt.getAttribute("value");
    }

    @Override
    public String getCentralReceiptDate() {
        centralReceiptDate_Txt.shouldBe(visible, Duration.ofSeconds(10));
        return centralReceiptDate_Txt.getAttribute("value");
    }

    @Override
    public String getManufacturerReceiptDate() {
        manufacturerReceiptDate_Txt.shouldBe(visible, Duration.ofSeconds(10));
        return manufacturerReceiptDate_Txt.getAttribute("value");
    }

    @Override
    public IIntakeItemScreen saveIntakeItemPage() {
        fullViewEditComponent.clickOnSaveButton();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    public IIntakeItemScreen clickOnSaveButtonToVerifyDVC() {
        fullViewEditComponent.clickOnSaveButtonToVerifyDVC();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    public void waitUntilIntakePageSectionLoaded(String sectionName) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfSectionIsPresent(sectionName),
                TimeUtils.TIMEOUT_XXXL,
                TimeUtils.TIMEOUT_M);
    }

    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = $x("//*[text()='" + comboboxName + "']").parent().parent().parent().$x(".//input");
        comboboxInput.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(enabled, Duration.ofSeconds(30));
        JavaScriptFunction.scrollIntoView(comboboxInput);
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    // change owner
   /* @Override
    public IChangeOwnerOverlay searchOwner(String owner) {
        searchOwner.execute(jsClick());
        searchOwner.sendKeys(owner);
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }*/

    @Override
    public IChangeOwnerOverlay searchOwner(String owner) {
        searchOwner.execute(jsClick());
        searchOwner.sendKeys(owner);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }


    @Override
    public IChangeOwnerOverlay selectOwner(String owner) {
        searchOwner(owner);
        Selenide.sleep(2000);
        changeOwnerParent.$x(".//span[text()='" + owner + "']").shouldBe(Condition.visible, Duration.ofSeconds(10)).click();
        // waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IInboxItemRecordPage save() {
        submitBtn.shouldBe(exist, Duration.ofSeconds(35)).shouldBe(enabled).execute(jsClick());
        Selenide.sleep(5000);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage clickOnIntakeSubmitButton() {
        intakeSubmitButton.shouldBe(exist, Duration.ofSeconds(35)).shouldBe(enabled).execute(jsClick());
        Selenide.sleep(5000);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage clickOnsave() {
        saveButton.shouldBe(visible, Duration.ofSeconds(35)).shouldBe(enabled).execute(jsClick());
        Selenide.sleep(5000);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    // change owner from CP :: Chromium Team ::

    @Override
    public IIntakeItemCreation verifyCasesTab() {
        allCasesTab.shouldBe(visible, Duration.ofSeconds(40)).isDisplayed();
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

  /*  @Override
    public IIntakeItemCreation ClickOnCaseNumberTwice() {
        caseNumberTab.shouldBe(visible,Duration.ofSeconds(5)).execute(jsClick());
        Selenide.sleep(1000);
        caseNumberTab.shouldBe(visible,Duration.ofSeconds(5)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeCreationPage();
    }*/

    public IIntakeItemCreation changeOwnerUtility(String caseNumber, String owner, String version) {
        SelenideElement clickOnCNLink = $x("//span[text()='" + version + "']/ancestor::td/ancestor::tr/th//a[text()='" + caseNumber + "']");
        Selenide.sleep(5000);
        String appName = SfAppName.CASE_PROCESSING.getValue();
        GlobalHeader globalHeader = new GlobalHeader();
        globalHeader.openAppLauncherOnly();
        SelenideElement appInputField = $x("//input[contains(@placeholder,'Search apps')]");
        appInputField.shouldBe(visible, Duration.ofSeconds(10)).setValue(appName);
        appInputField.sendKeys(Keys.ENTER);
        Selenide.sleep(5000);
        defaultTab.shouldBe(visible, Duration.ofSeconds(25)).isDisplayed();
        if (!defaultTab.getText().contains("Cases")) {
            navMenu.shouldBe(visible, Duration.ofSeconds(5)).click();
            casesOption.shouldBe(visible, Duration.ofSeconds(10)).click();
        }
        caseTab.shouldBe(visible, Duration.ofSeconds(10)).click();
        Selenide.sleep(3000);
        workListDropdown.shouldBe(visible, Duration.ofSeconds(30)).click();
        Selenide.sleep(3000);
        //Commenting the below line as there are 2 All cases option in the dropdown of CP app
        allCasesFromList.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        // allCasesFromListNew.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(2000);
        JavaScriptFunction.waitForPageLoad();
        searchCaseTxt.shouldBe(visible, Duration.ofSeconds(30)).sendKeys(caseNumber);
        Selenide.sleep(1000);
        searchCaseTxt.sendKeys(Keys.ENTER);
        Selenide.sleep(3000);
        SelenideElement CaseNumberSort = $x("//span[@title='Case Number']");
        SelenideElement caseRecord = $x("//tbody/tr[1] //*[text()='" + caseNumber + "']");

        // verifyCasesTab();
        for (int i = 1; i < 4; i++) {
            if (searchCaseId.size() < 3) {
                break;
            } else {
                searchCaseTxt.clear();
                Selenide.sleep(3000);
                searchCaseTxt.shouldBe(visible, Duration.ofSeconds(10)).sendKeys(caseNumber);
                searchCaseTxt.pressEnter();

            }
        }
        for (int i = 0; i < 3; i++) {
            if (caseRecord.isDisplayed()) {
                break;
            }
            CaseNumberSort.execute(jsClick());
            Selenide.sleep(2000);
        }

        Selenide.sleep(10000);
        JavaScriptFunction.waitForPageLoad();
        SelenideElement changeOwner = $x("//span[text()='" + version + "']/ancestor::td/following-sibling::td//span[@class='slds-grid slds-grid--align-spread']/div/a");
        changeOwner.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        Selenide.sleep(500);
        SelenideElement el = $x("//span[text()='" + version + "']/ancestor::section/ancestor::div/ancestor::div/following-sibling::div//a[@role='menuitem' and @title='Change Owner']");
        el.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        Selenide.sleep(2000);
        searchOwner.execute(jsClick());
        searchOwner.clear();
        searchOwner.sendKeys(owner);
        Selenide.sleep(2000);
        SelenideElement element = $x("//*[@title='" + owner + "']");
        element.execute(jsClick());
        Selenide.sleep(1000);
        JavaScriptFunction.waitForPageLoad();
        Selenide.sleep(3000);
        submitBtn.shouldBe(visible, Duration.ofSeconds(15)).shouldBe(enabled).execute(jsClick());
        Selenide.sleep(10000);
        JavaScriptFunction.waitForPageLoad();
        for (int i = 0; i < 3; i++) {
            if (caseRecord.isDisplayed()) {
                break;
            }
            CaseNumberSort.execute(jsClick());
            Selenide.sleep(2000);
        }
        globalHeader.closeAllTabs();
        clickOnCNLink.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());

        Selenide.sleep(10000);
        actions().keyDown(Keys.CONTROL).sendKeys("e").keyUp(Keys.CONTROL).build().perform();
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    public IIntakeItemCreation changeOwnerUtilityInIntakePage(String caseNumber, String owner, String version) {
        SelenideElement clickOnCNLink = $x("//span[text()='" + version + "']/ancestor::td/ancestor::tr/th//a[text()='" + caseNumber + "']");
        Selenide.sleep(5000);
        String appName = SfAppName.CASE_INTAKE.getValue();
        GlobalHeader globalHeader = new GlobalHeader();
        globalHeader.openAppLauncherOnly();
        SelenideElement appInputField = $x("//input[contains(@placeholder,'Search apps')]");
        appInputField.shouldBe(visible, Duration.ofSeconds(10)).setValue(appName);
        appInputField.sendKeys(Keys.ENTER);
        Selenide.sleep(5000);
        defaultTab.shouldBe(visible, Duration.ofSeconds(25)).isDisplayed();
        if (!defaultTab.getText().contains("Cases")) {
            navMenu.shouldBe(visible, Duration.ofSeconds(5)).click();
            IntakeItemsOption.shouldBe(visible, Duration.ofSeconds(10)).click();
        }
        intakeItemsTab.shouldBe(visible, Duration.ofSeconds(10)).click();
        Selenide.sleep(3000);
        JavaScriptFunction.waitForPageLoad();
        JavaScriptFunction.waitForPageLoad();
        workListDropdown.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(2000);
        JavaScriptFunction.waitForPageLoad();
        recentlyViewedFromList.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(2000);
        JavaScriptFunction.waitForPageLoad();
        searchCaseTxt.shouldBe(visible, Duration.ofSeconds(30)).sendKeys(caseNumber);
        Selenide.sleep(1000);
        searchCaseTxt.sendKeys(Keys.ENTER);
        Selenide.sleep(3000);
        SelenideElement CaseNumberSort = $x("//span[@title='Intake Item #']");
        SelenideElement caseRecord = $x("//tbody/tr[1] //*[text()='" + caseNumber + "']");

        // verifyCasesTab();
        for (int i = 1; i < 4; i++) {
            if (searchCaseId.size() < 3) {
                break;
            } else {
                searchCaseTxt.clear();
                Selenide.sleep(3000);
                searchCaseTxt.shouldBe(visible, Duration.ofSeconds(10)).sendKeys(caseNumber);
                searchCaseTxt.pressEnter();

            }
        }
        for (int i = 0; i < 3; i++) {
            if (caseRecord.isDisplayed()) {
                break;
            }
            CaseNumberSort.execute(jsClick());
            Selenide.sleep(2000);
        }

        Selenide.sleep(5000);
        JavaScriptFunction.waitForPageLoad();
        SelenideElement changeOwner = $x("//td/following-sibling::td//span[@class='slds-grid slds-grid--align-spread']/div/a");
        changeOwner.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        Selenide.sleep(500);
        SelenideElement el = $x("//section/ancestor::div/ancestor::div/following-sibling::div//a[@role='menuitem' and @title='Change Owner']");
        el.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        Selenide.sleep(2000);
        searchOwner.execute(jsClick());
        searchOwner.clear();
        searchOwner.sendKeys(owner);
        Selenide.sleep(2000);
        SelenideElement element = $x("//*[@title='" + owner + "']");
        element.execute(jsClick());
        Selenide.sleep(1000);
        JavaScriptFunction.waitForPageLoad();
        Selenide.sleep(3000);
        submitBtn.shouldBe(visible, Duration.ofSeconds(15)).shouldBe(enabled).execute(jsClick());
        Selenide.sleep(10000);
        JavaScriptFunction.waitForPageLoad();
        for (int i = 0; i < 3; i++) {
            if (caseRecord.isDisplayed()) {
                break;
            }
            CaseNumberSort.execute(jsClick());
            Selenide.sleep(2000);
        }
        globalHeader.closeAllTabs();
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    public IIntakeItemCreation changeOwnerUtilityInCaseProcessingPage(String caseNumber, String owner, String version) {
        SelenideElement clickOnCNLink = $x("//span[text()='" + version + "']/ancestor::td/ancestor::tr/th//a[text()='" + caseNumber + "']");
        SelenideElement allCases = $x("(//span[text()='All Cases']/ancestor::a)[1]");
        Selenide.sleep(5000);
        JavaScriptFunction.waitForPageLoad();
        String appName = SfAppName.CASE_PROCESSING.getValue();
        GlobalHeader globalHeader = new GlobalHeader();
        globalHeader.openAppLauncherOnly();
        SelenideElement appInputField = $x("//input[contains(@placeholder,'Search apps')]");
        appInputField.shouldBe(visible, Duration.ofSeconds(10)).setValue(appName);
        appInputField.sendKeys(Keys.ENTER);
        Selenide.sleep(5000);
        defaultTab.shouldBe(visible, Duration.ofSeconds(25)).isDisplayed();
        if (!defaultTab.getText().contains("Cases")) {
            navMenu.shouldBe(visible, Duration.ofSeconds(5)).click();
            IntakeItemsOption.shouldBe(visible, Duration.ofSeconds(10)).click();
        }
        caseTab.shouldBe(visible, Duration.ofSeconds(10)).click();
        Selenide.sleep(3000);
        JavaScriptFunction.waitForPageLoad();
        JavaScriptFunction.waitForPageLoad();
        workListDropdown.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(2000);
        JavaScriptFunction.waitForPageLoad();
        allCases.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(2000);
        JavaScriptFunction.waitForPageLoad();
        searchCaseTxt.shouldBe(visible, Duration.ofSeconds(30)).sendKeys(caseNumber);
        Selenide.sleep(1000);
        searchCaseTxt.sendKeys(Keys.ENTER);
        Selenide.sleep(3000);
        SelenideElement CaseNumberSort = $x("//span[@title='Case Number']");
        SelenideElement caseRecord = $x("//tbody/tr[1] //*[text()='" + caseNumber + "']");

        // verifyCasesTab();
        for (int i = 1; i < 4; i++) {
            if (searchCaseId.size() < 3) {
                break;
            } else {
                searchCaseTxt.clear();
                Selenide.sleep(3000);
                searchCaseTxt.shouldBe(visible, Duration.ofSeconds(10)).sendKeys(caseNumber);
                searchCaseTxt.pressEnter();

            }
        }
        for (int i = 0; i < 3; i++) {
            if (caseRecord.isDisplayed()) {
                break;
            }
            CaseNumberSort.execute(jsClick());
            Selenide.sleep(2000);
        }

        Selenide.sleep(5000);
        JavaScriptFunction.waitForPageLoad();
        SelenideElement changeOwner = $x("//td/following-sibling::td//span[@class='slds-grid slds-grid--align-spread']/div/a");
        changeOwner.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        Selenide.sleep(500);
        SelenideElement el = $x("//section/ancestor::div/ancestor::div/following-sibling::div//a[@role='menuitem' and @title='Change Owner']");
        el.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        Selenide.sleep(2000);
        searchOwner.execute(jsClick());
        searchOwner.clear();
        searchOwner.sendKeys(owner);
        Selenide.sleep(2000);
        SelenideElement element = $x("//*[@title='" + owner + "']");
        element.execute(jsClick());
        Selenide.sleep(1000);
        JavaScriptFunction.waitForPageLoad();
        Selenide.sleep(3000);
        submitBtn.shouldBe(visible, Duration.ofSeconds(15)).shouldBe(enabled).execute(jsClick());
        Selenide.sleep(10000);
        JavaScriptFunction.waitForPageLoad();
        for (int i = 0; i < 3; i++) {
            if (caseRecord.isDisplayed()) {
                break;
            }
            CaseNumberSort.execute(jsClick());
            Selenide.sleep(2000);
        }
        globalHeader.closeAllTabs();
        clickOnCNLink.execute(jsClick());
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    public IIntakeItemCreation selectDropdownOption(SelenideElement parent, String dropdownName, String dropdownOptionName) {
        SelenideElement dropdownInputField = parent.$x(".//label[text()='" + dropdownName + "']/..//input");
        dropdownInputField.shouldBe(visible, Duration.ofSeconds(40)).click();
        SelenideElement dropdownOption = parent.$$x(".//label[text()='" + dropdownName + "']/ancestor::div[@role='combobox']//span[text()='" + dropdownOptionName + "']").find(exactText(dropdownOptionName));
        dropdownOption.shouldBe(visible, Duration.ofSeconds(40)).click();
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

    @Override
    public IIntakeItemScreen createBasicIntake() {
        selectCaseType(CaseTypeSnowflake.UNSOLICITED.getLabelLocalized())
                .selectCaseCategory(CaseCategorySnowflake.SPONTANEOUS.getLabelLocalized())
                .selectCountryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .setLocalReceiptDate(TestDates.PASTDATE)
                .setCentralReceiptDate(TestDates.PASTDATE)
                .saveIntakeItemPage();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemCreation fillFields(IntakeComponentModel intakeModel) {
        if (intakeModel.getCaseType() != null) {
            selectCaseType(intakeModel.getCaseType());
        }
        if (intakeModel.getCaseCategory() != null) {
            selectCaseCategory(intakeModel.getCaseCategory());
        }
        if (intakeModel.getCountryOfIncidence() != null) {
            if (intakeModel.getCountryOfIncidence().isEmpty()) {
                fullViewEditComponent.setValueToInputField(LocalizationUtils.translate("Country Of Incidence"), "");
            } else {
                selectCountryOfIncidence(intakeModel.getCountryOfIncidence());
            }
        }
        if (intakeModel.getLocalReceiptDate() != null) {
            enterLocalReceiptDate(DateUtil.convertToDateCommaFormat(intakeModel.getLocalReceiptDate()));
        }
        if (intakeModel.getCentralReceiptDate() != null) {
            enterCentralReceiptDate(DateUtil.convertToDateCommaFormat(intakeModel.getCentralReceiptDate()));
        }
        return CaseIntakePageFactory.getIntakeCreationPage();
    }

}
