package domain.web.pageobjects.overlays.caseprocessing;

import com.codeborne.selenide.*;
import data.SystemProperties;
import data.constans.UIStrings;
import data.sobjectfields.CaseFields;
import domain.web.page_objects_unified.pages.ICaseComparisonPage;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;
import utils.WaitUtils;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;
import static utils.JavaScriptFunction.jsClick;
import static utils.WaitUtils.waitForSpinnerToDisappear;


public class CaseProcessingItemScreen implements ICaseProcessingItemScreen {

    int timeout = 80;
    SelenideElement modalParent = $x(".//div[@class='slds-card__body']//p[contains(@id, 'Product')]");
    SelenideElement pageParent = $("div#brandBand_2");
    SelenideElement upcomingParent = $x("//label[text()='Upcoming and Overdue Tasks']/ancestor::div[@class=\"wrap-collabsible\"]");
    SelenideElement caseNumber = pageParent.$$("span").findBy(Condition.text("Case Number")).parent().$x(".lightning-formatted-text");
    SelenideElement nullFlavors_ChckBox = upcomingParent.$x(".//button[@title=\"Enter Null Flavors\"]/ancestor::h3/..//input");
    SelenideElement DEComplete_ChckBox = upcomingParent.$x(".//button[@title=\"DE Complete\"]/ancestor::h3/..//input");
    SelenideElement QCComplete_ChckBox = upcomingParent.$x(".//button[@title=\"QC Complete\"]/ancestor::h3/..//input");
    SelenideElement MRComplete_Chckbox = upcomingParent.$x(".//button[@title=\"MR Complete\"]/ancestor::h3/..//input");
    SelenideElement performDataVerificationChecks_Chckbox = upcomingParent.$x(".//button[@title=\"Perform Data Verification Checks\"]/ancestor::h3/..//input");
    SelenideElement finalizationComplete_Chckbox = upcomingParent.$x(".//button[@title=\"Finalization Complete\"]/ancestor::h3/..//input");
    SelenideElement changeOwnerBtn = $x("//div[contains(@title,'Change Owner')]");
    SelenideElement firstDueDateicon = $x("//span[text()='First Due Date']/../following::span[text()='Sorted Descending']");
    SelenideElement followUpReceived = pageParent.$x(".//button[@data-iconlabel='"+LocalizationUtils.translate("Follow Up Received")+"']");
    //$$("div").findBy(Condition.exactText("Follow Up Received")).parent().parent().parent().parent().$x(".//button");
    ElementsCollection followUpReceivedNotificationList = $$x(".//section[@class='slds-popover slds-nubbin_top-left customPopover']");
    //pageParent.$$x(".//lightning-vertical-navigation-item");
    SelenideElement clickOnNotification1 = $x(".//*[@id='FUList'']/table/tbody/tr/th/div/a");
    SelenideElement editPageParent = $x("(//div[contains(@class,'csrform " + SystemProperties.CORE_PACKAGE + "')])[3]");

    SelenideElement dosageparent = $x("//span[text()='Dosage Information']/ancestor::span");
    SelenideElement editDosageInformationDetails_Btn = editPageParent.$x(".//span[contains(text(),'Dosage Information')]//following::button[@name='edit']");
    SelenideElement clickOnProduct = $x(".//button[contains(text(),'Wonder Drug Worldwide')]");
    SelenideElement productSectionParent = $x("//span[text()='Products']/ancestor::span");
    SelenideElement editPage_btn = pageParent.$x(".//button[text()='Edit']");
    SelenideElement savePage_btn = pageParent.$x(".//button[text()='Save']");
    SelenideElement productInformation_Section = modalParent.$$("div").findBy(exactText("Product Information"));
    SelenideElement additionalInformation_Section = modalParent.$$("div").findBy(exactText("Additional Information"));
    SelenideElement createNewDosageInformationButton = $$("header").find(text("Dosage Information")).$x(".//button");
    SelenideElement editDosageInfo_Btn = dosageparent.$x(".//lightning-button//button");

