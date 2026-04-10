package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import data.SystemProperties;
import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.caseintake.Button;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.overlays.ICopyCaseOverlay;
import domain.web.page_objects_unified.overlays.IDeleteAttachmentJustificationOverlay;
import domain.web.page_objects_unified.overlays.IProceedRecordGlobalFormsOverlay;
import domain.web.page_objects_unified.overlays.IQueryLetterFullView;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.overlays.caseintake.ITask;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;
import data.sobjectfields.ProductFields;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.DateUtil;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.constans.UIStrings.REFERENCE_ID;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.LocalizationUtils.translate;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.TimeUtils.waitABit;
import static utils.TimeUtils.TIMEOUT_L;
import static utils.TimeUtils.TIMEOUT_XL;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CaseDetails implements ICaseDetails {

    private final SelenideElement pageParentElement = $x("//div[contains(@class,'windowViewMode-maximized')]");
    private final FullViewComponent fullViewComponent = new FullViewComponent(pageParentElement);
    private final GridComponent gridComponent = new GridComponent(pageParentElement);
    private SelenideElement queryLetterWidget = pageParentElement.$x(".//flexipage-component2[.//*[contains(h2,  '" + UIStrings.QUERY_LETTERS + "')]]");
    private ElementsCollection queryLetterWidgetTableRows = queryLetterWidget.$$x(".//tbody/tr");
    private SelenideElement caseErrorsWarningsWidget = pageParentElement.$x(".//flexipage-component2[.//*[contains(h2,  '" + UIStrings.CASE_ERRORS_WARNINGS + "')]]");
    private SelenideElement csrNavigationWidget = pageParentElement.$x(".//flexipage-component2[.//*[contains(span,  '" + UIStrings.CSR_NAVIGATION + "')]]");
    private SelenideElement theQueryLetterWasSentSuccessfullyPopUp = $x(".//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage') and (contains(text(), '" + LocalizationUtils.translate(UIStrings.THE_QUERY_LETTER_WAS_SENT_SUCCESSFULLY) + "'))]");
    private SelenideElement theQueryLetterWasSavedSuccessfullyPopUp = $x(".//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage') and (contains(text(), '" + LocalizationUtils.translate(UIStrings.THE_QUERY_LETTER_WAS_SAVED_SUCCESSFULLY) + "'))]");

    private ElementsCollection sourceDocumentTableRows = pageParentElement.$$x(".//article[contains(.//header//text(), '" + LocalizationUtils.translate(UIStrings.SOURCE_DOCUMENTS) + "')]//tbody/tr");
    private SelenideElement sourceDocumentsGridHeader = pageParentElement.$x(".//header[contains(.//text(), '" + LocalizationUtils.translate(UIStrings.SOURCE_DOCUMENTS) + "')]");

    private SelenideElement refeshButton = pageParentElement.$x(".//a[text()='" + LocalizationUtils.translate(UIStrings.REFRESH) + "']");
    private SelenideElement scheduledCaseComparisonWidgetParent = pageParentElement.$x(".//flexipage-component2[contains(@data-component-id, 'fCCMScheduledComparisonSideBar')]");
    private ElementsCollection scheduledCaseComparisonRows = scheduledCaseComparisonWidgetParent.$$x(".//tbody/tr");
    private ElementsCollection scheduledCaseComparisonCompareButtons = scheduledCaseComparisonWidgetParent.$$x(".//button[text()='" + Button.COMPARE.getName() + "']");
    private ElementsCollection scheduledCaseComparisonStatuses = scheduledCaseComparisonWidgetParent.$$x(".//td[contains(@data-col-key-value, 'Status__c')]");
    private ElementsCollection scheduledCaseComparisonColumnHeaders = scheduledCaseComparisonWidgetParent.$$x(".//thead//th//span[contains(@class, 'slds-truncate')]");
    private ElementsCollection scheduledCaseComparisonCells = scheduledCaseComparisonWidgetParent.$$x(".//tr//lightning-base-formatted-text");
    private SelenideElement scheduledCaseComparisonRefreshButtons = scheduledCaseComparisonWidgetParent.$x(".//button[.//text()='" + Button.REFRESH.getName() + "']");
    private SelenideElement getSettingsMenuOption(String option) {
        return pageParentElement.$x(".//a[@role='menuitem'][.//text()='" + option + "']");
    }

    private SelenideElement queryLetterFieldByQueryLetterIdId(String field, int letterId) {
        return queryLetterWidget.$x(".//tr[.//button[text()='" + letterId + "']]//td[@data-label = '" + field + "']");
    }

    private By queryLetterWidgetFirstHyperlinkForTimestamp(String timestamp) {
        return By.xpath(".//flexipage-component2[.//*[contains(h2,  '" + UIStrings.QUERY_LETTERS + "')]]//tr[.//lightning-primitive-cell-factory[@data-label = '" + UIStrings.TIMESTAMP + "'][.//*[contains(text(), '" + timestamp + "')]]]//button[@name='viewDetails']");
    }

    private By queryLetterWidgetFirstRowDeleteIcon() {
        return By.xpath(".//flexipage-component2[.//*[contains(h2,  '" + UIStrings.QUERY_LETTERS + "')]]//tr[.//lightning-primitive-cell-factory[@data-label = '" + UIStrings.TIMESTAMP + "']]//button[@name='deleteRecord']");
    }

    private static final String SCROLL_TO_CENTER_PARAMETR = "{block: 'center', inline: 'nearest'}";

    @Override
    public ICaseDetails closeTab() {
        SelenideElement closeTabXpath = $x("(.//button[@tabindex][contains(@title, 'Close ')])[last()]");
        closeTabXpath.click();
        waitForHTML();
        Selenide.sleep(1000);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails waitUntilLoaded() {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfGridIsDisplayed(LocalizationUtils.translate(RelatedList.PATIENT.getText())), TimeUtils.TIMEOUT_XXXL);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails createCaseFromIntake() {
        // Create Case from Intake
        CaseIntakePageFactory.getIntakeScreenPage()
                .clickSettingsDropDownAndCreateNewCaseButton()
                .clickCreateCasePopup()
                .verifyNewCaseCreated()
                .getCaseNumber();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails createCaseFromIntake(AppUser appUser) {
        // Create Case from Intake
        CaseIntakePageFactory.getIntakeScreenPage()
                .clickSettingsDropDown()
                .verifyCreateNewCaseButtonIsEnabled()
                .clickCreateNewCaseButton()
                .clickCreateCasePopup()
                .verifyNewCaseCreated()
                .getCaseNumber(appUser);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseComparisonPage openFollowUp(String followUpToOpen) {
        SelenideElement followUpToOpenXpath = $x(".//a[text()='" + followUpToOpen + "']");
        followUpToOpenXpath.shouldBe(Condition.visible, Duration.ofSeconds(50)).shouldBe(Condition.enabled, Duration.ofSeconds(50)).click(ClickOptions.usingJavaScript());
        waitForSpinnerToDisappear();
        Selenide.sleep(30000);
        return CaseIntakePageFactory.getCaseComparisonPage();
    }

    @Override
    public IInitialFollowUpFullView openInitialFollowUp(String followUpToOpen) {
        gridComponent
                .clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.INITIAL_FOLLOW_UP.getText()), followUpToOpen);
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }

    @Override
    public IInitialFollowUpFullView clickOnInitialFollowUpLink(String followUpToOpen) {
        gridComponent
                .clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.INITIAL_FOLLOW_UP.getText()), followUpToOpen);
        return UnifiedPageFactory.getInitialFollowUpFullView();
    }

    @Override
    public ICaseComparisonPage verifyFollowUpPresent(String followUpToVerify) {
        SelenideElement followUpToVerifyXpath = $x(".//a[text()='" + followUpToVerify + "']");
        followUpToVerifyXpath.shouldBe(Condition.visible, Duration.ofSeconds(50)).shouldBe(Condition.enabled, Duration.ofSeconds(50));
        waitForSpinnerToDisappear();
        Selenide.sleep(30000);
        return CaseIntakePageFactory.getCaseComparisonPage();
    }

    @Override
    public String getCaseId() {
        return WebDriverRunner.getWebDriver().getCurrentUrl().replaceAll(".*Case/(.*)/", "$1");
    }

    // Attachment related list
    @Override
    public IAttachmentFullViewEdit clickNewAttachment() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()));
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }
    @Override
    public IAttachmentFullViewEdit clickAttachmentEditButton(String attachmentName) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), attachmentName);
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }
    @Override
    public IDeleteAttachmentJustificationOverlay clickAttachmentDeleteButton(String attachmentName) {
        gridComponent.clickOnDeleteButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), attachmentName);
        return UnifiedPageFactory.getDeleteAttachmentJustificationOverlay();
    }
    @Override
    public IAttachmentFullView verifyAttachmentsGridContainsItem(String attachmentName, boolean shouldBePresent) {
        TimeUtils.tryWaitUntil(()->gridComponent.checkIfRowWithTextExists(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), attachmentName) == shouldBePresent);
        Assert.assertEquals(gridComponent.checkIfRowWithTextExists(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), attachmentName), shouldBePresent, "Attachment presence is not as expected");
        return UnifiedPageFactory.getAttachmentFullView();
    }
    @Override
    public IAttachmentFullView verifyAttachmentEditButtonIsEnabled(String cellText, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(()->gridComponent.checkIfEditButtonIsEnabledInRowThatContainsText(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), cellText), TimeUtils.TIMEOUT_XXL);
        Assert.assertEquals(gridComponent.checkIfEditButtonIsEnabledInRowThatContainsText(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), cellText), shouldBeEnabled, "Attachment edit button enabled state is not as expected");
        return UnifiedPageFactory.getAttachmentFullView();
    }
    @Override
    public IAttachmentFullView verifyAttachmentDeleteButtonIsEnabled(String cellText, boolean shouldBeEnabled) {
        Assert.assertEquals(gridComponent.checkIfDeleteButtonIsEnabledInRowThatContainsText(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), cellText), shouldBeEnabled, "Attachment delete button enabled state is not as expected");
        return UnifiedPageFactory.getAttachmentFullView();
    }


    // Initial/Follow up related list
    @Override
    public ICaseDetails expandInitialFollowUpGrid() {
        gridComponent.expandGrid(LocalizationUtils.translate(RelatedList.INITIAL_FOLLOW_UP.getText()));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyMrdInInitialFollowUP(String date) {
        String obtainedMrd = gridComponent.getCellTextByPartialColumnName(RelatedList.INITIAL_FOLLOW_UP.getText(), "", "Manufacturer Receipt Date");
        Assert.assertEquals(obtainedMrd, date);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyLrdInInitialFollowUP(String initialFollowUp, String date) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getCellTextByPartialColumnName(translate(RelatedList.INITIAL_FOLLOW_UP.getText()), initialFollowUp,UiSheetLabelsFromSnowflake_D_L.LOCAL_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel()).equals(date));
        Assert.assertEquals(gridComponent.getCellTextByPartialColumnName(RelatedList.INITIAL_FOLLOW_UP.getText(), initialFollowUp, UiSheetLabelsFromSnowflake_D_L.LOCAL_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel()), date);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyCrdInInitialFollowUP(String initialFollowUp, String date) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getCellTextByPartialColumnName(translate(RelatedList.INITIAL_FOLLOW_UP.getText()), initialFollowUp,UiSheetLabelsFromSnowflake_A_C.CENTRAL_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel()).equals(date));
        Assert.assertEquals(gridComponent.getCellTextByPartialColumnName(RelatedList.INITIAL_FOLLOW_UP.getText(), initialFollowUp, UiSheetLabelsFromSnowflake_A_C.CENTRAL_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel()), date);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    // Product related list
    @Override
    public ICaseDetails expandProducts() {
        gridComponent.expandGrid(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IProductFullViewEdit clickNewProduct() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()));
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullView clickOnProductInGrid(String productName) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productName));
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView clickOnProductInGridWithOrder(String sectionName, String productName, int order) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productName));
        SelenideElement recordButton = $x("(//div[contains(@class,'windowViewMode-maximized')][.//span[contains(text(),'" + sectionName + "')]]//button[@title='" + productName + "'])[" + order + "]");
        recordButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IReporterFullView clickOnReporterInGrid(String reporter) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.REPORTERS.getText()), reporter));
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.REPORTERS.getText()), reporter);
        return UnifiedPageFactory.getReporterFullView();
    }

    @Override
    public ITask openCreatedTask(String taskSubject) {
        refeshButton.execute(JavaScriptFunction.jsClick());
        gridComponent.clickOnTaskButtonThatContainsText(taskSubject);
        return UnifiedPageFactory.getTaskView();
    }

    @Override
    public IProductFullViewEdit clickProductEditIcon(String gridLink) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), gridLink), TimeUtils.TIMEOUT_XXL);
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), gridLink);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit clickInitialFollowUpEditIcon(String gridLink) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.INITIAL_FOLLOW_UP.getText()), gridLink),
                TimeUtils.TIMEOUT_XXL);
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.INITIAL_FOLLOW_UP.getText()), gridLink);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public ICaseDetails verifyProductEncoding(String productNameAsReported, boolean shouldBeEncoded) {
        TimeUtils.tryWaitUntil(() -> !gridComponent.checkIfRowWithTextHasEncodingAwaitingCell(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported), TimeUtils.TIMEOUT_XXL);
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextHasEncodedCell(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported) == shouldBeEncoded, TimeUtils.TIMEOUT_XXL);
        Assert.assertEquals(gridComponent.checkIfRowWithTextHasEncodedCell(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported), shouldBeEncoded);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyProductEncoding(String productNameAsReported, ProductEncoding productEncoding) {
        TimeUtils.tryWaitUntil(() -> !gridComponent.checkIfRowWithTextHasEncodingAwaitingCell(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported), TimeUtils.TIMEOUT_XXL);
        TimeUtils.tryWaitUntil(() -> gridComponent.getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported, UiSheetLabelsFromSnowflake_A_C.CODED__CASE_OVERVIEW__PRODUCTS.getLocalizedLabel()).equals(LocalizationUtils.translate(productEncoding.getEncodingText())), TimeUtils.TIMEOUT_XXL);
        Assert.assertEquals(gridComponent.getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported, UiSheetLabelsFromSnowflake_A_C.CODED__CASE_OVERVIEW__PRODUCTS.getLocalizedLabel()), LocalizationUtils.translate(productEncoding.getEncodingText()), productNameAsReported + " encoding is not as expected");
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyProductEncodingWithDuplicateNames(String productNameAsReported) {
        TimeUtils.tryWaitUntil(() -> !gridComponent.checkIfRowWithTextHasEncodingAwaitingCell(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported), TimeUtils.TIMEOUT_XXL);
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTwoTextFieldsExists(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported, UIStrings.CODED), TimeUtils.TIMEOUT_XXL);
        gridComponent.checkIfRowWithTwoTextFieldsExists(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported, UIStrings.CODED);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyOrderOfColumnsInProductsGrid(List<String> listOfColumns) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumns(LocalizationUtils.translate(RelatedList.PRODUCTS.getText())).equals(listOfColumns));
        Assert.assertEquals(gridComponent.getListOfGridColumns(LocalizationUtils.translate(RelatedList.PRODUCTS.getText())), listOfColumns);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyProductNameInProductsGrid(String productNameAsReported) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported), TimeUtils.TIMEOUT_XXL);
        Assert.assertTrue(gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyGenericNameInProductsGrid(String productNameAsReporting, String genericName) {
        TimeUtils.tryWaitUntil(() -> genericName.equals(gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), LocalizationUtils.translate(productNameAsReporting), LocalizationUtils.translate(ProductFields.GENERIC_NAME_EN.getLabel()))));
        Assert.assertEquals(genericName, gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), LocalizationUtils.translate(productNameAsReporting), LocalizationUtils.translate(ProductFields.GENERIC_NAME_EN.getLabel())));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyProductIdentifierInProductsGrid(String productNameAsReporting, String productIdentifier) {
        TimeUtils.tryWaitUntil(() -> productIdentifier.equals(gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), LocalizationUtils.translate(productNameAsReporting), UiSheetLabelsFromSnowflake_M_Z.PRODUCT_IDENTIFIER__CASE_OVERVIEW__PRODUCTS.getLocalizedLabel())));
        Assert.assertEquals(gridComponent.getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), LocalizationUtils.translate(productNameAsReporting), UiSheetLabelsFromSnowflake_M_Z.PRODUCT_IDENTIFIER__CASE_OVERVIEW__PRODUCTS.getLocalizedLabel()),
                productIdentifier);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyProductIndicatorInProductsGrid(String productNameAsReporting, String productIndicator) {
        TimeUtils.tryWaitUntil(() -> productIndicator.equals(gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), LocalizationUtils.translate(productNameAsReporting), LocalizationUtils.translate(ProductFields.PRODUCT_INDICATOR.getLabel()))));
        Assert.assertEquals(productIndicator, gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), LocalizationUtils.translate(productNameAsReporting), LocalizationUtils.translate(ProductFields.PRODUCT_INDICATOR.getLabel())));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyProductTypeInProductsGrid(String productNameAsReporting, String productType) {
        TimeUtils.tryWaitUntil(() -> productType.equals(gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), LocalizationUtils.translate(productNameAsReporting), LocalizationUtils.translate(UIStrings.PRODUCT_TYPE))));
        Assert.assertEquals(productType, gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), LocalizationUtils.translate(productNameAsReporting), LocalizationUtils.translate(UIStrings.PRODUCT_TYPE)));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyProductGridValues(List<String> productValues) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.PRODUCTS.getText()), translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel())).size() == productValues.size());
        Assert.assertEquals(Set.copyOf(gridComponent.getListOfGridColumnValues(translate(RelatedList.PRODUCTS.getText()), translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel()))), Set.copyOf(productValues));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyProductsCount(int count) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.PRODUCTS.getText()), translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel())).size() == count);
        Assert.assertEquals(gridComponent.getListOfGridColumnValues(translate(RelatedList.PRODUCTS.getText()), translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel())).size(), count, "Wrong Products count in grid");
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    // Study related list
    @Override
    public IStudyFullViewEdit clickNewStudy() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.STUDY.getText()));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullView clickOnStudyInGrid(String protocolId) {
        gridComponent.expandGrid(LocalizationUtils.translate(RelatedList.STUDY.getText()));
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.STUDY.getText()), protocolId);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public ICaseDetails verifyProductsGridContainsItem(String productName) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productName));
        Assert.assertTrue(gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productName));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyStudyGridValues(List<String> studyValues) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.STUDY.getText()), translate(UIStrings.PROTOCOL_ID)).size() == studyValues.size());
        Assert.assertEquals(Set.copyOf(gridComponent.getListOfGridColumnValues(translate(RelatedList.STUDY.getText()), translate(UIStrings.PROTOCOL_ID))), Set.copyOf(studyValues));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    // Study Arms related list
    @Override
    public ICaseDetails verifyOrderOfColumnsInStudyArmGrid(List listOfColumns) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfGridContainsColumnsInCertainOrder(LocalizationUtils.translate(RelatedList.STUDY_ARMS.getText()), listOfColumns) == true);
        Assert.assertEquals(gridComponent.checkIfGridContainsColumnsInCertainOrder(LocalizationUtils.translate(RelatedList.STUDY_ARMS.getText()), listOfColumns), true);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IStudyArmFullView clickOnStudyArmInGrid(String studyArmName) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.STUDY_ARMS.getText()), studyArmName);
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public ICaseDetails verifyStudyArmsGridContainsItem(String studyArmName) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.STUDY_ARMS.getText()), studyArmName));
        Assert.assertTrue(gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.STUDY_ARMS.getText()), studyArmName));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyStudyArmsGridValues(List<String> studyArmsValues) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.STUDY_ARMS.getText()), translate(UIStrings.STUDY_ARM_NAME)).size() == studyArmsValues.size());
        Assert.assertEquals(Set.copyOf(gridComponent.getListOfGridColumnValues(translate(RelatedList.STUDY_ARMS.getText()), translate(UIStrings.STUDY_ARM_NAME))), Set.copyOf(studyArmsValues));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    // Event related list
    @Override
    public IEventFullViewEdit clickNewEvent() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.EVENTS.getText()));
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IEventFullView clickOnEventInGrid(String event) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfGridIsDisplayed(RelatedList.EVENTS.getText()));
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(RelatedList.EVENTS.getText(), event));
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.EVENTS.getText()), event);
        waitForHTML();
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullViewEdit clickEventEditIcon(String event) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.EVENTS.getText()), event);
        return UnifiedPageFactory.getEventFullViewEdit();
    }

    @Override
    public IDeleteRowOverlay clickEventDeleteIcon(String event) {

        UnifiedPageFactory.getCaseProcessingComponents().clickGridDeleteIcon(UIStrings.EVENT_AS_REPORTED,event);
        Selenide.sleep(3000);

        return CaseIntakePageFactory.getDeleteRowOverlay();
    }

    @Override
    public ICaseDetails verifyEventEncoding(String eventAsReported, boolean shouldBeEncoded) {
        TimeUtils.tryWaitUntil(() -> !gridComponent.checkIfRowWithTextHasEncodingAwaitingCell(LocalizationUtils.translate(RelatedList.EVENTS.getText()), eventAsReported), TimeUtils.TIMEOUT_XXL);
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextHasEncodedCell(LocalizationUtils.translate(RelatedList.EVENTS.getText()), eventAsReported) == shouldBeEncoded, TimeUtils.TIMEOUT_XXL);
        Assert.assertEquals(gridComponent.checkIfRowWithTextHasEncodedCell(LocalizationUtils.translate(RelatedList.EVENTS.getText()), eventAsReported), shouldBeEncoded);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    // Parent
    @Override
    public IParentFullViewEdit clickNewParent() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PARENT.getText()));
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullView clickOnParentInGrid(String initials) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.PARENT.getText()), initials);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    // Patient
    @Override
    public IPatientFullViewEdit clickNewPatient() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PATIENT.getText()));
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public ICaseDetails expandPatients() {
        gridComponent.expandGrid(LocalizationUtils.translate(RelatedList.PATIENT.getText()));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IPatientFullViewEdit clickPatientEditIcon(String gridLink) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.PATIENT.getText()), gridLink);
        waitUntilLoaded();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullView clickOnPatientInGrid(String initials) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.PATIENT.getText()), initials);
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    // Event-Product Assessment
    @Override
    public ICaseDetails expandEventProductAssessment() {
        gridComponent.expandGrid(LocalizationUtils.translate(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText()));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IEventProductAssessmentFullView clickOnEventProductAssessmentInGrid(String event) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText()), event);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullViewEdit clickOnEventProductAssessmentEditIcon(String event) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText()), event);
        return UnifiedPageFactory.getEventProductAssessmentFullViewEdit();
    }

    // Reporters
    @Override
    public ICaseDetails expandReporters() {
        gridComponent.expandGrid(RelatedList.REPORTERS.getText());
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IReporterFullViewEdit clickNewReporter() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.REPORTERS.getText()));
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public IReporterFullViewEdit clickReporterEditIcon(String cellText) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.REPORTERS.getText()), cellText);
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    // Narrative and Case Comments
    @Override
    public INarrativeCaseCommentsFullViewEdit clickNewNarrative() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.NARRATIVE_AND_CASE_COMMENTS.getText()));
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit clickNarrativeEditIcon(String cellText) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.NARRATIVE_AND_CASE_COMMENTS.getText()), cellText);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit clickNarrativeEditIconAndWaitBefore(String cellText) {
        // workaround for empty Narrative if edited right after Save
        Selenide.refresh();
        waitABit(TimeUtils.TIMEOUT_L);
        waitUntilLoaded();
        waitABit(TimeUtils.TIMEOUT_L);
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.NARRATIVE_AND_CASE_COMMENTS.getText()), cellText);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullView clickOnNarrativeInGrid(String narrativeAndCaseComment) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.NARRATIVE_AND_CASE_COMMENTS.getText()), narrativeAndCaseComment);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public ICaseDetails verifyThatNarrativeAndCaseCommentGridContainsItem(String caseNarrative) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(translate(RelatedList.NARRATIVE_AND_CASE_COMMENTS.getText()), caseNarrative));
        Assert.assertTrue(gridComponent.checkIfRowWithTextExists(RelatedList.NARRATIVE_AND_CASE_COMMENTS.getText(), caseNarrative));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    // Study
    @Override
    public IStudyFullViewEdit clickStudyEditIcon(String gridLink) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate("Study"), gridLink);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public ICaseDetails verifyStudyEncoding(String protocolId, boolean shouldBeEncoded) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextHasEncodedCell(LocalizationUtils.translate(RelatedList.STUDY.getText()), protocolId) == shouldBeEncoded);
        Assert.assertEquals(gridComponent.checkIfRowWithTextHasEncodedCell(LocalizationUtils.translate(RelatedList.STUDY.getText()), protocolId), shouldBeEncoded);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyStudyArmsEncoding(String studyArmName, boolean shouldBeEncoded) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextHasEncodedCell(LocalizationUtils.translate(RelatedList.STUDY_ARMS.getText()), studyArmName) == shouldBeEncoded);
        Assert.assertEquals(gridComponent.checkIfRowWithTextHasEncodedCell(LocalizationUtils.translate(RelatedList.STUDY_ARMS.getText()), studyArmName), shouldBeEncoded);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyStudyArmsCount(int expectedCount) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getRowsCount(LocalizationUtils.translate(RelatedList.STUDY_ARMS.getText())) == expectedCount);
        Assert.assertEquals(gridComponent.getRowsCount(LocalizationUtils.translate(RelatedList.STUDY_ARMS.getText())), expectedCount);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails expandGridCaseLevel(String field) {
        gridComponent.expandGrid(field);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyClosedDate(String expectedClosedDate) {
        String actualClosedDate = $x("(//flexipage-pinned-header//div[@role='listbox']//div[contains(@class, 'slds-path__item')])[last()]")
                .shouldBe(visible, TimeUtils.TIMEOUT_XXL)
                .getText();
        Assert.assertEquals(actualClosedDate, expectedClosedDate);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails clickOnViewAll(String field) {
        gridComponent.clickViewAllButtonOnExpandedGrid(field);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyEventProductAssessmentGridContainsItem(String productName) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText()), productName), TimeUtils.TIMEOUT_XXL);
        Assert.assertTrue(gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText()), productName));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyQueryLetterWasSentSuccessfullyPopUpIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> theQueryLetterWasSentSuccessfullyPopUp.isDisplayed());
        Assert.assertTrue(theQueryLetterWasSentSuccessfullyPopUp.isDisplayed());
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyQueryLetterWasSavedSuccessfullyPopUpIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> theQueryLetterWasSavedSuccessfullyPopUp.isDisplayed());
        Assert.assertTrue(theQueryLetterWasSavedSuccessfullyPopUp.isDisplayed());
        waitForHTML();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyFirstTimestampUnderQueryLetterWidget(String timestamp) {
        pageParentElement.$(queryLetterWidgetFirstHyperlinkForTimestamp(timestamp))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(SCROLL_TO_CENTER_PARAMETR);
        Assert.assertTrue(pageParentElement.$(queryLetterWidgetFirstHyperlinkForTimestamp(timestamp)).isDisplayed());
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    private boolean refreshAndWaitUntilAddProductButtonIsDisplayed() {
        waitABit(TimeUtils.TIMEOUT_L);
        Selenide.refresh();
        waitABit(TimeUtils.TIMEOUT_L);
        waitUntilLoaded();
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfNewButtonIsDisplayed(LocalizationUtils.translate(RelatedList.PRODUCTS.getText())), TimeUtils.TIMEOUT_XXL);
        return gridComponent.checkIfNewButtonIsDisplayed(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()));
    }

    @Override
    public ICaseDetails verifyRowsCountInSourceDocumentsTable(int expectedCount) {
        TimeUtils.tryWaitUntil(() -> sourceDocumentTableRows.size() > 0, TimeUtils.TIMEOUT_L);
        Assert.assertEquals(sourceDocumentTableRows.size(), expectedCount);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyIfSourceDocumentsGridExists(boolean shouldExist) {
        TimeUtils.tryWaitUntil(() -> sourceDocumentsGridHeader.exists(), TimeUtils.TIMEOUT_L);
        Assert.assertEquals(sourceDocumentsGridHeader.exists(), shouldExist);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyQueryLetterWidgetIsLocatedRightAboveCaseErrorsWarnings() {
        String queryLetterWidgetSelectorAsString = "flexipage-component2[@data-component-id='" + SystemProperties.NAMESPACE_CORE + "_queryLettersRelatedList']";
        String caseErrorsWarningsSelectorAsString = "flexipage-component2[@data-component-id='CSRConsolidatedErrorsAndWarningsWrapper']";

        ElementsCollection siblingElementsBetweenQueryLetterWidgetAndCaseErrorsWarnings =
                $$x(".//*[preceding-sibling::"
                        + queryLetterWidgetSelectorAsString
                        + " and following-sibling::"
                        + caseErrorsWarningsSelectorAsString +
                        "]");

        int queryLetterWidgetBottomY = $(queryLetterWidget).shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(SCROLL_TO_CENTER_PARAMETR).getCoordinates().onPage().getY() + $(queryLetterWidget).getSize().getHeight();
        int caseErrorsWarningsWidgetTopY = $(caseErrorsWarningsWidget).shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(SCROLL_TO_CENTER_PARAMETR).getCoordinates().onPage().getY();

        Assert.assertTrue(queryLetterWidgetBottomY <= caseErrorsWarningsWidgetTopY, "Query Letter Widget is not above the Case Errors/Warnings, but should be above it");
        Assert.assertTrue(siblingElementsBetweenQueryLetterWidgetAndCaseErrorsWarnings.isEmpty(), "Some sibling elements are present between Query Letter Widget and Case Errors/Warnings Widget");
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyQueryLetterWidgetColumns(List<String> queryLetterWidgetColumns) {
        ElementsCollection existingColumns = queryLetterWidget.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .$$x(".//th[@role = 'gridcell']//span[@class='slds-truncate']");
        existingColumns.first().scrollIntoView(SCROLL_TO_CENTER_PARAMETR);
        Assert.assertEquals(existingColumns.texts(), queryLetterWidgetColumns);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyQueryLetterStatusInQlWidget(int queryLetterId, String status) {
        TimeUtils.tryWaitUntil(() -> queryLetterFieldByQueryLetterIdId(UiSheetLabelsFromSnowflake_M_Z.STATUS__QUERY_LETTER__QUERY_LETTER_WIDGET.getLocalizedLabel(), queryLetterId).scrollIntoView(SCROLL_TO_CENTER_PARAMETR).getText().equals(status), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(queryLetterFieldByQueryLetterIdId(UiSheetLabelsFromSnowflake_M_Z.STATUS__QUERY_LETTER__QUERY_LETTER_WIDGET.getLocalizedLabel(), queryLetterId).getText(), status);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyQueryLetterTimestampInQlWidget(int queryLetterId, String timestamp) {
        TimeUtils.tryWaitUntil(() -> queryLetterFieldByQueryLetterIdId(UIStrings.TIMESTAMP, queryLetterId).scrollIntoView(SCROLL_TO_CENTER_PARAMETR).getText().equals(timestamp), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(queryLetterFieldByQueryLetterIdId(UIStrings.TIMESTAMP, queryLetterId).getText(), timestamp);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyQueryLetterSenderInQlWidget(int queryLetterId, String sender) {
        TimeUtils.tryWaitUntil(() -> queryLetterFieldByQueryLetterIdId(UiSheetLabelsFromSnowflake_M_Z.SENDER__QUERY_LETTER__QUERY_LETTER_WIDGET.getLocalizedLabel(), queryLetterId).scrollIntoView(SCROLL_TO_CENTER_PARAMETR).getText().equals(sender), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(queryLetterFieldByQueryLetterIdId(UiSheetLabelsFromSnowflake_M_Z.SENDER__QUERY_LETTER__QUERY_LETTER_WIDGET.getLocalizedLabel(), queryLetterId).getText(), sender);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IQueryLetterViewAll clickViewAllOnQueryLetterWidget() {
        queryLetterWidget.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .$x(".//button[text()='" + UIStrings.VIEW_ALL + "']")
                .scrollIntoView(SCROLL_TO_CENTER_PARAMETR)
                .click();
        return UnifiedPageFactory.getQueryLetterViewAll();
    }

    @Override
    public ICaseDetails assignToSelfIfAddProductButtonIsAbsent() {
        JavaScriptFunction.waitForHTML(); waitABit();
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfNewButtonIsDisplayed(LocalizationUtils.translate(RelatedList.PRODUCTS.getText())), TimeUtils.TIMEOUT_XL);
        if (!gridComponent.checkIfNewButtonIsDisplayed(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()))) {
            for (int i = 0; i < 10; i++) {
                UnifiedPageFactory.getWrappedGlobalHeader()
                        .openMultifunctionalMenuAndClickMenuItem(UIStrings.ASSIGN_TO_SELF);
                if (refreshAndWaitUntilAddProductButtonIsDisplayed()) {
                    break;
                }
            }
        }
        if (!gridComponent.checkIfNewButtonIsDisplayed(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()))) {
            throw new RuntimeException("Not able to assign case to self");
        }
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICopyCaseOverlay clickCaseCopyFromMultiFunctionalMenu() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickMenuItem(UIStrings.COPY_CASE);
        return UnifiedPageFactory.getCopyCaseOverlay();
    }

    @Override
    public IQueryLetterFullView clickFirstQueryLetterInSidePanel() {
        pageParentElement.$(queryLetterWidgetFirstHyperlinkForTimestamp(""))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(SCROLL_TO_CENTER_PARAMETR)
                .click();
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public IGlobalHeader clickDeleteIconOnFirstQueryLetterInSidePanel() {
        pageParentElement.$(queryLetterWidgetFirstRowDeleteIcon())
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(SCROLL_TO_CENTER_PARAMETR)
                .click();
        return UnifiedPageFactory.getWrappedGlobalHeader();
    }

    @Override
    public IQueryLetterFullView verifyRowsCountInQueryLetterWidget(int expectedCount) {
        queryLetterWidget.scrollIntoView(SCROLL_TO_CENTER_PARAMETR);
        TimeUtils.tryWaitUntil(() -> pageParentElement.$$(queryLetterWidgetFirstRowDeleteIcon()).size() == expectedCount);
        Assert.assertEquals(pageParentElement.$$(queryLetterWidgetFirstRowDeleteIcon()).size(), expectedCount, "Query Letters count does not match");
        return UnifiedPageFactory.getQueryLetterFullView();
    }

    @Override
    public ICaseDetails verifyRowsCountInScheduledCaseComparisonWidget(int expectedCount) {
        waitForHTML();
        clickRefreshOnScheduledCaseComparisonWidget();
        scheduledCaseComparisonWidgetParent.scrollIntoView(INLINE_CENTER);
        scheduledCaseComparisonRows.shouldHave(CollectionCondition.size(expectedCount));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseComparisonPage clickCompareOnFirstItemInScheduledCaseComparisonWidget() {
        clickRefreshOnScheduledCaseComparisonWidget();
        scheduledCaseComparisonCompareButtons.shouldHave(CollectionCondition.sizeGreaterThan(0));
        scheduledCaseComparisonCompareButtons.get(0).scrollIntoView(INLINE_CENTER).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }
    @Override
    public ICaseDetails clickRefreshOnScheduledCaseComparisonWidget() {
        scheduledCaseComparisonRefreshButtons.shouldBe(visible).scrollIntoView(INLINE_CENTER).execute(jsClick());
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyColumnsInScheduledCaseComparisonWidget(List<String> expectedColumns) {
        scheduledCaseComparisonColumnHeaders.shouldHave(CollectionCondition.sizeGreaterThan(0));
        scheduledCaseComparisonColumnHeaders.get(0).scrollIntoView(INLINE_CENTER);
        Assert.assertEquals(scheduledCaseComparisonColumnHeaders.texts(), expectedColumns);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyGridValuesAreNotEmptyInScheduledCaseComparisonWidget() {
        scheduledCaseComparisonCells.shouldHave(CollectionCondition.sizeGreaterThan(2));
        scheduledCaseComparisonCells.get(0).scrollIntoView(INLINE_CENTER);
        for(SelenideElement cell: scheduledCaseComparisonCells) {
            cell.shouldNotBe(empty);
        }
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyStatusOfFirstItemInScheduledCaseComparisonWidget(String expectedStatus) {
        clickRefreshOnScheduledCaseComparisonWidget();
        scheduledCaseComparisonStatuses.shouldHave(CollectionCondition.sizeGreaterThan(0));
        scheduledCaseComparisonStatuses.get(0).scrollIntoView(INLINE_CENTER).shouldHave(text(expectedStatus));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyBUChangeHistoryTargetBU(String justification, String targetBU) {
        String actual = gridComponent.getCellText(RelatedList.BUSINESS_UNIT_CHANGE_HISTORY.getText(), justification, UIStrings.TARGET_BUSINESS_UNIT);
        Assert.assertEquals(actual, targetBU, "Wrong Target BU");
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyBUChangeHistoryOriginBU(String justification, String originBU) {
        String actual = gridComponent.getCellText(RelatedList.BUSINESS_UNIT_CHANGE_HISTORY.getText(), justification, UIStrings.ORIGIN_BUSINESS_UNIT);
        Assert.assertEquals(actual, originBU, "Wrong Origin BU");
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyBUChangeHistoryAssignedBy(String justification, String assignedBy) {
        String actual = gridComponent.getCellText(RelatedList.BUSINESS_UNIT_CHANGE_HISTORY.getText(), justification, UIStrings.ASSIGNED_BY);
        Assert.assertEquals(actual, assignedBy, "Wrong Assigned By");
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyBUChangeHistoryDateTime(String justification, LocalDateTime dateTime, int timeDiffMinutes) {
        String actual = gridComponent.getCellText(RelatedList.BUSINESS_UNIT_CHANGE_HISTORY.getText(), justification, UIStrings.DATE_TIME);
        long timeBetween = ChronoUnit.MINUTES.between(dateTime, DateUtil.convertZonedDateTimeToLocal(actual));
        Assert.assertTrue(timeBetween <= timeDiffMinutes);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyOrderOfColumnsInBusinessUnitChangeHistoryGrid(List<String> listOfColumns) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfGridContainsColumnsInCertainOrder(LocalizationUtils.translate(RelatedList.BUSINESS_UNIT_CHANGE_HISTORY.getText()), listOfColumns));
        Assert.assertTrue(gridComponent.checkIfGridContainsColumnsInCertainOrder(translate(RelatedList.BUSINESS_UNIT_CHANGE_HISTORY.getText()), listOfColumns));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyAttachmentPresent(String name) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), name));
        Assert.assertTrue(gridComponent.checkIfRowWithTextExists(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), name));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public     List<String> getAttachmentsNames(){
        TimeUtils.tryWaitUntil(() -> !gridComponent.getListOfGridColumnValues(translate(RelatedList.ATTACHMENTS.getText()), UIStrings.ATTACHMENT_NAME).isEmpty());
        return gridComponent.getListOfGridColumnValues(RelatedList.ATTACHMENTS.getText(), UIStrings.ATTACHMENT_NAME);
    }

    @Override
    public ICaseDetails verifyAttachmentNotPresent(String name) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), name));
        Assert.assertFalse(gridComponent.checkIfRowWithTextExists(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), name));
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IAttachmentFullView clickOnAttachmentInGrid(String name) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), name));
        gridComponent.clickOnViewButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), name);
        return UnifiedPageFactory.getAttachmentFullView();
    }
    @Override
    public ICaseDetails verifyIfAttachmentInGridIsNotPresent(String name) {
        Assert.assertFalse(gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()), name));
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public IAttachmentFullViewEdit addNewAttachment() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText()));
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }
    public ICaseOverviewFullViewEdit clickEditButton() {
        fullViewComponent.clickComponentEdit();
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }
    @Override
    public ICaseDetails verifyOrderOfColumnsInAttachmentsGrid(List<String> listOfColumns) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumns(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText())).equals(listOfColumns));
        Assert.assertEquals(gridComponent.getListOfGridColumns(LocalizationUtils.translate(RelatedList.ATTACHMENTS.getText())), listOfColumns);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyIntermediaryReportersIsLocatedRightBelowInitialFollowUpSection() {
        ElementsCollection gridIcons = pageParentElement.$$x(".//span[contains(@data-aura-class, 'CSR_Grid')]//header//lightning-icon");
        gridComponent.expandGrid(RelatedList.INTERMEDIARY_REPORTERS.getText());
        final int DIFFERENCE_EXPECTED = 1;
        int initialFollowUpIndex = gridIcons.texts().indexOf(RelatedList.INITIAL_FOLLOW_UP.getText());
        int intermediaryReportersIndex = gridIcons.texts().indexOf(RelatedList.INTERMEDIARY_REPORTERS.getText());
        Assert.assertTrue(intermediaryReportersIndex - initialFollowUpIndex == DIFFERENCE_EXPECTED, "Intermediary Reporters is not located right below Initial FollowUp section, but should be");
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public IIntermediaryReportersFullViewEdit clickNewIntermediaryReporters() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()));
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }
    @Override
    public IIntermediaryReportersFullViewEdit clickIntermediaryReportersEditIcon(String gridLink) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), gridLink), TimeUtils.TIMEOUT_XXL);
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), gridLink);
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }
    @Override
    public ICaseDetails verifyOrderOfColumnsInIntermediaryReportersGrid(List<String> listOfColumns) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumns(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText())).equals(listOfColumns));
        Assert.assertEquals(gridComponent.getListOfGridColumns(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText())), listOfColumns);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyIntermediaryReporterPartyInIntermediaryReportersGrid(String caseVersion, String intermediaryReporterParty) {
        TimeUtils.tryWaitUntil(() -> intermediaryReporterParty.equals(gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), caseVersion, UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_REPORTER_PARTY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel())));
        Assert.assertEquals(gridComponent.getCellText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), caseVersion, UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_REPORTER_PARTY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel()),
                intermediaryReporterParty);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyIntermediarySourcePartyInIntermediaryReportersGrid(String caseVersion, String intermediarySourceParty) {
        TimeUtils.tryWaitUntil(() -> intermediarySourceParty.equals(gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), caseVersion, UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_SOURCE_PARTY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel())));
        Assert.assertEquals(gridComponent.getCellText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), caseVersion, UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_SOURCE_PARTY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel()),
                intermediarySourceParty);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyReportToIntermediaryInIntermediaryReportersGrid(String caseVersion, boolean reportToIntermediary) {
        TimeUtils.tryWaitUntil(() -> reportToIntermediary == Boolean.valueOf(gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), caseVersion, UiSheetLabelsFromSnowflake_M_Z.REPORT_TO_INTERMEDIARY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel())));
        Assert.assertEquals(Boolean.valueOf(gridComponent.getCellText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), caseVersion, UiSheetLabelsFromSnowflake_M_Z.REPORT_TO_INTERMEDIARY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel())),
                reportToIntermediary);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyReportToIntermediarySourceInIntermediaryReportersGrid(String caseVersion, boolean reportToIntermediarySource) {
        TimeUtils.tryWaitUntil(() -> reportToIntermediarySource == Boolean.valueOf(gridComponent
                .getCellText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), caseVersion, UiSheetLabelsFromSnowflake_M_Z.REPORT_TO_INTERMEDIARY_SOURCE__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel())));
        Assert.assertEquals(Boolean.valueOf(gridComponent.getCellText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), caseVersion, UiSheetLabelsFromSnowflake_M_Z.REPORT_TO_INTERMEDIARY_SOURCE__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel())),
                reportToIntermediarySource);
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyIntermediaryReportersCount(int count) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_REPORTER_PARTY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel()).size() == count);
        Assert.assertEquals(gridComponent.getListOfGridColumnValues(translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_REPORTER_PARTY__CASE_OVERVIEW__INTERMEDIARY_REPORTERS.getLocalizedLabel()).size(), count, "Wrong Intermediary Reporters count in grid");
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails verifyReorderButtonIsVisibleUnderIntermediaryReportersGrid() {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfReorderButtonIsDisplayed(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText())), TimeUtils.TIMEOUT_XXL);
        gridComponent.checkIfReorderButtonIsDisplayed(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()));
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public IIntermediaryReportersFullView clickOnIntermediaryReporterInGridByIntermediaryReporterParty(String intermediaryReporterParty) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), intermediaryReporterParty));
        gridComponent.clickOnHyperlinkByCellWithExactText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), intermediaryReporterParty);
        return UnifiedPageFactory.getIntermediaryReportersFullView();
    }
    @Override
    public IDeleteRowOverlay clickIntermediaryReporterDeleteButton(String intermediaryReporter) {
        gridComponent.clickOnDeleteButtonInRowThatContainsCellWithExactText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), intermediaryReporter);
        return CaseIntakePageFactory.getDeleteRowOverlay();
    }

    @Override
    public IIntermediaryReportersViewAll clickOnIntermediaryReporterUnderCsrNavigationWidget() {
        clickOnItemUnderCsrNavigationWidget(RelatedList.INTERMEDIARY_REPORTERS.getText());
        return UnifiedPageFactory.getIntermediaryReporterViewAll();
    }
    @Override
    public ILocalManagementPage clickOnLocalManagementUnderCsrNavigationWidget() {
        clickOnItemUnderCsrNavigationWidget(UIStrings.LOCAL_MANAGEMENT);
        return UnifiedPageFactory.getLocalManagementPage();
    }
    @Override
    public IProceedRecordGlobalFormsOverlay clickOnGlobalFormUnderCsrNavigationWidget() {
        clickOnItemUnderCsrNavigationWidget(RelatedList.GLOBAL_FORMS.getText());
        return UnifiedPageFactory.getProceedRecordGlobalFormsOverlay();
    }
    @Override
    public ICaseDetails verifyWorkflowStateUnderRoutingHistory(List<String> workflowStates) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridValuesByColumn(translate(RelatedList.ROUTING_HISTORY.getText()), UiSheetLabelsFromSnowflake_M_Z.WORKFLOW_STATE__ROUTING_HISTORY__NA.getLocalizedLabel()).size() == workflowStates.size());
        Assert.assertEqualsNoOrder(gridComponent.getListOfGridValuesByColumn(translate(RelatedList.ROUTING_HISTORY.getText()), UiSheetLabelsFromSnowflake_M_Z.WORKFLOW_STATE__ROUTING_HISTORY__NA.getLocalizedLabel()), workflowStates);
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public String getCopiedCaseId(String caseNumber, AppUser user) {
        TimeUtils.tryWaitUntil(() -> APIPageFactory.getCaseQuery().getCopiedCaseIdFromCSRNumber(caseNumber, user)!=null, TIMEOUT_XL, TIMEOUT_L);
        String copiedCaseNumber = APIPageFactory.getCaseQuery().getCopiedCaseIdFromCSRNumber(caseNumber, user);
        return APIPageFactory.getCaseQuery().getCaseIdByCaseNumber(copiedCaseNumber, user);
    }

    private void clickOnItemUnderCsrNavigationWidget(String item) {
        waitForHTML();
        csrNavigationWidget.$x(".//lightning-base-combobox//button")
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(interactable, TimeUtils.TIMEOUT_XL)
                .execute(JavaScriptFunction.jsClick());
        csrNavigationWidget.$x(".//lightning-base-combobox-item[.//text() = '" + item + "']")
                .shouldBe(exist, TimeUtils.TIMEOUT_XL)
                .execute(JavaScriptFunction.jsClick());
    }

    @Override
    public IIntermediaryReportersFullViewEdit clickOnIntermediaryReporterInGrid(String reporterparty) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfGridIsDisplayed(RelatedList.INTERMEDIARY_REPORTERS.getText()));
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(RelatedList.INTERMEDIARY_REPORTERS.getText(), reporterparty));
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.INTERMEDIARY_REPORTERS.getText()), reporterparty);
        waitForHTML();
        return UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
    }

    @Override
    public ICaseDetails verifyReferencesCount(int count) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.REFERENCES.getText()),REFERENCE_ID).size() == count);
        Assert.assertEquals(gridComponent.getListOfGridColumnValues(translate(RelatedList.REFERENCES.getText()),REFERENCE_ID).size(), count, "Wrong Reference count in grid");
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails verifyBUChangeHistoryJustification(String justification) {
        String actual = gridComponent.getCellText(RelatedList.BUSINESS_UNIT_CHANGE_HISTORY.getText(), justification, UIStrings.JUSTIFICATION);
        Assert.assertEquals(actual, justification, "Wrong justification");
        return UnifiedPageFactory.getCaseDetailsPage();
    }
}
