package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import data.constans.UIStrings;
import data.enums.caseintake.DuplicateSearchResultColumns;
import data.enums.caseintake.TableColumns;
import data.picklists.Section;
import data.sobjectfields.CSRVersionFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.components.SearchPagesComponent;
import domain.web.pageobjects.overlays.IntakeForm.ICreateNewCasePopup;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import utils.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.constans.UIStrings.ALL_REFERENCE_IDS_FROM_INTAKE_ITEM_ARE_INCLUDED_IN_SEARCH_CRITERIA;
import static utils.JSONUtils.getCaseJSON;
import static utils.JavaScriptFunction.*;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.SeleniumUtils.SCROLL_TO_TOP;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class DuplicateSearchPage extends AbstractPage implements IDuplicateSearchPage {
    int timeout = 50;
    SelenideElement parent = $x("//div[./div/article[contains(@class, 'DuplicateSearchScreen')]]");
    SelenideElement searchParametersGrid = parent.$x(".//div[contains(@class,'slds-grid slds-wrap slds-p-horizontal')]");
    SelenideElement createNewCaseButton = parent.$$("button").findBy(text("Create New Case"));
    SelenideElement duplicateSearchTitle = $x("//span[text()='Duplicate Search']");
    SelenideElement searchButton = parent.$x(".//button[text()='" + LocalizationUtils.translate("Search") + "']");

    SelenideElement searchButton1 = $x("//button[normalize-space()='Search']");
    SelenideElement clearAllButton = parent.$$("button").findBy(text("Clear All"));
    SelenideElement clearAllButtonForDupSearch = $x("//button[contains(text(),'" + LocalizationUtils.translate("Clear All") + "')]");

    SelenideElement caseOverviewParent = parent.$$("span").findBy(text("Case Overview"));
    // SelenideElement blankAgeorAgeUnitMessageHeading = $x(".//span[contains(@class,'toastMessage') and contains(text(),'Age and Age Units')]");
    SelenideElement blankAgeorAgeUnitMessage = $x(".//span[contains(text(),'Please provide both patients Age and Age Units to perform search')]");
    SelenideElement blankToastMessage = $x(".//*[contains(text(),'To proceed with Simple Search, enter data in any one of the Fields.')]");
    ElementsCollection listOfCaseCategory = $$x(".//label[contains(text(), 'Case Category')]//ancestor::div[@data-id='resultBox']//ul/li");
    SelenideElement caseCategory_Txt = parent.$$("label").findBy(text("Case Category")).parent().$x(".//input");
    SelenideElement caseOverviewManufacturerReceiptDate_Txt = caseOverviewParent.$x(".//label[contains(text(),'Manufacturer Receipt Date')]/..//input");
    SelenideElement caseCategoryClearButton = caseOverviewParent.$$("label").findBy(text("Case Category")).parent().$x(".//button[@title='Clear']");
    SelenideElement caseType_Txt = parent.$$("label").findBy(text("Case Type")).parent().$x(".//input");
    SelenideElement caseTypeValue = parent.$x(".//span[text()='Case Type']/..//lightning-formatted-text");
    SelenideElement caseTypeClearButton = caseOverviewParent.$$("label").findBy(text("Case Type")).parent().$x(".//button[@title='Clear']");
    SelenideElement countryOfIncidence_Txt = caseOverviewParent.$$("label").findBy(text("Country Of Incidence")).parent().$x(".//input");
    SelenideElement countryOfIncidenceClearButton = caseOverviewParent.$$("label").findBy(text("Country Of Incidence")).parent().$x(".//button[@title='Clear']");
    SelenideElement date_Txt = $x(".//label[contains(text(),'Local Receipt Date')]/..//input");
    SelenideElement time_Txt = caseOverviewParent.$$("label").findBy(text("Time")).parent().$x(".//input");
    SelenideElement referencesParent = parent.$$("div").findBy(text(LocalizationUtils.translate("References")));
    SelenideElement referenceId_Txt = referencesParent.$$("label").findBy(text("Reference Id")).parent().$x(".//input");
    SelenideElement referenceTypeClearButton = referencesParent.$$("label").findBy(text("Type")).parent().$x(".//button[@title='Clear']");
    SelenideElement referenceIVPCaseID = referencesParent.$$("label").findBy(exactText(LocalizationUtils.translate("Case Number"))).parent().$x(".//input");
    SelenideElement proceedToMerge = $x("//lightning-base-combobox-item[@id='combobox-button-1301-2-1301']");
    SelenideElement reporterParent = parent.$$("div").findBy(text(LocalizationUtils.translate("Reporter")));
    SelenideElement reporterFirstName_Txt = parent.$x(".//lightning-primitive-input-simple[.//label[text()='" + LocalizationUtils.translate("First Name") + "']]//input");
    SelenideElement reporterLastName_Txt = parent.$x(".//lightning-primitive-input-simple[.//label[text()='" + LocalizationUtils.translate("Last Name") + "']]//input");
    SelenideElement reporterOrganizationTxt = parent.$x(".//lightning-primitive-input-simple[.//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.ORGANIZATION_INSTITUTION__REPORTER__NA.getLocalizedLabel() + "']]//input");
    //SelenideElement simpleSearch_Chkbox = parent.$$("label").findBy(text("Simple Search")).parent().$x(".//input");
    SelenideElement simpleSearch_Chkbox = parent.$$("label").findBy(text(LocalizationUtils.translate("Simple Search"))).parent().$x(".//span");
    SelenideElement includeInvalidCases_Chkbox = parent.$$("label").findBy(text("Include Invalid Cases")).parent().$x(".//input");
    SelenideElement potentialDuplicatesParent = $("article." + SystemProperties.IN_PACKAGE + "DuplicateSearchResult");
    SelenideElement compareButton = potentialDuplicatesParent.$$("button").findBy(text("Compare"));
    SelenideElement potentialDuplicatesCaseNumber = potentialDuplicatesParent.$x(".//tbody//tr[1]//th[2]//lightning-formatted-text");
    SelenideElement potentialDuplicatesNotFoundParent = $("div.slds-card.slds-p-vertical_small." + SystemProperties.IN_PACKAGE + "DuplicateSearchResult");
    SelenideElement potentialDuplicatesNotFound = potentialDuplicatesNotFoundParent.$x(".//h1[text()='Potential duplicates are not found']");
    SelenideElement potentialDuplicates = potentialDuplicatesParent.$x(".//tr");
    SelenideElement potentialDuplicatesNoResult = $x(".//h1[text()='Potential duplicates are not found']");
    SelenideElement productParent = parent.$$("div").findBy(text("Product"));
    SelenideElement productName_Txt = parent.$$("label").findBy(text("Product Name")).parent().$x(".//select");
    SelenideElement productNameFirstText = productParent.$$("label").findBy(text("Product Name")).parent().$x("(.//option)[1]");
    SelenideElement genericName_Txt = parent.$$("label").find(text("Generic Name")).parent().$x(".//input");
    SelenideElement percentageResult_Txt = potentialDuplicatesParent.$x(".//tr[1]//th[3]//lightning-formatted-text");
    SelenideElement eventParent = parent.$$("div").findBy(text("Event"));
    SelenideElement eventAsReported_Txt = parent.$$("label").findBy(text("Event as Reported")).parent().$x(".//select");
    SelenideElement eventAsReportedFirstText = eventParent.$$("label").findBy(text("Event as Reported")).parent().$x("(.//option)[1]");
    SelenideElement pt_Txt = parent.$x(".//label[text()='PT']//following::input[1]");
    SelenideElement eventDate_Txt = eventParent.$$("label").findBy(text("Start Date")).parent().$x(".//input");
    SelenideElement patientParent = parent.$x(".//span[text()='Patient']//ancestor::div[contains(@class,'slds-is-open')]");

    SelenideElement patientAge_Txt = patientParent.$$("label").findBy(text("Age at Onset")).parent().$x(".//input");
    SelenideElement patientAgeUnit_Txt = parent.$$("label").findBy(text("Unit")).parent().$x(".//input");

    SelenideElement patientAgeUnitClearButton = patientParent.$$("label").findBy(text("Unit")).parent().$x(".//button[@title='Clear']");
    SelenideElement createNewCaseErrorMessage = $("div.slds-theme--error").$("span.toastMessage.forceActionsText");
    SelenideElement invalidCasePopUpMessage = $x("//h2[text()='This is an Invalid Case. Do you wish to continue?']");
    SelenideElement includeAllReferencesMessage = $x("//div[text()='" + ALL_REFERENCE_IDS_FROM_INTAKE_ITEM_ARE_INCLUDED_IN_SEARCH_CRITERIA + "']");
    SelenideElement invalidCaseOKButton = $x("//button[text()='OK']");
    SelenideElement cancelButton = $x("//button[text()='Cancel']");

    SelenideElement invalidCaseCancelButton = $x("//button[text()='Cancel']");
    SelenideElement deleteCasePopUpMessage = $x("//h2[text()='This is a Deleted Case, case comparison screen will be launched in read-only mode. Do you wish to continue?']");
    SelenideElement deleteCaseOKButton = $x("//button[text()='OK']");
    SelenideElement deleteCaseCancelButton = $x("//button[text()='Cancel']");

    SelenideElement compareButtonDupSearch = parent.$x(".//button[normalize-space()='" + LocalizationUtils.translate("Compare") + "']");
    //Literature Section Fields
    private final SelenideElement literatureAuthor_Txt = parent.$$("label").findBy(text("Author")).parent().$x(".//input");
    private final SelenideElement literatureTitle_Txt = parent.$$("label").findBy(text("Title")).parent().$x(".//input");
    private final SelenideElement literatureJournal_Txt = parent.$$("label").findBy(text("Journal")).parent().$x(".//input");
    private final SelenideElement literatureYear_Txt = parent.$$("label").findBy(text("Year")).parent().$x(".//input");
    private final SelenideElement literatureVolume_Txt = parent.$$("label").findBy(text("Volume")).parent().$x(".//input");
    private final SelenideElement literatureDigitalObjectIdentifier_Txt = parent.$$("label").findBy(text("Digital Object Identifier")).parent().$x(".//input");
    private final SelenideElement literaturePages_Txt = parent.$$("label").findBy(text("Pages")).parent().$x(".//input");
    SelenideElement potentialDuplicatesCaseNumberList = potentialDuplicatesParent.$x(".//tbody//tr//th[2]//lightning-formatted-text");
    SelenideElement percentageOfMatchedCase = potentialDuplicatesParent.$x(".//tbody/tr[1]/th[4]/div[1]/lightning-formatted-text[1]");
    SelenideElement InclusionCriteria_Txt = potentialDuplicatesParent.$x(".//tbody/tr[1]/th[5]/div[1]/lightning-formatted-text[1]");
    SelenideElement PatientID_Txt = potentialDuplicatesParent.$x(".//tbody/tr[1]/th[13]/div[1]/lightning-formatted-text[1]");
    SelenideElement CaseCategory_Txt = potentialDuplicatesParent.$x(".//tbody/tr[1]/th[14]/div[1]/lightning-formatted-text[1]");
    SelenideElement caseCategoryValue = parent.$x(".//span[text()='Case Category']/..//lightning-formatted-text");
    SelenideElement includeMappedCategories_Chkbox = parent.$x(".//input[@name=\"includeMappedCategories\"]");
    SelenideElement includeMappedCategories_Chkbox_DEVA = $x("//input[@name='includeMappedCategories']");
    SelenideElement caseNumberColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Case number']");
    SelenideElement percentageResultColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Percentage Result']");
    SelenideElement inclusionCriteriaColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Inclusion Criteria']");
    SelenideElement initialReceiptDateColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Initial Receipt date']");
    SelenideElement primaryReporterCountryColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Primary Reporter Country']");
    SelenideElement primaryEventColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Primary Event']");
    SelenideElement primaryProductColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Primary Product']");
    SelenideElement primaryReporterColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Primary Reporter']");
    SelenideElement organizationColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Organization/Institution']");
    SelenideElement institutionIDColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Institution ID']");
    SelenideElement patientIDColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Patient ID']");
    SelenideElement patientInitialsColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Patient Initials']");
    SelenideElement caseCategoryColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Case Category']");
    SelenideElement projectIDColumnHeader = potentialDuplicatesParent.$x(".//div[@title='Project ID']");

    SelenideElement today_lnk = $x("//button[text()='Today']");
    SelenideElement LocalReceiptDate_DatePicker = $x("(//a[@class='datePicker-openIcon display'])[1]");
    SelenideElement patientDateOfBirthInput = $x("//*[text()='Date of Birth']/following-sibling::div/input");
    SelenideElement eventStartDate_txt = $x("//*[text()='Start Date']/following-sibling::div/input");

    //Study section
    SelenideElement protocolID = $x("//label[text()='" + LocalizationUtils.translate("Protocol ID") + "']//parent::*//input");
    SelenideElement PrimaryReporter_Txt = potentialDuplicatesParent.$x(".//tbody/tr[1]/th[10]/div[1]/lightning-formatted-text[1]");
    SelenideElement PrimaryEvent_Txt = potentialDuplicatesParent.$x(".//tbody/tr[1]/th[8]/div[1]/lightning-formatted-text[1]");
    SelenideElement PrimaryProduct_Txt = potentialDuplicatesParent.$x(".//tbody/tr[1]/th[9]/div[1]/lightning-formatted-text[1]");
    SelenideElement PrimaryReporter_TxtPM = potentialDuplicatesParent.$x(".//lightning-formatted-text[contains(text(),'Mennon')]");
    SelenideElement PrimaryEvent_TxtPM = potentialDuplicatesParent.$x(".//lightning-formatted-text[contains(text(),'Rash')]");
    SelenideElement PrimaryProduct_TxtPM = potentialDuplicatesParent.$x(".//lightning-formatted-text[contains(text(),'PdM UAT Investigational Drug 1 JP')]");
    SelenideElement includeDeletedCasesCheckbox = parent.$$("label").findBy(text("Include Deleted Cases")).parent().$x(".//span");
    SelenideElement includeAllReferencesCheckbox = parent.$x(".//lightning-primitive-input-checkbox[.//label//*='" + LocalizationUtils.translate(UIStrings.INCLUDE_ALL_REFERENCES) + "']//input");
    ElementsCollection headerColumns = potentialDuplicatesParent.$$x(".//thead//tr//th[@role=\"columnheader\"]//span[2]");
    SelenideElement potentialDuplicatesParentGrid = $x("//article[contains(@class,'" + SystemProperties.IN_PACKAGE + "DuplicateSearchResult')]");
    SelenideElement searchResultsButton = parent.$x(".//button[.//text()='Search Filters']");
    SelenideElement viewAllItems = $x("//article[contains(@class,'DuplicateSearchResult')]//span[text()='View all items']");
    SelenideElement duplicateCaseDetectionHeader = $x("//span[text()='" + UIStrings.DUPLICATE_CASE_DETECTION + "']");
    SelenideElement filtersSection = parent.$x(".//div[./h3/button]");
    SelenideElement expandFilters = parent.$x(".//h3/button");
    IIntakeItemScreen intakeItemScreen = CaseIntakePageFactory.getIntakeScreenPage();
    FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);
    OverlaysComponent overlaysComponent = new OverlaysComponent(parent);
    SearchPagesComponent searchPagesComponent = new SearchPagesComponent(parent);

    @Override
    public ICaseComparisonPage proceedPotentialDuplicateComparison() {
        invalidCaseOKButton.click();
        waitForSpinnerToDisappear();
        cancelButton.shouldBe(visible, Duration.ofSeconds(90)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickPotentialDuplicateCompareButton() {
        compareButtonDupSearch.shouldBe(visible, Duration.ofSeconds(90)).scrollIntoView(true);
        compareButtonDupSearch.execute(jsClick());
        cancelButton.shouldBe(visible, Duration.ofSeconds(90)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    public ICreateNewCasePopup clickOnCreateNewCaseButon() {
        waitForSpinnerToDisappear();
        createNewCaseButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        Selenide.sleep(10000);
        JavaScriptFunction.scrollIntoView(createNewCaseButton);
        createNewCaseButton.click();
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public IDuplicateSearchPage cancelPotentialDuplicateComparison() {
        cancelButton.click();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }


    public IDuplicateSearchPage clickOnClearAllButton() {
        waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        /*SelenideElement popupMessage = $x("//h2[text()='There is an update to the record. System will close the Screen.']");
        if (popupMessage.isDisplayed()) {
            popupMessage.parent().$x(".//button").shouldBe(visible).click();
        }*/
        //clearAllButtonForDupSearch.scrollIntoView(true);
        JavaScriptFunction.waitForPageLoadNew();
        clearAllButtonForDupSearch.shouldBe(visible, Duration.ofSeconds(10)).scrollIntoView(true).execute(jsClick());
        JavaScriptFunction.waitForPageLoadNew();
        Selenide.sleep(3000);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCreateNewCaseButtonEnabled() {
        createNewCaseButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyDuplicateSearchTitle() {
        duplicateSearchTitle.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }


    @Override
    public IDuplicateSearchPage checkSimpleSearchCheckbox() {
        simpleSearch_Chkbox.shouldBe(visible, Duration.ofSeconds(1200)).shouldBe(enabled, Duration.ofSeconds(1200));
        if (!(simpleSearch_Chkbox.isSelected())) {
            JavaScriptFunction.scrollIntoView(simpleSearch_Chkbox);
            simpleSearch_Chkbox.execute(jsClick());
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage checkIncludeInvalidCasesCheckbox() {
        includeInvalidCases_Chkbox.shouldBe(visible, Duration.ofSeconds(60)).execute(jsClick());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyIncludeInvalidCasesCheckbox() {
        includeInvalidCases_Chkbox.scrollIntoView(true).shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage uncheckSimpleSearchCheckbox() {
        simpleSearch_Chkbox.shouldBe(visible, Duration.ofSeconds(1200)).shouldBe(enabled, Duration.ofSeconds(1200));
        if ((simpleSearch_Chkbox.isSelected())) {
            JavaScriptFunction.scrollIntoView(simpleSearch_Chkbox);
            simpleSearch_Chkbox.execute(jsClick());
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage clickOnSearchButton() {
        waitForPageLoadNew();
        searchButton.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled, TimeUtils.TIMEOUT_XXL).scrollIntoView(true);
        searchButton.execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage clickOnSearchButtonUntilCaseIsPresent(String caseNumber) {

        for (int i = 0; i < 20; i++) {
            clickOnSearchButton();
            if (!searchPagesComponent.getResultGridColumnValue(caseNumber, DuplicateSearchResultColumns.CASE_STATUS.getValue()).isEmpty()) {
                break;
            }
            TimeUtils.waitABit(TimeUtils.TIMEOUT_XL);
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage clickOnSearchButtonAndVerifyToastMessage(String message) {
        waitForPageLoadNew();
        searchButton.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled, TimeUtils.TIMEOUT_XXL).scrollIntoView(true);
        searchButton.execute(jsClick());
        verifyToasterMessage(message);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }
    /*@Override
    public IDuplicateSearchPage clickOnSearchButtonTesting() {
        searchButton.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(enabled, Duration.ofSeconds(50))
                .scrollIntoView(true);
        searchButton.execute(jsClick());
        waitForSpinnerToDisappear();
        checkForPotentialDuplicatesFound();
        return UnifiedPageFactory.getDuplicateSearchOverlay();
    }*/

    /*private boolean checkForPotentialDuplicatesFound() {
        Boolean potentialDuplicatesFound=false;
        int count = 5;
        while(count<=5){
            try{
                waitForPageLoad();
                SelenideElement compareButtonDupSearch = $x("//button[normalize-space()='Compare']");
                if (compareButtonDupSearch.isDisplayed()) {
                    potentialDuplicatesFound = true;
                    break;
                } else {
                    Wait waitForPotentialDuplicatesToBeDisplayed = new FluentWait(WebDriverRunner.getWebDriver())
                            .withTimeout(Duration.ofSeconds(30))
                            .pollingEvery(Duration.ofSeconds(5))
                            .ignoring(ElementNotFound.class);
                    waitForPotentialDuplicatesToBeDisplayed.until(ExpectedConditions.visibilityOf(compareButtonDupSearch));
                    searchButton.scrollIntoView(true);
                    searchButton.execute(jsClick());
                    waitForSpinnerToDisappear();
                }
                break;

            } catch (Exception e) {
                e.printStackTrace();
            }
            System.out.println("increment count");
            count++;
        }
        System.out.println("Potential duplicates found flag value is-->" + " " + potentialDuplicatesFound);
        return potentialDuplicatesFound;
    }*/

    @Override
    public ICaseComparisonPage clickOnCompareButton() {
        Selenide.sleep(30000);
        compareButtonDupSearch.scrollIntoView(true)
                .shouldBe(visible, TimeUtils.TIMEOUT_XXL)
                .shouldBe(enabled, TimeUtils.TIMEOUT_XXL);
        compareButtonDupSearch.execute(jsClick());
        WaitUtils.waitForSpinnerToDisappear();
//        $x("//div[@class='case-compare-background']").shouldBe(visible, Duration.ofSeconds(200));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnCompareButtonForInvalidCase() {
        Selenide.sleep(30000);
        compareButtonDupSearch.shouldBe(visible, Duration.ofSeconds(90)).scrollIntoView(true);
        compareButtonDupSearch.execute(jsClick());
        if (invalidCasePopUpMessage.shouldBe(visible, Duration.ofSeconds(20)).isDisplayed()) {
            invalidCaseOKButton.shouldBe(visible, Duration.ofSeconds(20)).click();
        }
        WaitUtils.waitForSpinnerToDisappear();
        $x("//div[@class='case-compare-background']").shouldBe(visible, Duration.ofSeconds(200));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public String getPotentialDuplicatesCaseNumber() {
        potentialDuplicatesCaseNumber.shouldBe(visible, Duration.ofSeconds(20));
        return potentialDuplicatesCaseNumber.getText();
    }

    @Override
    public IDuplicateSearchPage verifyNoCasesMatchedMessageDisplay() {
        potentialDuplicatesNotFound.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(visible);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage workflowStatusSimpleSearch(String statusToSearch) {
        //   selectItem(caseOverviewParent, ".//label[text()='Workflow Status']", statusToSearch);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }


    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = $x("//label[text()='" + comboboxName + "']").parent().parent().parent().$x(".//input");
        comboboxInput.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(enabled, Duration.ofSeconds(30));
        JavaScriptFunction.scrollIntoView(comboboxInput);
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    @Override
    public IDuplicateSearchPage verifyPotentialDuplicatesFound() {
        potentialDuplicates.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(200));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPotentialDuplicatesNotFound() {
        potentialDuplicatesNoResult.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(30));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifySearchResultsNotDisplayed() {
        potentialDuplicatesParent.shouldNotBe(visible, Duration.ofSeconds(30));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeCaseCategory() {
        if (caseCategoryClearButton.isDisplayed()) {
            caseCategoryClearButton.click();
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeCaseType() {
        if (caseTypeClearButton.isDisplayed()) {
            caseTypeClearButton.click();
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeLocalReceiptDate() {
        date_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        date_Txt.clear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeCountryOfIncidence() {
        if (countryOfIncidenceClearButton.isDisplayed()) {
            countryOfIncidenceClearButton.click();
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removePatientAge() {
        patientAge_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        patientAge_Txt.clear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removePatientAgeUnit() {
        if (patientAgeUnitClearButton.isDisplayed()) {
            patientAgeUnitClearButton.click();
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillReporterFirstName(String FirstName) {
        reporterFirstName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        reporterFirstName_Txt.clear();
        reporterFirstName_Txt.setValue(FirstName);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeReporterFirstName() {
        reporterFirstName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        reporterFirstName_Txt.clear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillReporterLastName(String LastName) {
        reporterLastName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        reporterLastName_Txt.clear();
        reporterLastName_Txt.setValue(LastName);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeReporterLastName() {
        reporterLastName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        reporterLastName_Txt.clear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillEventAsReported(String eventAsReported) {
        searchPagesComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_D_L.EVENT_AS_REPORTED__EVENT__EVENT_INFORMATION.getLocalizedLabel(), eventAsReported);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillEventPT(String eventPT) {
        searchPagesComponent.setValueToInputField(Section.EVENT.getValue(), UIStrings.PT, eventPT);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillIVPCaseID(String IVPCaseID) {
        referenceIVPCaseID.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).setValue(IVPCaseID);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillCaseNumber(String caseNumber) {
        referenceIVPCaseID.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled).setValue(caseNumber);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage selectProductName(String productName) {
        Select select = new Select(productName_Txt);
        select.selectByVisibleText(productName);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyGenericName(String expectedGenericName) {
        genericName_Txt.shouldBe(visible, Duration.ofSeconds(10));
        genericName_Txt.shouldHave(attribute("value", expectedGenericName));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPercentageResult(String percentageResult) {
        percentageResult_Txt.shouldBe(visible, Duration.ofSeconds(10));
        percentageResult_Txt.shouldHave(attribute("value", percentageResult));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage selectEventAsReported(String eventAsReported) {
        JavaScriptFunction.scrollIntoView(eventAsReported_Txt);
        eventAsReported_Txt.click();
        Select select = new Select(eventAsReported_Txt);
        select.selectByVisibleText(eventAsReported);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPT(String expectedPT) {
        pt_Txt.shouldBe(visible, Duration.ofSeconds(10));
        pt_Txt.shouldHave(attribute("value", expectedPT));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifySearchButtonIsEnabled() {
        searchButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCompareButtonIsEnabled() {
        compareButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyProductNameFirstRecord(String ProductName) {
        productNameFirstText.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(text(ProductName));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyEventAsReportedFirstRecord(String EventAsReported) {
        eventAsReportedFirstText.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(text(EventAsReported));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyReporterFirstNameFirstRecord(String ReporterFirstName) {
        reporterFirstName_Txt.shouldHave(attribute("value", ReporterFirstName));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCreateNewCaseError(String messageToVerify) {
        createNewCaseErrorMessage.shouldHave(text(messageToVerify));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyLiteratureSectionFieldsDisplayed() {
        //Scroll to Literature Section
        JavaScriptFunction.scrollIntoView(literatureAuthor_Txt);

        //Verify Literature Author is displayed
        literatureAuthor_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        literatureAuthor_Txt.shouldBe(enabled);

        //Verify Literature Title is displayed
        literatureTitle_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        literatureTitle_Txt.shouldBe(enabled);

        //Verify Literature Journal is displayed
        literatureJournal_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        literatureJournal_Txt.shouldBe(enabled);

        //Verify Literature Year is displayed
        literatureYear_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        literatureYear_Txt.shouldBe(enabled);

        //Verify Literature Volume is displayed
        literatureVolume_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        literatureVolume_Txt.shouldBe(enabled);

        //Verify Literature Digital Object Identifier is displayed
        literatureDigitalObjectIdentifier_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        literatureDigitalObjectIdentifier_Txt.shouldBe(enabled);

        //Verify Literature Pages is displayed
        literaturePages_Txt.shouldBe(visible, Duration.ofSeconds(timeout));
        literaturePages_Txt.shouldBe(enabled);

        return UnifiedPageFactory.getDuplicateSearchPage();


    }

    @Override
    public IDuplicateSearchPage removeStudyProtocolID() {
        protocolID.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        protocolID.clear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeEventAsReported() {
        //  eventAsReported_Txt.shouldBe(visible,Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        //  eventAsReported_Txt.clear();
        JavaScriptFunction.scrollIntoView(eventAsReported_Txt);
        eventAsReported_Txt.click();
        Select select = new Select(eventAsReported_Txt);

        select.deselectByVisibleText("Fever neonatal");
        select.selectByValue("");
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeEventPT() {
        searchPagesComponent.clearInputField(Section.EVENT.getValue(), UiSheetLabelsFromSnowflake_M_Z.PT__MEDDRA_BROWSER__RESULTS.getLocalizedLabel());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeEventStartDate() {
        eventDate_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        eventDate_Txt.clear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeLiteratureAuthor() {
        literatureAuthor_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        literatureAuthor_Txt.clear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeProductName() {
        productName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        productName_Txt.clear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeProductGenericName() {
        genericName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        genericName_Txt.clear();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCaseNumberInSearchResults(String CaseNumber) {
        waitForSpinnerToDisappear();
        SelenideElement viewAllButton = $x("//span[text()='View all items']");
        if (viewAllButton.isDisplayed()) {
            viewAllButton.execute(JavaScriptFunction.jsClick());
        }
        SelenideElement caseNumber = $x("//article[contains(@class,'DuplicateSearchResult')]//tr[.//lightning-base-formatted-text[text()='" + CaseNumber + "']]");
        scrollIntoView(caseNumber);
        caseNumber.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCaseNotDisplayedInSearchResults(String caseNumber) {
        SelenideElement duplicatesSection = $x("//div[@data-aura-class=\"" + SystemProperties.IN_PACKAGE + "DuplicateSearchTab\"]/div[2]");
        duplicatesSection.scrollTo().shouldBe(visible, Duration.ofSeconds(20));
        SelenideElement caseNumberColumn = $x("//th[@class=\"slds-is-resizable default-size\"][.//div[text()='" + LocalizationUtils.translate(TableColumns.CASE_NUMBER.getColumn()) + "']]");
        JavaScriptFunction.increaseColumnWidthToLargeSize(caseNumberColumn);
        SelenideElement caseRecord = $x(".//lightning-formatted-text[text()='" + caseNumber + "']");
        caseRecord.shouldNotBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyTimeoutErrorNotDisplayed() {
        SelenideElement timeoutError = $x("//h2[contains(text(),'" + UIStrings.TIMEOUT_ERROR + "')]");
        timeoutError.shouldNotBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifySearchParametersGridPresence(Boolean isDisplayed) {
        JavaScriptFunction.scrollIntoView(duplicateCaseDetectionHeader);
        Assert.assertEquals(searchParametersGrid.isDisplayed(), isDisplayed);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }


    @Override
    public IDuplicateSearchPage verifyAlertMessagePresence(String alertMessage, Boolean isDisplayed) {
        SelenideElement alert = $x("//h1[contains(text(),'" + alertMessage + "')]");
        if (isDisplayed) {
            alert.scrollIntoView(SeleniumUtils.INLINE_CENTER);
        }
        Assert.assertEquals(alert.isDisplayed(), isDisplayed);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public String getPotentialDuplicatesCaseNumberList() {
        potentialDuplicatesCaseNumberList.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(20));
        return potentialDuplicatesCaseNumberList.getText();
    }

    @Override
    public IDuplicateSearchPage verifyPercentageOfMatchedCase(double MatchedCasePercentage) {
        simpleSearch_Chkbox.scrollIntoView(true);
        SelenideElement downArrowButton = $x("//button[@title=\"Case number\"]");
        downArrowButton.click();
        downArrowButton.click();
        percentageOfMatchedCase.shouldHave(attribute("value", String.valueOf(MatchedCasePercentage)));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyInclusionCriteriaOfMatchedCase(String InclusionCriteria) {
        InclusionCriteria_Txt.shouldHave(attribute("value", InclusionCriteria));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPatientIdInMatchedCase(String PatientID) {
        PatientID_Txt.shouldHave(attribute("value", String.valueOf(PatientID)));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCaseCategory(String CaseCategory) {
        caseCategoryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(CaseCategory));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPrimaryReporter(String PrimaryReporter) {
        PrimaryReporter_Txt.scrollIntoView(true).shouldHave(attribute("value", PrimaryReporter));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPrimaryEvent(String PrimaryEvent) {
        PrimaryEvent_Txt.scrollIntoView(true).shouldHave(attribute("value", PrimaryEvent));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPrimaryProduct(String PrimaryProduct) {
        PrimaryProduct_Txt.scrollIntoView(true).shouldHave(attribute("value", PrimaryProduct));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyIncludeMappedCategories_Chkbx() {
        includeMappedCategories_Chkbox.shouldBe(visible, Duration.ofSeconds(10));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    public IDuplicateSearchPage checkIncludeMappedCategoriesCheckbox() {
        includeMappedCategories_Chkbox.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyResultGridColumnHeadersDisplay() {
        caseNumberColumnHeader.scrollIntoView(true);
        caseNumberColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        percentageResultColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        inclusionCriteriaColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        initialReceiptDateColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        primaryReporterCountryColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        primaryEventColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        primaryProductColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        primaryReporterColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        organizationColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        institutionIDColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        patientIDColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        patientInitialsColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        caseCategoryColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        projectIDColumnHeader.shouldBe(visible, Duration.ofSeconds(timeout));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPrimaryReporterPM(String PrimaryReporter) {
        PrimaryReporter_TxtPM.shouldHave(attribute("value", PrimaryReporter));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPrimaryEventPM(String PrimaryEvent) {
        PrimaryEvent_TxtPM.shouldHave(attribute("value", PrimaryEvent));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPrimaryProductPM(String PrimaryProduct) {
        PrimaryProduct_TxtPM.shouldHave(attribute("value", PrimaryProduct));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public boolean verifyPercentageResultInDescendingOrder() {
        $x("//h2/span[contains(text(),'" + RelatedList.POTENTIAL_DUPLICATES.getText() + "')]").shouldBe(visible);
        if (viewAllItems.isDisplayed()) {
            viewAllItems.scrollIntoView(true).execute(jsClick());
        }
        ElementsCollection confidenceScore = $$x("//article[contains(@data-aura-class,'DuplicateSearchResult')]//lightning-primitive-cell-factory[@data-label=\"Confidence Score (%)\"]//lightning-base-formatted-text");
        confidenceScore.get(1).scrollIntoView(true);
        confidenceScore.shouldHave(CollectionCondition.sizeGreaterThanOrEqual(1));
        double[] doubleArray = confidenceScore.texts().stream().mapToDouble(Double::parseDouble).toArray();
        for (int i = 0; i < doubleArray.length - 1; i++) {
            if (doubleArray[i] < doubleArray[i + 1]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public IDuplicateSearchPage verifyIncludeMappedCategories_ChkbxNotPresent() {
        SelenideElement checkboxName = parent.$$("label").findBy(text("Include Mapped Categories")).parent().$x(".//input");
        checkboxName.shouldNotBe(visible);
        System.out.println("Check box include Mapped category is not present");
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyThatIncludeMappedCategoriesIsNotChecked() {
        SelenideElement checkboxName = parent.$$("label").findBy(text("Include Mapped Categories")).parent().$x(".//input");
        checkboxName.shouldNotBe(checked);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyDropdownProceedToMergeStatus() {
        proceedToMerge.shouldBe(visible, Duration.ofSeconds(5)).isDisplayed();
        System.out.println("Proceed To Merge is appearing in dropdown");
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCaseType(String CaseType) {
        caseTypeValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(CaseType));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCaseTypeAfterSimpleSearch(String CaseType) {
        caseType_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(value(CaseType));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage selectCaseType(String CaseType) {
        // caseType_Txt.shouldBe(visible,Duration.ofSeconds(20));
        //  selectItem(parent,".//label[text()='Case Type']", CaseType);
        caseType_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        caseType_Txt.clear();
        caseType_Txt.setValue(CaseType);
        return UnifiedPageFactory.getDuplicateSearchPage();

    }

    @Override
    public IDuplicateSearchPage selectCaseCategory(String CaseCategory) {
        caseCategory_Txt.shouldBe(visible, Duration.ofSeconds(20));
        caseCategory_Txt.sendKeys(CaseCategory);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCaseCategoryColumns(List<String> expectedColumnValue) {
        SelenideElement comboboxInput = parent.$x(".//label[text()='Case Category']").parent().$x(".//input");
        comboboxInput.sendKeys("");
        ElementsCollection listOfCaseCategory = parent.$$x(".//label[contains(text(), 'Case Category')]//ancestor::div[@data-id='resultBox']//div[@role=\"listbox\"]/ul/li");
        listOfCaseCategory.shouldHave(CollectionCondition.sizeGreaterThan(0)).size();
        listOfCaseCategory.shouldHave(CollectionCondition.containExactTextsCaseSensitive(expectedColumnValue));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyBlankSearchMessage() {
        SelenideElement blankToastMessage = $x(".//*[contains(text(),'To proceed with Simple Search, enter data in any one of the Fields.')]");
        blankToastMessage.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyBlankSearchMessageIsNotDisplayed() {
        SelenideElement blankToastMessage = $x(".//*[contains(text(),'To proceed with Simple Search, enter data in any one of the Fields.')]");
        blankToastMessage.shouldNotBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyBlankAgeOrAgeUnitMessage() {
//        blankAgeorAgeUnitMessageHeading.shouldBe(visible, Duration.ofSeconds(20));
        blankAgeorAgeUnitMessage.shouldBe(visible, Duration.ofSeconds(20));

        return UnifiedPageFactory.getDuplicateSearchPage();

    }

    @Override
    public IDuplicateSearchPage selectPatientAgeUnit(String Unit) {
        patientAgeUnit_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        selectItem(parent, "Unit", Unit);
        patientAgeUnit_Txt.clear();
        // patientAgeUnit_Txt.setValue(Unit);
//        Selenide.sleep(10000);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillPatientAge(String Age) {
        patientAge_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        patientAge_Txt.sendKeys(Age);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLocalReceiptDate(String ReceiptDate) {
        LocalReceiptDate_DatePicker.click();
        today_lnk.click();
        return UnifiedPageFactory.getDuplicateSearchPage();

    }

    @Override
    public IDuplicateSearchPage verifyLocalReceiptDateFormat(String ReceiptDate) {
        SelenideElement LocalReceiptDate_txt = $x("(//span[text()='Case Overview']/ancestor::h3/following-sibling::div//input)[3]");
        LocalReceiptDate_txt.shouldHave(exactValue(ReceiptDate));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLocalReceiptDateTextBox(String receiptDate) {
        overlaysComponent.setValueToInputFieldAndPressTab(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel(), receiptDate);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillPatientDOB(String DOB) {
        patientDateOfBirthInput.sendKeys(DOB);
        patientDateOfBirthInput.sendKeys(Keys.ENTER);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPatientDOBFormat(String DOB) {
        patientDateOfBirthInput.shouldHave(exactValue(DOB));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillEventStartDate(String StartDate) {
        eventStartDate_txt.sendKeys(StartDate);
        eventStartDate_txt.sendKeys(Keys.ENTER);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyEventStartDate(String StartDate) {
        eventStartDate_txt.shouldHave(exactValue(StartDate));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyInitialReceiptDateHeader(String header) {
        initialReceiptDateColumnHeader.getText().equals(header);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPotentialDuplicateColumnHeaderNotPresent(String header) {
        for (SelenideElement element : headerColumns) {
            element.shouldNotHave(text(header));
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage closeDuplicateSearch() {
        SelenideElement DuplicateSearchCross = $x("//button[@title='Close Duplicate Search']");
        DuplicateSearchCross.click();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLocalReceiptDate(String date, String month, String year) {
        SelenideElement localReceiptDate = parent.$x("(//span[text()='Local Receipt Date'])[2]/parent::label/following-sibling::div/input");
        localReceiptDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        localReceiptDate.clear();
        localReceiptDate.sendKeys(date);
        localReceiptDate.sendKeys(month);
        localReceiptDate.sendKeys(year);
        localReceiptDate.sendKeys(Keys.ENTER);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage checkIncludeDeletedCasesCheckbox() {
        includeDeletedCasesCheckbox.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage checkIncludeAllReferencesCheckboxAndVerifyMessageDisplayed() {
        if (!includeAllReferencesCheckbox.isSelected()) {
            includeAllReferencesCheckbox.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        }
        includeAllReferencesMessage.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage unCheckIncludeAllReferencesCheckboxAndVerifyMessageNotDisplayed() {
        if (includeAllReferencesCheckbox.isSelected()) {
            includeAllReferencesCheckbox.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        }
        includeAllReferencesMessage.shouldNotBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage launchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButton(String caseNumber, boolean shouldWaitForCCScreen) {
        intakeItemScreen.clickOnDuplicateSearchButton();
        checkSimpleSearchCheckbox()
                .clickOnClearAllButton()
                .fillIVPCaseID(caseNumber)
                .waitUntilCaseAddedToSnowflakeDB(caseNumber)
                .clickOnSearchButton()
                .verifyCaseNumberInSearchResults(caseNumber)
                .clickOnCompareButton();
        if (shouldWaitForCCScreen) {
            UnifiedPageFactory.getCaseComparisonPage()
                    .verifyCaseCompareTitleIsPresent();
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage selectCaseAndClickOnCompareButton(String caseNumber) {
        selectCaseByCaseNumber(caseNumber);
        clickOnCompareButton()
                .verifyCaseCompareTitleIsPresent();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage launchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerification(String caseNumber) {
        intakeItemScreen.clickOnDuplicateSearchButton();
        checkSimpleSearchCheckbox()
                .clickOnClearAllButton()
                .fillIVPCaseID(caseNumber)
                .waitUntilCaseAddedToSnowflakeDB(caseNumber)
                .clickOnSearchButton()
                .verifyCaseNumberInSearchResults(caseNumber)
                .clickOnCompareButtonDeleteCaseScenario();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyDeleteCasePopup() {
        deleteCasePopUpMessage.shouldBe(visible, Duration.ofSeconds(20));
        deleteCaseOKButton.shouldBe(visible, Duration.ofSeconds(20));
        deleteCaseCancelButton.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCancelButtonForDeleteCasePopup() {
        deleteCaseCancelButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.sleep(5000);
        deleteCasePopUpMessage.shouldNotBe(visible);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage clickOkButtonForDeleteCasePopup() {
        deleteCaseOKButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage clickOnCompareButtonDeleteCaseScenario() {
        compareButtonDupSearch.shouldBe(visible, TimeUtils.TIMEOUT_XXXL);
        compareButtonDupSearch.execute(jsClick());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyDeletedCaseStatusInTheGrid() {
        SelenideElement caseStatus = $x("//tbody/tr[1]/th[3]/div[1]/lightning-formatted-text[1]");
        caseStatus.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(20));
        String caseStatusText = caseStatus.getText();
        Assert.assertEquals(caseStatusText, "Deleted");
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCaseWithNumberHasDeletedStatus(String caseNumber) {
        SelenideElement deletedCase = $x("//lightning-formatted-text[text()='" + caseNumber + "']/ancestor::tr//lightning-formatted-text[text()='Deleted']");
        deletedCase.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCaseWithNumberHasInvalidStatus(String caseNumber) {
        SelenideElement invalidCase = $x("//lightning-formatted-text[text()='" + caseNumber + "']/ancestor::tr//lightning-formatted-text[text()='Invalid Case']");
        invalidCase.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPotentialDuplicatesAreNotFound(String caseID) {
        JavaScriptFunction.waitForPageLoadNew();
        SelenideElement element = $x("//tbody/tr/th[2]//lightning-formatted-text[contains(@title,'" + caseID + "')]");
        element.shouldNotBe(visible, Duration.ofSeconds(5));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPotentialDuplicatesAreFound(String caseID, String caseStatus) {
        JavaScriptFunction.waitForPageLoadNew();
        SelenideElement element = $x("//tbody/tr/th[2]//lightning-formatted-text[contains(@title,'" + caseID + "')]/../../following-sibling::th[1]//lightning-formatted-text[contains(@title,'" + caseStatus + "')]");
        element.shouldBe(visible, Duration.ofSeconds(15)).scrollIntoView(true);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyInvalidCasePopup() {
        invalidCasePopUpMessage.shouldBe(visible, Duration.ofSeconds(20)).isDisplayed();
        invalidCaseOKButton.shouldBe(visible, Duration.ofSeconds(20));
        invalidCaseCancelButton.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyCancelButtonForInvalidCasePopup() {
        invalidCaseCancelButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.sleep(5000);
        invalidCasePopUpMessage.shouldNotBe(visible);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage clickOkButtonForInvalidCasePopup() {
        invalidCaseOKButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage clickOnCompareButtonInvalidCasesScenario() {
        compareButtonDupSearch.shouldBe(visible, Duration.ofSeconds(90)).scrollIntoView(true);
        compareButtonDupSearch.execute(jsClick());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPotentialDuplicateColumnValue(String column, String columnValue) {
        ArrayList<String> values = new ArrayList<String>();
        int columnIndex;
        if (headerColumns.isEmpty()) {
            clickOnSearchButton();
        }
        headerColumns.get(1).scrollIntoView(true);
        for (SelenideElement headercol : headerColumns) {
            values.add(headercol.getText());
        }
        columnIndex = values.indexOf(column) + 1;
        SelenideElement expectedcolumnValue = potentialDuplicatesParent.$x(".//tbody/tr[1]/th[" + columnIndex + "]/div[1]/lightning-formatted-text[1]");
        expectedcolumnValue.scrollIntoView(true).shouldBe(visible).shouldHave(text(columnValue));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage scrollAndVerifySection(String sectionName) {
        parent.$x(".//span[text()='" + sectionName + "']").scrollIntoView(INLINE_CENTER).shouldBe(visible, TimeUtils.TIMEOUT_XL);
        TimeUtils.waitABit(TimeUtils.TIMEOUT_M);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLiteratureAuthor(String author) {
        overlaysComponent.setValueToInputField("Author", author);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLiteratureTitle(String title) {
        overlaysComponent.setValueToInputField("Title", title);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLiteratureJournal(String journal) {
        overlaysComponent.setValueToInputField("Journal", journal);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLiteratureYear(String year) {
        overlaysComponent.setValueToInputField("Year", year);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLiteratureVolume(String volume) {
        overlaysComponent.setValueToInputField("Volume", volume);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLiteratureDigitalObjectIdentifier(String digitalObjectIdentifier) {
        overlaysComponent.setValueToInputField("Digital Object Identifier", digitalObjectIdentifier);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillLiteraturePages(String pages) {
        overlaysComponent.setValueToInputField("Pages", pages);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPotentialDuplicateTextFields(String field, String value) {
        SelenideElement textField = $x("//label[contains(text(),'" + field + "')]/..//input");
        textField.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(exactValue(value));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage selectCaseByCaseNumber(String caseNumber) {
        $x("//lightning-base-formatted-text[text()='" + caseNumber + "']/ancestor::tr//input").shouldBe(visible).execute(jsClick());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    public IDuplicateSearchPage waitUntilCaseAddedToSnowflakeDB(String caseNumber) {
        TimeUtils.tryWaitUntil(() -> !getCaseJSON(caseNumber).isBlank(), TimeUtils.TIMEOUT_4XL, TimeUtils.TIMEOUT_L);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    public IDuplicateSearchPage setValueToInputField(String fieldLabel, String text) {
        SelenideElement inputField = parent.$$("label").findBy(text(fieldLabel)).parent().$x(".//input");
        inputField.shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(true).shouldBe(enabled).execute(jsClick());
        inputField.clear();
        inputField.setValue(text);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    public IDuplicateSearchPage verifyResultTableContainsPartialTextByCaseNumber(String caseNumber, String partialText) {
        potentialDuplicatesParent.$x(".//lightning-formatted-text[text()='" + caseNumber + "']/ancestor::tr//lightning-formatted-text[contains(text(),'" + partialText + "')]")
                .scrollIntoView(true)
                .shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    public IDuplicateSearchPage verifyInputFieldValueIsPresent(String section, String fieldLabel, String text) {
        SelenideElement inputField = parent.$x(".//div[./h3//span[normalize-space()='" + section + "']]").$$("label").findBy(text(fieldLabel)).parent().$x(".//input");
        inputField.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .shouldHave(value(text));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage removeReferenceType() {
        referenceTypeClearButton.shouldBe(visible).click();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyThatDuplicateSearchScreenFieldsAreBlank() {
        List<SelenideElement> value = parent.$$x(".//div[contains(@class,\"detail-mode\")]//input");
        for (int i = 0; i <= value.size() - 1; i++) {
            SelenideElement str = value.get(i);
            Assert.assertEquals(str.getText(), "");
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillProductName(String productName) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productName);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillProductGenericName(String genericName) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.PRODUCT.getValue(), UiSheetLabelsFromSnowflake_D_L.GENERIC_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), genericName);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillStudyProtocolID(String protocolID) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.STUDY.getValue(), UiSheetLabelsFromSnowflake_M_Z.PROTOCOL_ID__STUDY_INFORMATION__STUDY_INFORMATION.getLocalizedLabel(), protocolID);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillOverviewLocalReceiptDate(String manufacturerReceiptDate) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.CASE_OVERVIEW.getValue(), CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel(), manufacturerReceiptDate);
        Assert.assertEquals(searchPagesComponent.getFieldInputText(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel()), manufacturerReceiptDate);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillCaseType(String caseType) {
        searchPagesComponent.setValueToSelectField(UiSheetLabelsFromSnowflake_A_C.CASE_TYPE__CASE_OVERVIEW__NA.getLocalizedLabel(), caseType);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillPatientSubjectID(String patientSubjectID) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_M_Z.PATIENT_SUBJECT_ID__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), patientSubjectID);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillPatientFirstName(String firstName) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), firstName);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillPatientLastName(String lastName) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.LAST_NAME__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), lastName);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillPatientInitials(String initials) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.PATIENT.getValue(), UiSheetLabelsFromSnowflake_D_L.INITIALS__PATIENT__PATIENT_DETAILS.getLocalizedLabel(), initials);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillReporterCountry(String country) {
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.REPORTER.getValue(), UiSheetLabelsFromSnowflake_A_C.COUNTRY__REPORTER__NA.getLocalizedLabel(), country);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage expandViewAll() {
        SelenideElement viewAllButton = $x("//span[text()='View all items']");
        TimeUtils.tryWaitUntil(() -> viewAllButton.exists());
        if (viewAllButton.exists()) {
            waitForHTML();
            viewAllButton.execute(JavaScriptFunction.jsClick());
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyPotentialDuplicateColumnValue(String caseNumber, String column, String columnValue) {
        if (viewAllItems.isDisplayed()) {
            viewAllItems.scrollIntoView(true).execute(jsClick());
        }
        SelenideElement caseRow = $x("//article[contains(@class,'DuplicateSearchResult')]//tr[.//lightning-base-formatted-text[text()='" + caseNumber + "']]");
        scrollIntoView(caseRow);
        Assert.assertEquals(searchPagesComponent.getResultGridColumnValue(caseNumber, column), columnValue);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage clickHotkeyToExpandCollapseSearchResults() {
        Selenide.actions()
                .keyDown(Keys.CONTROL)
                .pause(TimeUtils.TIMEOUT_XS)
                .sendKeys("e")
                .build().perform();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyIfSearchResultsIsExpanded(boolean isExpanded) {
        TimeUtils.tryWaitUntil(() -> caseCategory_Txt.isDisplayed() == isExpanded);
        Assert.assertEquals(caseCategory_Txt.isDisplayed(), isExpanded);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyIfSimpleSearchCheckboxIsVisible(boolean isVisible) {
        TimeUtils.tryWaitUntil(() -> simpleSearch_Chkbox.isDisplayed() == isVisible);
        Assert.assertEquals(simpleSearch_Chkbox.isDisplayed(), isVisible);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyIfIncludeInvalidCasesCheckboxIsVisible(boolean isVisible) {
        TimeUtils.tryWaitUntil(() -> includeInvalidCases_Chkbox.isDisplayed() == isVisible);
        Assert.assertEquals(includeInvalidCases_Chkbox.isDisplayed(), isVisible);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyIfIncludeDeletedCasesCheckboxIsVisible(boolean isVisible) {
        TimeUtils.tryWaitUntil(() -> includeDeletedCasesCheckbox.isDisplayed() == isVisible);
        Assert.assertEquals(includeDeletedCasesCheckbox.isDisplayed(), isVisible);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyIfIncludeAllReferencesCheckboxIsVisible(boolean isVisible) {
        TimeUtils.tryWaitUntil(() -> includeAllReferencesCheckbox.isDisplayed() == isVisible);
        Assert.assertEquals(includeAllReferencesCheckbox.isDisplayed(), isVisible);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyThatCaseNumberFieldIsVisible() {
        TimeUtils.tryWaitUntil(() -> referenceIVPCaseID.isDisplayed());
        Assert.assertTrue(referenceIVPCaseID.isDisplayed());
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyThatAllReferencesCheckboxIsDisplayedBelowIncludeDeletedCasesCheckbox() {
        TimeUtils.tryWaitUntil(() -> includeDeletedCasesCheckbox.isDisplayed());
        TimeUtils.tryWaitUntil(() -> includeAllReferencesCheckbox.isDisplayed());

        Assert.assertTrue(includeDeletedCasesCheckbox.getLocation().getY() < includeAllReferencesCheckbox.getLocation().getY(),
                "All References checkbox is displayed above Include Deleted Cases checkbox");
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage clickOnSearchResultsButton() {
        executeJavaScript(SCROLL_TO_TOP);
        searchResultsButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyDuplicateSearchResultGridDHaveColumn(String columns) {
        SelenideElement gridColumn = potentialDuplicatesParentGrid.$x(".//thead//tr//th[@role='columnheader']//span[2][text()='" + columns + "']");
        scrollIntoView(gridColumn);
        gridColumn.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyDuplicateSearchResultGridDoesntHaveColumn(String columns) {
        SelenideElement gridColumn = potentialDuplicatesParentGrid.$x(".//thead//tr//th[@role='columnheader']//span[text()='" + columns + "']");
        gridColumn.shouldNotBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyConfidenceScoresAreHigherThanOnDCDEScreen(double confidenceScore) {
        ElementsCollection scores = parent.$$x(".//tr[@data-row-key-value]/td[@data-label='" + UIStrings.CONFIDENCE_SCORE + "']//lightning-base-formatted-text");
        scores.shouldHave(CollectionCondition.sizeGreaterThan(0));
        Assert.assertTrue(scores.stream()
                .mapToDouble(element -> Double.parseDouble(element.text()))
                .allMatch(score -> score > confidenceScore));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage fillReporterOrganizationInstitution(String organization) {
        reporterOrganizationTxt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        reporterOrganizationTxt.clear();
        reporterOrganizationTxt.setValue(organization);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyWarningMessage(String message) {
        verifyToasterMessage(message);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyFieldProtected(String section, String fieldName) {
        parent.$x(".//div[./h3//span[text()='" + section + "']]//div[./label[text()='" + fieldName + "']]//lightning-formatted-text")
                .scrollIntoView(false)
                .shouldHave(exactText(UIStrings.PROTECTED));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyReferenceTypeDropdownValuesAndCount(String fieldName, HashMap<String, Integer> options) {
        searchPagesComponent.clickOnClearButton();
        searchPagesComponent.setValueToInputFieldAndPressEnter(Section.REFERENCES.getValue(), fieldName, "");
        options.forEach((option, optionCount) -> {
            searchPagesComponent.verifyThatDropdownContainsOption(fieldName, option);
            searchPagesComponent.verifyDuplicateDropdownOptionCount(fieldName, option, optionCount);
        });
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage selectCodeListDropdownValueInSearchPage(String fieldName, String referenceTypeValue) {
        searchPagesComponent.selectCodeListOption(referenceTypeValue);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyTableColumns(List<String> columnList) {
        ElementsCollection tableColumns = potentialDuplicatesParent.$$x(".//table/thead/tr/th//span[2]");
        Assert.assertEquals(tableColumns.size(), columnList.size(), "Incorrect columns is displayed");
        columnList.forEach(column -> tableColumns.findBy(exactText(column)).shouldBe(visible));
        SeleniumUtils.createScreenshot("Verify Table columns");
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyDuplicateSearchDisplayed() {
        parent.shouldBe(visible);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage verifyColumnDisplayedAfterColumnOnDuplicateSearchGrid(String firstColumn, String secondColumn) {
        SelenideElement columnLocator = $x("(//article//table/thead/tr/th//span[text()='" + firstColumn + "']/following::span[@title])[1]");
        columnLocator.shouldBe(visible).shouldHave(text(secondColumn));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IDuplicateSearchPage expandSearchFilters() {
        if (!filtersSection.getAttribute("class").contains("slds-is-open")) {
            expandFilters.shouldBe(visible).click();
        }
        return UnifiedPageFactory.getDuplicateSearchPage();
    }
}
