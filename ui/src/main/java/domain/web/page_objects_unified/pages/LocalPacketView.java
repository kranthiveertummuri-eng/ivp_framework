package domain.web.page_objects_unified.pages;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.codeborne.selenide.*;
import data.constans.UIStrings;
import data.models.caseprocessing.LocalPackageModel;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.overlays.caseprocessing.IImputabilityAssessmentOverlay;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.Objects;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static helpers.EnvironmentHelper.ENV;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class LocalPacketView implements ILocalPacketView {

    //private final SelenideElement parent=$x("//section[@class='tabContent active']");
    SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final SelenideElement editButton = $x("//section[contains(@class,'tabContent active')]//following::button[@title='Edit']");
    private final SelenideElement saveButton = $x("//section[contains(@class,'tabContent active')]//following::button[@title='Save']");
    private final SelenideElement discardEditMessage = $x("//ul[contains(@class,'splashPage')]/following::li[contains(text(),'Record in read-only as this Local Packet is discarded')]");
    private final SelenideElement closeDiscardEditMessage = $x("//ul[contains(@class,'splashPage')]/following::button[contains(text(),'Close')]");
    private final SelenideElement globalCaseLink = $x("//a[text()='Global Case']");
    private final SelenideElement deletedIcon = parent.$x(".//button[@data-iconlabel='Deleted']");
    private final SelenideElement toastMessage = $x("//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage')]");


    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);
    private final GridComponent gridComponent = new GridComponent(parent);

    private SelenideElement quickLink(String linkText) {
        return parent.$x(".//*[@data-component-id='CSR_LocalQuickLinks']//a[text()='" +linkText+ "']");
    }
    private SelenideElement pageHeader(String headerText) {
        return $x("//*[name()='h2' or name()='h3'][.//text()='" + headerText + "']");
    }
    private SelenideElement deletedIconTooltipGridCell(String label) {
        return parent.$x(".//lightning-primitive-cell-factory[contains(@data-label,'" + label + "')]");
    }
    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = $x("//label[text()='" + comboboxName + "']").parent().parent().parent().$x(".//input");
        comboboxInput.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(enabled, Duration.ofSeconds(30));
        JavaScriptFunction.scrollIntoView(comboboxInput);
        comboboxInput.clear();
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    @Override
    public ILocalPacketView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyEditButtonAvailability() {
        editButton.should(Condition.exist);
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyEditButtonNotAvailable() {
        editButton.shouldNot(Condition.exist);
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketFullViewEdit clickEditButton() {
        editButton.shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        Selenide.sleep(5000);
        return UnifiedPageFactory.getLocalPacketFullViewEdit();
    }

    @Override
    public ILocalPacketView clickSaveButton() {
        saveButton.shouldBe(Condition.enabled, Duration.ofSeconds(5)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView selectLanguage(String language) {
        JavaScriptFunction.waitForPageLoad();
        selectItem(parent, "Local Language", language);
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyDiscardedPacketEditMsg() {
        discardEditMessage.shouldBe(Condition.visible, Duration.ofSeconds(5));
        discardEditMessage.shouldBe(Condition.visible);
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView closeDiscardedPacketEditMsg() {
        closeDiscardEditMessage.shouldBe(Condition.visible, Duration.ofSeconds(5));
        closeDiscardEditMessage.shouldBe(Condition.visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCSRLocalId(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CSR_LOCAL_ID__LOCAL_MANAGEMENT_VIEW__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_A_C.CSR_LOCAL_ID__LOCAL_MANAGEMENT_VIEW__NA.getLocalizedLabel()), value, "CSR Local ID does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCaseNumber(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Case Number", value);
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyWorkflowStatus(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Workflow Status", value);
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCurrentCaseStage(String stage) {
        SelenideElement stageElement = parent.$x(String.format(".//div[@data-stagelabel = '%s' and @class = 'slds-path__item slds-is-current slds-is-active']", stage));
        TimeUtils.tryWaitUntil(() -> stageElement.scrollIntoView(INLINE_CENTER).exists(), TimeUtils.TIMEOUT_XXL);
        waitForHTML();
        Assert.assertTrue(stageElement.exists(), String.format("Current Case Stage is not '%s'", stage));
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCountry(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.COUNTRY__LOCAL_MANAGEMENT_VIEW__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_A_C.COUNTRY__LOCAL_MANAGEMENT_VIEW__NA.getLocalizedLabel()), value, "Country does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyLocalLanguageForReporting(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.LOCAL_LANGUAGE_FOR_REPORTING__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__LOCAL_PACKAGE_DETAILS.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.LOCAL_LANGUAGE_FOR_REPORTING__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__LOCAL_PACKAGE_DETAILS.getLocalizedLabel()), value, "Local Language For Reporting does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCaseVersion(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_VERSION__LOCAL_MANAGEMENT_VIEW__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_A_C.CASE_VERSION__LOCAL_MANAGEMENT_VIEW__NA.getLocalizedLabel()), value, "Case Version does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyManufacturerReceiptDate(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MANUFACTURER_RECEIPT_DATE__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_M_Z.MANUFACTURER_RECEIPT_DATE__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()), value, "Manufacturer Receipt Date does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }
    @Override
    public ILocalPacketView verifyPrimaryReporterCountry(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.PRIMARY_REPORTER_COUNTRY__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_M_Z.PRIMARY_REPORTER_COUNTRY__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()), value, "Primary Reporter Country does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }
    @Override
    public ILocalPacketView verifyCountryOfIncidence(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.COUNTRY_OF_INCIDENCE__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_A_C.COUNTRY_OF_INCIDENCE__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()), value, "Country Of Incidence does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCaseSerious(boolean value) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_A_C.CASE_SERIOUS__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()), value, "Case Serious does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCaseCausality(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_CAUSALITY__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_CAUSALITY__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()), value, "Case Causality does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyCaseListedness(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_LISTEDNESS__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_LISTEDNESS__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()), value, "Case Listedness does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }
    @Override
    public ILocalPacketView verifyMedicallyConfirmed(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MEDICALLY_CONFIRMED__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MEDICALLY_CONFIRMED__LOCAL_PACKAGE_NAME_OF_LOCAL_PACKAGE_COUNTRY_NAME__CASE_DETAILS.getLocalizedLabel()), value, "Medically Confirmed does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }
    @Override
    public ILocalPacketView verifyAllFields(LocalPackageModel localPackageModel) {
        if (Objects.nonNull(localPackageModel.getCsrLocalID())) {
            verifyCSRLocalId(localPackageModel.getCsrLocalID());
        }
        if (Objects.nonNull(localPackageModel.getCountry())) {
            verifyCountry(localPackageModel.getCountry());
        }
        if (Objects.nonNull(localPackageModel.getLocalLanguageForReporting())) {
            verifyLocalLanguageForReporting(localPackageModel.getLocalLanguageForReporting());
        }
        if (Objects.nonNull(localPackageModel.getCaseVersion())) {
            verifyCaseVersion(localPackageModel.getCaseVersion());
        }
        if (Objects.nonNull(localPackageModel.getManufacturerReceiptDate())) {
            verifyManufacturerReceiptDate(localPackageModel.getManufacturerReceiptDate());
        }
        if (Objects.nonNull(localPackageModel.getPrimaryReporterCountry())) {
            verifyPrimaryReporterCountry(localPackageModel.getPrimaryReporterCountry());
        }
        if (Objects.nonNull(localPackageModel.getCountryOfIncidence())) {
            verifyCountryOfIncidence(localPackageModel.getCountryOfIncidence());
        }
        if (Objects.nonNull(localPackageModel.getCaseSerious())) {
            verifyCaseSerious(localPackageModel.getCaseSerious());
        }
        if (Objects.nonNull(localPackageModel.getCaseCausality())) {
            verifyCaseCausality(localPackageModel.getCaseCausality());
        }
        if (Objects.nonNull(localPackageModel.getCaseListedness())) {
            verifyCaseListedness(localPackageModel.getCaseListedness());
        }
        if (Objects.nonNull(localPackageModel.getMedicallyConfirmed())) {
            verifyMedicallyConfirmed(localPackageModel.getMedicallyConfirmed());
        }
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketProdView clickLocalProductGridLink(String gridLink) {
        JavaScriptFunction.waitForHTML();
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.CSR_PRODUCT_LOCALS.getText(), gridLink);
        return UnifiedPageFactory.getLocalPacketProdView();
    }

    @Override
    public ILocalPacketProdFullViewEdit clickEditOnLocalProductGridLink(String gridLink) {
        gridComponent.clickOnEditButtonInRowThatContainsText(RelatedList.CSR_PRODUCT_LOCALS.getText(), gridLink);
        return UnifiedPageFactory.getLocalPacketProdFullViewEdit();
    }

    @Override
    public ILocalPacketProdView verifyIfLocalProductsGridIsDisplayed(boolean shouldBeDisplayed) {
        TimeUtils.tryWaitUntil(()->gridComponent.checkIfGridIsDisplayed(RelatedList.CSR_PRODUCT_LOCALS.getText()) == shouldBeDisplayed);
        Assert.assertEquals(gridComponent.checkIfGridIsDisplayed(RelatedList.CSR_PRODUCT_LOCALS.getText()), shouldBeDisplayed, "Local Product Grid displayed not as expected");
        return UnifiedPageFactory.getLocalPacketProdView();
    }

    @Override
    public ILocalPacketView clickEventsGridLink(String gridLink) {
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.EVENTS.getText(), gridLink);
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketEventProdAssessmentView clickEventProductAssessmentsGridLink(String gridLink) {
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.LOCAL_EVENT_PRODUCT_ASSESSMENT.getText(), gridLink);
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentView();
    }

    @Override
    public ILocalPacketEventProdAssessmentFullViewEdit clickEditOnLocalEventProductAssessmentsGridLink(String gridLink) {
        gridComponent.clickOnEditButtonInRowThatContainsText(RelatedList.LOCAL_EVENT_PRODUCT_ASSESSMENT.getText(), gridLink);
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentFullViewEdit();
    }

    @Override
    public ILocalPacketNarrativeCommentsView clickNarrativeCaseCommentsGridLink(String gridLink) {
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.NARRATIVE_AND_CASE_COMMENTS.getText(), gridLink);
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsView();
    }
    @Override
    public ILocalPacketNarrativeCommentsFullViewEdit clickOnEditNarrativeCaseCommentsGridLink(String gridLink) {
        gridComponent.clickOnEditButtonInRowThatContainsText(RelatedList.NARRATIVE_AND_CASE_COMMENTS.getText(), gridLink);
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsFullViewEdit();
    }
    @Override
    public IAttachmentFullViewEdit addNewAttachment() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()));
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public ILocalPacketView clickDevicesGridLink(String gridLink) {
        clickLPGridLink("Devices", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView clickVaccinesGridLink(String gridLink) {
        clickLPGridLink("Vaccines", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView clickLPGridLink(String labelName, String linkValue) {
        JavaScriptFunction.waitForPageLoad();
        //  SelenideElement gridLink = $x("//section[@class='tabContent active' or @class='layoutContent stage panelSlide hasFixedFooter' or contains(@class,'layoutContent stage')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[@name='view' and @title='" + linkValue + "']");
        SelenideElement gridLink = $x("//section[@class='tabContent active' or @class='layoutContent stage panelSlide']//span[@title= '" + labelName + "']/ancestor::span[contains(@class, '_Grid')]//button[@name='view' and @title='" + linkValue + "']");
        gridLink.shouldBe(visible, Duration.ofSeconds(20));
        gridLink.shouldBe(visible, Duration.ofSeconds(20)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getLocalPacketView();
    }

    /*
     * Device = Product_Local_Device
     * Vaccine = Product_Local_Vaccine
     * Events = Prod_Reaction_Listedness_Local
     * Assessments = Prod_Reaction_Listedness_Local
     * Narrative = Assessment_Local
     * Attachment = Document
     * */
    @Override
    public ILocalPacketView verifyLPRecordCount(String labelName, int count) {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode("Local Pacaket record count - " + labelName);
        ElementsCollection gridLink = $$x("//section[@class='tabContent active' or @class='layoutContent stage panelSlide']//span[@title= '" + labelName + "']/ancestor::span[contains(@class, '_Grid')]//button[@name='edit']");
        System.out.println("gridLink.size() == count" + gridLink.size() + " == " + count);
        if (gridLink.size() == count) {
            extentTest.log(Status.PASS, "Local Packet record count - " + labelName + " | " + gridLink.size() + " == " + count);
        } else {
            extentTest.log(Status.FAIL, "Local Packet record count - " + labelName + " | " + gridLink.size() + " == " + count);
        }


        return UnifiedPageFactory.getLocalPacketView();
    }

    private void editFirstItemIsSectionBySectionName(String sectionName) {
        $$x("//section[contains(@class,'tabContent active')]//span[contains(text(), '" + sectionName +
                "')]/ancestor::span[contains(@class, '_Grid')]//button[@name='edit']/parent::*")
                .find(visible)
                .click(ClickOptions.usingJavaScript());
    }

    @Override
    public ILocalPacketView clickGlobalCaseLink() {
        globalCaseLink.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyGlobalLinkOpenPageWithHeader(String linkText, String header) {
        JavaScriptFunction.waitForHTML();
        String initialPageUrl = WebDriverRunner.url();
        for (int i =0; i < 5; i++) {
            if (quickLink(linkText).exists() && quickLink(linkText).isDisplayed()) {
                quickLink(linkText).execute(JavaScriptFunction.jsClick());
                TimeUtils.waitABit(TimeUtils.TIMEOUT_M);
            } else {
                break;
            }
        }
        JavaScriptFunction.waitForHTML();
        UnifiedPageFactory.getLocalPacketView().verifyPageHeader(header);
        JavaScriptFunction.waitForHTML();
        WebDriverRunner.getWebDriver().navigate().to(initialPageUrl);
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyPageHeader(String expectedHeader) {
        pageHeader(expectedHeader).shouldBe(visible, TimeUtils.TIMEOUT_XL);
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyUpcomingAndOverdueTasksListIsNotEmpty() {
        ElementsCollection tasks = parent.$$x(".//" +ENV.getCoreNameSpace() +"-task-container-widget//lightning-primitive-input-checkbox");
        tasks.shouldHave(CollectionCondition.sizeGreaterThan(1), TimeUtils.TIMEOUT_XL);
        tasks.get(0).scrollIntoView(INLINE_CENTER);
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyUpcomingTaskName(String expectedValue) {
        ElementsCollection tasks = parent.$$x(".//ivpbase-task-container-widget//button");
        tasks.find(attribute("title",expectedValue)).shouldBe(exist, TimeUtils.TIMEOUT_XL);
        tasks.get(0).scrollIntoView(INLINE_CENTER);
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyUpcomingTaskNameIsNonEditable(String expectedValue) {
        ElementsCollection tasks = parent.$$x(".//ivpbase-task-container-widget//button");
        tasks.find(attribute("title",expectedValue)).parent().parent().parent().$x(".//input")
                .shouldBe(Condition.disabled, TimeUtils.TIMEOUT_XL);
        tasks.get(0).scrollIntoView(INLINE_CENTER);
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyIfDeletedIconIsPresent(boolean shouldBePresent) {
        TimeUtils.tryWaitUntil(()-> deletedIcon.exists());
        Assert.assertEquals(deletedIcon.exists(), shouldBePresent, "Deleted icon state is not as expected");
        return UnifiedPageFactory.getLocalPacketView();
    }
    @Override
    public ILocalPacketView verifyToastMessage(String message) {
        toastMessage.shouldBe(visible).shouldHave(text(message));
        return UnifiedPageFactory.getLocalPacketView();
    }
    @Override
    public ILocalPacketView clickDeletedIcon() {
        deletedIcon.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyDeletedIconTooltipFieldsAreNotEmpty() {
        JavaScriptFunction.waitForHTML();
        Assert.assertFalse(deletedIconTooltipGridCell(UIStrings.LOCAL_PACKET_DELETE_DATE).shouldBe(visible).getText().isEmpty(), UIStrings.LOCAL_PACKET_DELETE_DATE + " should not be empty");
        Assert.assertFalse(deletedIconTooltipGridCell(UIStrings.LOCAL_PACKET_DELETE_JUSTIFICATION).shouldBe(visible).getText().isEmpty(), UIStrings.LOCAL_PACKET_DELETE_JUSTIFICATION + " should not be empty");
        Assert.assertFalse(deletedIconTooltipGridCell(UIStrings.LOCAL_PACKET_DELETE_JUSTIFICATION_OTHER).shouldBe(visible).getText().isEmpty(), UIStrings.LOCAL_PACKET_DELETE_JUSTIFICATION_OTHER + " should not be empty");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public IImputabilityAssessmentOverlay clickAddNewImputabilityAssessment(){
        gridComponent.clickNewButtonOnGrid(RelatedList.IMPUTABILITY_ASSESSMENT.getText());
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public IImputabilityAssessmentOverlay clickOnEditImputabilityAssessmentGridLink(String gridLink) {
        gridComponent.clickOnEditButtonInRowThatContainsText(RelatedList.IMPUTABILITY_ASSESSMENT.getText(), gridLink);
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public ILocalPacketView verifyUndeleteDate(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_DATE__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_DATE__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel()), value, "Undelete Date does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyUndeleteJustification(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_JUSTIFICATION__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_JUSTIFICATION__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel()), value, "Undelete Justification does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyUndeleteJustificationOther(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_JUSTIFICATION_OTHER__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_JUSTIFICATION_OTHER__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel()), value, "Undelete Justification Other does not match");
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyDeleteJustification(String value) {
        deletedIconTooltipGridCell(UiSheetLabelsFromSnowflake_D_L.DELETE_JUSTIFICATION__LOCAL_PACKAGE_DELETE__NA.getLocalizedLabel())
                .shouldBe(visible, TimeUtils.TIMEOUT_L).shouldHave(text(value));
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyDeleteJustificationOther(String value) {
        deletedIconTooltipGridCell(UiSheetLabelsFromSnowflake_D_L.DELETE_JUSTIFICATION_OTHER__LOCAL_PACKAGE_DELETE__NA.getLocalizedLabel())
                .shouldBe(visible, TimeUtils.TIMEOUT_L).shouldHave(text(value));
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView verifyDeleteDate(String value) {
        deletedIconTooltipGridCell(UiSheetLabelsFromSnowflake_D_L.DELETE_DATE__LOCAL_PACKAGE_DELETE__NA.getLocalizedLabel())
                .shouldBe(visible, TimeUtils.TIMEOUT_L).shouldHave(text(value));
        return UnifiedPageFactory.getLocalPacketView();
    }

}