    //SelenideElement dailyDose_Txt = $$("span").findBy(text("Daily Dose")).sibling(0).$("lightning-formatted-text");
    SelenideElement dailyDose_Txt = $x("//span[text()='Daily Dose']/following-sibling::div/lightning-formatted-text");
    SelenideElement ownerDropdown = $x("//tbody/tr[1]/td[13]/span[1]/div[1]/a[1]/span[1]");
    SelenideElement caseCategoryValue = pageParent.$x(".//label[text()='Case Category']/..//lightning-formatted-text");
    SelenideElement configSettingsDropDown = $x("//div[@class='slds-grow-none']//div[contains(@class,\"slds-dropdown-trigger\")]/button");
    SelenideElement routeCaseBackwardsButton = $x("//a//span[text()='Route Case Backwards']");
    SelenideElement assignToSelfButton = $x("//a//span[text()='Assign To Self']");
    SelenideElement caseDeleteButton = $x("//a//span[text()='Case Delete']");
    SelenideElement QCComplete2_ChckBox = upcomingParent.$x(".//button[@title=\"QC Complete 2\"]/ancestor::h3/..//input");
    SelenideElement test_ChckBox = upcomingParent.$x(".//button[@title=\"Test\"]/ancestor::h3/..//input");
    SelenideElement settingsDropdown = $x("//div[contains(@class,'Request')]/following-sibling::div/button");

    SelenideElement caseOwnerName = pageParent.$x(".//div[contains(@data-aura-class,\"CSRPathComponent\")]//lightning-formatted-text[contains(text(),'Owner')]");
    SelenideElement caseBusinessUnitName = pageParent.$x(".//div[contains(@data-aura-class,\"CSRPathComponent\")]//p[span[contains(text(),'Business Unit')]]");
    private final GridComponent gridComponent = new GridComponent(CaseFields.CASE_SOBJECT_NAME);

