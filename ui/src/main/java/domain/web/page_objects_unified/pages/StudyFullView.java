package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import data.SystemProperties;
import data.constans.UIStrings;
import data.enums.ProductEncoding;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.page_objects_unified.overlays.IStudyOverlay;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;
import utils.*;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.LocalizationUtils.translate;
import static utils.WaitUtils.waitForSpinnerToDisappear;


public class StudyFullView implements IStudyFullView {
    private final SelenideElement parent = $x("//div[contains(@class, 'IVPBASECSRForm')][.//p[contains(@id, 'IVPBASE__CSR_Study__c')]]");
    private final SelenideElement parent1 = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')]");
    private final SelenideElement editButtonOnFullView = $x("//div[@class='oneWorkspaceTabWrapper']").$$("button").findBy(exactText("Edit"));
    SelenideElement btnProductCount = $x("(//span[text()='Products'])[2]");

    public static int val1;
    private final GridComponent gridComponent = new GridComponent(parent);
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public IStudyFullView productCount() {
        btnProductCount.shouldBe(visible, Duration.ofSeconds(10));
        String str = btnProductCount.getText().trim();
        str = str.replaceAll("[^0-9]", "");
        val1 = Integer.parseInt(str) % 10;
        System.out.println(val1);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView clickOnConfirmationPopupMsg(String popUpMsg, String actionBtn) {
        SelenideElement confirmMsg = $x("//*[text()='" + popUpMsg + "']/ancestor::div[contains(@class,'slds-modal__container')]//button[@name='" + actionBtn + "']");
        confirmMsg.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView clickOnButton(String labelName, String fieldName, String buttonName) {
        new GridComponent(Selenide.$x("(//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')])[last()]")).expandGrid(labelName);
        SelenideElement btnStudyCaseEdit = $x("//span[contains(text(),\"" + labelName + "\")]//following::*[@title='" + fieldName + "']//following::button[@name='" + buttonName + "'][1]");
        btnStudyCaseEdit.shouldBe(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyButton(String labelName, String fieldName, String buttonName) {
        JavaScriptFunction.waitForPageLoad();
        SelenideElement btnStudyCaseEdit = $x("//span[text()='" + labelName + "']//following::span[@title='" + fieldName + "']//following::button[@name='" + buttonName + "'][1]");
        btnStudyCaseEdit.shouldBe(visible, Duration.ofSeconds(10));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    @Deprecated
    public IStudyOverlay clickOnEditButtonFullView() {
        fullViewComponent.clickComponentEdit();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay clickEditButtonFullView() {
        fullViewComponent.clickComponentEdit();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView clickGridLink(String labelName, String linkValue) {
        JavaScriptFunction.waitForPageLoad();
        Selenide.sleep(2000);
        SelenideElement gridLink = $x("(//div[@class='windowViewMode-maximized active lafPageHost']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[(@name='view' and @title='" + linkValue + "')])[last()]");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            gridLink = $x("(//div[@class='windowViewMode-maximized active lafPageHost']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[@name='view'])[last()]");
        }
        gridLink.shouldBe(visible, Duration.ofSeconds(20)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView clickGridLinkIntake(String labelName, String linkValue) {
        JavaScriptFunction.waitForPageLoad();
        Selenide.sleep(2000);
        SelenideElement gridLink = $x("//div[@class='hide-new-csr-version-button " + SystemProperties.NAMESPACE_CI + "CSRFormWrapper']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[(@name='view' and @title='" + linkValue + "')]");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            gridLink = $x("//div[@class='hide-new-csr-version-button " + SystemProperties.NAMESPACE_CI + "CSRFormWrapper']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[@name='view']");
        }
        gridLink.shouldBe(visible, Duration.ofSeconds(20)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView clickGridLinkStudyInfoPage(String labelName, String linkValue) {
        JavaScriptFunction.waitForPageLoad();
        Selenide.sleep(2000);
        SelenideElement gridLink = $x("//div[@class='customizedFonts sldu-zoom--85 forcePlaceholder csrform " + SystemProperties.NAMESPACE_CORE + "CSRForm']//span[text()='Study Information']//following::span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[(@name='view' and @title='" + linkValue + "')]");
        gridLink.shouldBe(visible, Duration.ofSeconds(20)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyColumnsInGrid(String labelName, List<String> list) {
        JavaScriptFunction.waitForPageLoad();
        Selenide.sleep(2000);
        ElementsCollection gridColumns = $$x("//span[text()= '" + labelName + "']/ancestor::span[contains(@class, '_Grid')]//table//th[@aria-label]");
        TimeUtils.tryWaitUntil(() -> gridColumns.size() > 0);
        Selenide.sleep(2000);
        ArrayList<String> list1 = new ArrayList<>();
        int count = gridColumns.size();
        for (int i = 0; i < count; i++) {
            Selenide.sleep(2000);
            System.out.println(gridColumns.get(i).getText().trim());
            if (!gridColumns.get(i).getText().trim().isBlank() || !gridColumns.get(i).getText().trim().isEmpty()) {
                System.out.println(gridColumns.get(i).getAttribute("aria-label"));
                list1.add(gridColumns.get(i).getAttribute("aria-label"));
                System.out.println("Expected: " + list.get(i) + " -- Actual: " + list1.get(i));
            }
        }

        Assert.assertTrue(list1.equals(list));
        ExtentTestManager.getTest().createNode("Study Products Grid Columns check").pass("");
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView clickStudyDeleteIcon(String labelName, String linkValue) {
        JavaScriptFunction.waitForPageLoad();
        Selenide.sleep(2000);
        SelenideElement gridLink = $x("//div[@class='customizedFonts sldu-zoom--85 forcePlaceholder csrform " + SystemProperties.NAMESPACE_CORE + "CSRForm']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[@name='view' and @title='" + linkValue + "']/ancestor::tr//button[@name='delete']");
        gridLink.shouldBe(visible, Duration.ofSeconds(20)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyDeleteConfirmationPopup() {
        JavaScriptFunction.waitForPageLoad();
        SelenideElement deleteConfirmationPopup = $x("//p[@class='styleMessage " + SystemProperties.NAMESPACE_CORE + "MessageOverlayContent']");
        deleteConfirmationPopup.shouldBe(visible);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView cancelDeleteConfirmationPopup() {
        SelenideElement cancelButton = $x("//div[@class='modal-footer slds-modal__footer']//button[@name='cancel']");
        cancelButton.shouldBe(visible, Duration.ofSeconds(5)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView continueDeleteConfirmationPopup() {
        SelenideElement continueButton = $x("//div[@class='modal-footer slds-modal__footer']//button[@name='ok']");
        continueButton.shouldBe(visible, Duration.ofSeconds(5)).click(ClickOptions.usingJavaScript());

        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyCodedIconSuccess() {
        SelenideElement codedSuccessIcon = $x("//div[@class='windowViewMode-maximized active lafPageHost']//span[text()='Coded']/ancestor::lightning-output-field//img[contains(@src,'Encoded_Correct.png')]");
        codedSuccessIcon.shouldBe(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyCodedIconSuccessOnStudyArmInfo() {
        SelenideElement codedSuccessIcon = $x("(//div[@class='windowViewMode-maximized active lafPageHost']//span[text()='Coded']/ancestor::lightning-output-field//img[contains(@src,'Encoded_Correct.png')])[2]");
        codedSuccessIcon.shouldBe(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public Object clickGridEditIcon(String labelName, String linkValue) {

        SelenideElement gridLink = $x("(//div[contains(@class,'windowViewMode-maximized active lafPageHost')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[(@name='view' and @title='" + linkValue + "')]/ancestor::tr//button[@name='edit'])[2]");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank() || !gridLink.isDisplayed()) {
            gridLink = $x("//div[contains(@class,'windowViewMode-maximized active lafPageHost')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[@name='edit']");
            // gridLink = $x("//div[contains(@class,'windowViewMode-maximized active lafPageHost')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[(@name='view' and @title='" + linkValue + "')]/ancestor::tr//button[@name='edit']");
        }
        gridLink.shouldBe(visible, Duration.ofSeconds(30));
        JavaScriptFunction.scrollIntoView(gridLink);
        gridLink.shouldBe(visible, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyEditButtonFullViewNotPresent() {
        editButtonOnFullView.shouldNotBe(visible, Duration.ofSeconds(10));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyProductNameChangeButtonNotPresent() {
        SelenideElement productDropDown = $x("//td[contains(@class,'showProducts')]//button");
        productDropDown.shouldNotBe(visible, Duration.ofSeconds(10));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifychangeBlindingStatusButtonNotPresent() {
        SelenideElement productDropDown = $x("//td[contains(@class,'showBlindingStatus')]//lightning-button-menu");
        productDropDown.shouldNotBe(visible, Duration.ofSeconds(10));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyStudyProductsGridContainsProduct(String expectedProductName) {
        String actualProuctValue = gridComponent.getCellText(LocalizationUtils.translate(RelatedList.STUDY_PRODUCTS.getText()), "", LocalizationUtils.translate("Product Name"));
        Assert.assertEquals(actualProuctValue, expectedProductName);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView expandGrid(String field) {
        gridComponent.expandGrid(field);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyStudyTabName(String tabName) {
        SelenideElement tabTitle = $x("//span[@class='title slds-truncate' and text()='" + tabName + "']");
        tabTitle.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(tabTitle.getText().trim(), tabName);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView expandStudyProducts() {
        gridComponent.expandGrid(LocalizationUtils.translate(RelatedList.STUDY_PRODUCTS.getText()));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyColumnValueCount(String column, int count) {
        Assert.assertEquals(count, new GridComponent(parent1).getListOfGridColumnValues(column).size());
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyValuesForColumn(String column, List<String> list) {
        ElementsCollection elements = parent.$$x(".//div[contains(@class,'slds-section')]//*[@data-label='" + column + "']//button");
        elements.last().scrollIntoView("{inline: \"center\"}");
        elements.last().shouldBe(visible);
        elements.shouldBe(CollectionCondition.exactTexts(list));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyDateFormatOfUnblindingDateField() {
        String date = gridComponent.getCellText(RelatedList.STUDY_PRODUCTS.getText(), "Unblinded", "Unblinding Date");
        LocalDate localDateTime = DateUtil.convertInputDateToLocalDate(date);
        Assert.assertNotNull(localDateTime);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyArmFullView clickOnStudyArmInGrid(String studyArmName) {
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.STUDY_ARMS.getText(), studyArmName);
        return UnifiedPageFactory.getStudyArmFullView();
    }

    @Override
    public IStudyFullView verifyStudyArmsGridValues(List<String> studyArmsValues) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.STUDY_ARMS.getText()), translate(UIStrings.STUDY_ARM_NAME)).size() == studyArmsValues.size());
        Assert.assertEquals(Set.copyOf(gridComponent.getListOfGridColumnValues(translate(RelatedList.STUDY_ARMS.getText()), translate(UIStrings.STUDY_ARM_NAME))), Set.copyOf(studyArmsValues));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyThatStudyProductGridContainsItem(String productName) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.STUDY_PRODUCTS.getText()), productName));
        Assert.assertTrue(gridComponent.checkIfRowWithExactTextExists(LocalizationUtils.translate(RelatedList.STUDY_PRODUCTS.getText()), productName));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyProductGridValues(List<String> productValues) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.STUDY_PRODUCTS.getText()), translate(UIStrings.PRODUCT_NAME)).size() == productValues.size());
        Assert.assertEquals(Set.copyOf(gridComponent.getListOfGridColumnValues(translate(RelatedList.STUDY_PRODUCTS.getText()), translate(UIStrings.PRODUCT_NAME))), Set.copyOf(productValues));
        return UnifiedPageFactory.getStudyFullView();
    }

    public IStudyFullView verifyStudyProductBlindingStatus(String productName, String blindingStatus) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getCellTextByPartialColumnName(translate(RelatedList.STUDY_PRODUCTS.getText()), productName, translate(UIStrings.BLINDING_STATUS))
                .equals(translate(blindingStatus)));
        Assert.assertEquals(gridComponent.getCellTextByPartialColumnName(translate(RelatedList.STUDY_PRODUCTS.getText()), productName, translate(UIStrings.BLINDING_STATUS)),
                translate(blindingStatus));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyStudyProductUnblindingUser(String productName, String unblindingUser) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getCellTextByPartialColumnName(translate(RelatedList.STUDY_PRODUCTS.getText()), productName, translate(UIStrings.UNBLINDING_USER))
                .equals(unblindingUser));
        Assert.assertEquals(gridComponent.getCellTextByPartialColumnName(translate(RelatedList.STUDY_PRODUCTS.getText()), productName, translate(UIStrings.UNBLINDING_USER)),
                unblindingUser);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyStudyProductUnblindingDate(String productName, String unblindingDate) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getCellTextByPartialColumnName(translate(RelatedList.STUDY_PRODUCTS.getText()), productName, translate(UIStrings.UNBLINDING_DATE))
                .equals(unblindingDate));
        Assert.assertEquals(gridComponent.getCellTextByPartialColumnName(translate(RelatedList.STUDY_PRODUCTS.getText()), productName, translate(UIStrings.UNBLINDING_DATE)),
                unblindingDate);
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullView verifyStudyProductEncoding(String productNameAsReported, boolean shouldBeEncoded) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextHasEncodedCell(translate(RelatedList.STUDY_PRODUCTS.getText()), productNameAsReported) == shouldBeEncoded);
        Assert.assertEquals(gridComponent.checkIfRowWithTextHasEncodedCell(translate(RelatedList.STUDY_PRODUCTS.getText()), productNameAsReported), shouldBeEncoded);
        return UnifiedPageFactory.getStudyFullView();
    }
    @Override
    public IStudyFullView verifyProductEncoding(String productNameAsReported, ProductEncoding productEncoding) {
        TimeUtils.tryWaitUntil(() -> !gridComponent.checkIfRowWithTextHasEncodingAwaitingCell(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported), TimeUtils.TIMEOUT_XXL);
        TimeUtils.tryWaitUntil(() -> gridComponent.getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported, UiSheetLabelsFromSnowflake_A_C.CODED__STUDY_INFORMATION__STUDY_PRODUCTS.getLocalizedLabel()).equals(LocalizationUtils.translate(productEncoding.getEncodingText())), TimeUtils.TIMEOUT_XXL);
        Assert.assertEquals(gridComponent.getCellText(LocalizationUtils.translate(RelatedList.PRODUCTS.getText()), productNameAsReported, UiSheetLabelsFromSnowflake_A_C.CODED__STUDY_INFORMATION__STUDY_PRODUCTS.getLocalizedLabel()), LocalizationUtils.translate(productEncoding.getEncodingText()), productNameAsReported + " encoding is not as expected");
        return UnifiedPageFactory.getStudyFullView();
    }
}