    @Override
    public ICaseProcessingItemScreen clickChangeOwnerBtn() {
        SelenideElement clickLink = $x("//span[text()='Initial']/ancestor::td/following-sibling::td//span[@class='slds-grid slds-grid--align-spread']/div//child::a");
        clickLink.shouldBe(visible, Duration.ofSeconds(60)).scrollIntoView(true).execute(jsClick());
        changeOwnerBtn.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    /*@Override
    public ICaseProcessingItemScreen clickOnFirstDueDate(){
        String decending = firstDueDateicon.getText();
        if(decending != "Sorted Descending") {
            firstDueDateicon.execute(jsClick());
        }
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }*/

    @Override
    public ICaseProcessingItemScreen clickOnFollowUpReceivedNotification() {
        followUpReceived.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(enabled, Duration.ofSeconds(100));
        if (followUpReceived.isEnabled()) {
            followUpReceived.execute(jsClick());
        }
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyViewErrorButtonDisplayed() {
        SelenideElement errorButton = $x("//button[text()='View Error']");
        errorButton.shouldBe(visible);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyFollowUpCreatedNotification() {
        followUpReceived.shouldNotBe(visible, Duration.ofSeconds(240));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseComparisonPage openCaseComparison(boolean shouldWaitForCCScreen) {
        pageParent.$x(".//div[contains(@title,'"+LocalizationUtils.translate("Follow Up")+"')]/a").execute(jsClick());
        if (shouldWaitForCCScreen) {
            $x("//div[@class='case-compare-background']").shouldBe(visible, Duration.ofSeconds(200));
        }
        return CaseIntakePageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnFollowUpLink() {
        pageParent.$x(".//div[contains(@title,'" + LocalizationUtils.translate(UIStrings.FOLLOW_UP) + "')]/a").execute(jsClick());
        return CaseIntakePageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseProcessingItemScreen waitUntilCaseNumberIsDisplayed() {
        caseNumber.shouldBe(visible, Duration.ofSeconds(50));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen checkNullFlavors() {
        nullFlavors_ChckBox.scrollIntoView(true).shouldBe(enabled, Duration.ofSeconds(40)).shouldBe(visible, Duration.ofSeconds(40)).scrollIntoView(true).execute(jsClick());
        Selenide.sleep(20000);
        WaitUtils.waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen checkDEComplete() {
        DEComplete_ChckBox.scrollIntoView(true).shouldBe(enabled, Duration.ofSeconds(40)).shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        Selenide.sleep(20000);
        WaitUtils.waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen checkPerformDataVerification() {
        performDataVerificationChecks_Chckbox.scrollIntoView(true).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.sleep(10000);
        WaitUtils.waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen clickOnNotification() {
        clickOnNotification1.shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.sleep(10000);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override

    public ICaseProcessingItemScreen clickOnFirstDueDate() {
        String decending = firstDueDateicon.getText();
        if (decending != "Sorted Descending") {
            firstDueDateicon.execute(jsClick());
        }
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen clickOnProduct() {
        clickOnProduct.shouldBe(visible, Duration.ofSeconds(5)).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen editProductRow(int row) {
        SelenideElement editProductRow_Btn = productSectionParent.$x("(.//lightning-button//button)[" + row + "]");
        editProductRow_Btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(editProductRow_Btn);
        editProductRow_Btn.execute(jsClick());
        Selenide.sleep(10000);
        actions().keyDown(Keys.CONTROL).sendKeys("e").keyUp(Keys.CONTROL).build().perform();
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen expandSection(String sectionName) {
        SelenideElement expandSectionButton = $x("//span[contains(text(),'" + sectionName + "')]/ancestor::h3/button");
        expandSectionButton.shouldBe(visible, Duration.ofSeconds(120)).scrollIntoView(true).execute(jsClick());
        expandSectionButton.shouldHave(attribute("aria-expanded", "true"), Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen clickOnEditButton() {
        editPage_btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        editPage_btn.execute(jsClick());
        waitForSpinnerToDisappear();
        SelenideElement clickLink = $x("//a[@title='Show 2 more actions']");
        //changeOwnerBtn.shouldBe(visible,Duration.ofSeconds(10)).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen clickOnSaveButton() {
        savePage_btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        savePage_btn.execute(jsClick());
        waitForSpinnerToDisappear();
        savePage_btn.shouldNotBe(visible, Duration.ofSeconds(timeout));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifySectionsDrugSelected() {
        productInformation_Section.shouldBe(visible, Duration.ofSeconds(20));
        additionalInformation_Section.shouldBe(visible, Duration.ofSeconds(20));
        productInformation_Section.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyDosageInformationSection() {
        createNewDosageInformationButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        createNewDosageInformationButton.execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen editDosageInformation() {
        SelenideElement editDosageInfo_Btn = dosageparent.$x(".//lightning-button//button");
        editDosageInfo_Btn.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        editDosageInfo_Btn.execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyDailyDose(String DailyDose) {
        dailyDose_Txt.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(enabled, Duration.ofSeconds(100));
        Selenide.sleep(40000);
        String dailyDose = dailyDose_Txt.getText();
        System.out.println(dailyDose);
        Assert.assertEquals(dailyDose, DailyDose, "Action Taken Value Mismatch. Actual -> " + dailyDose + ", Expected -> " + DailyDose);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();

    }

    @Override
    public ICaseProcessingItemScreen verifyThatSpinnersAreNotDisplayed() {
        $$x("//div[@id=\"brandBand_2\"]//div/span//lightning-spinner").shouldHave(CollectionCondition.sizeLessThanOrEqual(0), Duration.ofSeconds(30));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen selectPeriodicReportingCaseType(String periodicReportingCaseType) {
        getLightingCombobox(pageParent, "Periodic Reporting Case Type", this).selectItem(periodicReportingCaseType);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyCaseCategory(String caseCategory) {
        caseCategoryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(caseCategory));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyThatSectionWithNameShouldHaveRecordsAmount(String sectionName, int recordsAmount) {
        ElementsCollection relatedRecords = pageParent.$$x(".//span[text()='" + sectionName + "']/ancestor::h3/..//button[@name='view']");
        relatedRecords.shouldHave(size(recordsAmount), Duration.ofSeconds(60));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen clickSettingsDropDown() {
        configSettingsDropDown.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(configSettingsDropDown);
        Selenide.sleep(5000);
        configSettingsDropDown.execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen selectRouteCaseBackwards() {
        routeCaseBackwardsButton.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen selectAssignToSelf() {
        assignToSelfButton.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyPresenceOfFollowUpReceivedNotification() {
        followUpReceived.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyCaseScreenDisplayed() {
        pageParent.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyThatNewBellNotificationIsReceivedWithCaseAndIntakeNumbers(String caseNumber, String intakeNumber) {
        SelenideElement counter = $x("//span[contains(@class,\"countDot\")]");
        counter.shouldBe(visible, Duration.ofSeconds(40));
        SelenideElement bellIcon = $x("//div[@class=\"unsNotificationsCounter\"]//button");
        bellIcon.shouldBe(visible).click();
        SelenideElement mergeMessage = $x("//span[text()='The follow-up has been successfully merged into " + caseNumber + " from " + intakeNumber + "']");
        mergeMessage.shouldBe(visible, Duration.ofSeconds(40));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen editNarrativeAndCaseComments() {
        SelenideElement element = $x("//div[@id='DIVPBASE__CSR_Assessment__c']//button[@class='slds-button slds-button_icon slds-button_icon-bare']//lightning-primitive-icon");
        element.shouldBe(visible, Duration.ofSeconds(20));
        element.execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen fillCaseNarrative(String text) {
        SelenideElement element = $x("//textarea[@name='DIVPBASE__Narrative_Text_EN__c']");
        element.shouldBe(visible, Duration.ofSeconds(20)).setValue(text);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen saveButton() {
        SelenideElement element = $x("//button[@title='Save']");
        element.shouldBe(visible, Duration.ofSeconds(20));
        element.click();
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    public ICaseProcessingItemScreen waitUntilFollowUpIconDisappears() {
        followUpReceived.shouldNotBe(visible, Duration.ofSeconds(180));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }


    @Override
    public ICaseProcessingItemScreen verifyThatSettingsDropdownDoesntHaveOption(String optionName) {
        SelenideElement settingsDropdown = $x("//div[contains(@class,'slds-grow-none')]//button");
        settingsDropdown.shouldBe(visible, enabled).execute(jsClick());
        SelenideElement optionButton = $x("//a//span[text()='" + optionName + "']");
        optionButton.shouldNotBe(visible);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen openSettingsDropdown() {
        settingsDropdown.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled, TimeUtils.TIMEOUT_XXL).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyThatOptionIsPresentInSettings(String optionName) {
        SelenideElement optionButton = $x("//a//span[text()='" + optionName + "']");
        optionButton.shouldBe(visible);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyThatSettingsDropdownHasOption(String optionName) {
        settingsDropdown.shouldBe(visible, enabled).execute(jsClick());
        SelenideElement optionButton = $x("//a//span[text()='" + optionName + "']");
        optionButton.shouldBe(visible);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen closeSettingsDropdown() {
        settingsDropdown.shouldBe(visible, enabled).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen clickOnButtonFromSettingsDropdown(String buttonName) {
        SelenideElement settingsDropdown = $x("//div[contains(@class,'slds-grow-none')]//button");
        settingsDropdown.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        SelenideElement optionButton = $x("//a//span[text()='" + buttonName + "']");
        optionButton.shouldBe(visible, TimeUtils.TIMEOUT_L).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyThatErrorMessageWithTextDisplayed(String errorMessage) {
        SelenideElement errorMessagePopup = $x("//div[@role=\"alertdialog\"]//span[text()='" + errorMessage + "']");
        errorMessagePopup.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen clickOnViewIntakeErrorButton() {
        SelenideElement errorButton = $x("//button[text()='View Error']");
        errorButton.shouldBe(visible).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyIntakeErrorMessage(String errorMessage, String errorCode, String errorId) {
        SelenideElement errorPopupMessage = $x("//div[@class=\"slds-modal__container\"]//li[text()='" + errorMessage + "']");
        errorPopupMessage.shouldBe(visible);
        SelenideElement errorPopupMessage2 = $x("//div[@class=\"slds-modal__container\"]//li[text()='" + errorCode + "']");
        errorPopupMessage2.shouldBe(visible);
        SelenideElement errorPopupMessage3 = $x("//div[@class=\"slds-modal__container\"]//li[contains(text(),'" + errorMessage + "')]");
        errorPopupMessage3.shouldBe(visible);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen closeIntakeErrorMessage() {
        SelenideElement closeButton = $x("//button[text()='Close']");
        closeButton.shouldBe(visible).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyCaseDeleteJustificationPopup() {
        SelenideElement caseDeleteJustification = $x("//label[contains(text(),'Case Delete Justification Other')]//following::textarea");
        caseDeleteJustification.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyCaseVersionDeleteJustificationPopup() {
        SelenideElement caseVersionDeleteJustification = $x("//label[contains(text(),'Version Delete Justification Other')]//following::textarea");
        caseVersionDeleteJustification.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen provideCaseVersionDeleteJustificationAndClickOnDeleteCaseVersionButton() {
        SelenideElement caseVersionDeleteJustification = $x("//label[contains(text(),'Version Delete Justification Other')]//following::textarea");
        caseVersionDeleteJustification.shouldBe(visible, Duration.ofSeconds(20)).setValue("Version Delete Justification Other");
        SelenideElement deleteCaseVersionButton = $x("//button[contains(text(),'Delete Case Version')]");
        deleteCaseVersionButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.refresh();
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen provideCaseVersionUndeleteJustificationAndClickOnUndeleteCaseVersionButton() {
        SelenideElement caseVersionUndeleteJustification = $x("//label[contains(text(),'Version Undelete Justification Other')]//following::textarea");
        caseVersionUndeleteJustification.shouldBe(visible, Duration.ofSeconds(20)).setValue("Version Undelete Justification Other");
        SelenideElement undeleteCaseVersionButton = $x("//button[contains(text(),'Undelete Case Version')]");
        undeleteCaseVersionButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.refresh();
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyCaseHasDeletedStatusAndEditButtonNotDisplayed() {
        SelenideElement caseDeleteIcon = $x("//lightning-icon[@title='Deleted']");
        SelenideElement editButton = $x("//button[@title=\"Edit\"]");
        editButton.shouldNotBe(visible, TimeUtils.TIMEOUT_XXL);
        caseDeleteIcon.shouldBe(visible, TimeUtils.TIMEOUT_XXL).scrollIntoView(true);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyCaseDoesntHaveDeletedStatusAndEditButtonDisplayed() {
        SelenideElement caseDeleteIcon = $x("//lightning-icon[@title='Deleted']");
        SelenideElement editButton = $x("//button[@title=\"Edit\"]");
        caseDeleteIcon.shouldNotBe(visible, Duration.ofSeconds(20));
        editButton.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen provideJustificationAndClickOnDeleteButton() {
        SelenideElement caseDeleteJustification = $x("//label[contains(text(),'Case Delete Justification Other')]//following::textarea");
        caseDeleteJustification.shouldBe(visible, Duration.ofSeconds(20)).setValue("Case Delete");
        SelenideElement deleteCaseButton = $x("//button[contains(text(),'Delete Case')]");
        deleteCaseButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.refresh();
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen selectCaseDelete() {
        caseDeleteButton.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    public ICaseProcessingItemScreen expandSectionAndOpenRecordByName(String sectionName, String recordName) {
        gridComponent.clickOnCellButtonThatContainsText(sectionName, recordName);
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyCaseOwner(String caseOwner) {
        caseOwnerName.shouldBe(visible,Duration.ofSeconds(20))
                .scrollIntoView("{behavior: \"auto\", block: \"center\", inline: \"center\"}")
                .shouldHave(text(caseOwner));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

    @Override
    public ICaseProcessingItemScreen verifyCaseBusinessUnit(String caseBusinessUnit) {
        caseBusinessUnitName.shouldBe(visible,Duration.ofSeconds(20))
                .scrollIntoView("{behavior: \"auto\", block: \"center\", inline: \"center\"}")
                .shouldHave(text(caseBusinessUnit));
        return CaseIntakePageFactory.getCasePreocessingItemScreen();
    }

}
