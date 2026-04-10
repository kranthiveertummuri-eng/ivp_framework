package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import data.constans.UIStrings;
import data.sobjectfields.StudyFields;
import domain.web.page_objects_unified.overlays.IStudyOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.LocalizationUtils.translate;
import static utils.WaitUtils.waitForSpinnerToDisappear;


public class StudyFullViewEdit implements IStudyFullViewEdit {

    private final SelenideElement parentForNewEditStudyDialog = $x("//div[@role='dialog'][.//*[text()=('" + LocalizationUtils.translate(UIStrings.EDIT_STUDY) + "') or text()=('" + LocalizationUtils.translate(UIStrings.NEW_STUDY) + "')]]");

    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    private final SelenideElement parentForFullView = $x("//div[@class='windowViewMode-maximized active lafPageHost']");
    private final SelenideElement parentStudy = $x("//div[contains(@class,'slds-modal__content slds-p-around--medium')]");

    SelenideElement studyBrowser_Btn = parentForNewEditStudyDialog.$x(".//button[@title='" + LocalizationUtils.translate("Study Browser") + "']");
    SelenideElement protocolIdInput = $x("//input[contains(@name,'__Study_Number__c')]");
    SelenideElement studyArmDropdown = parentForNewEditStudyDialog.$x(".//div[@class='slds-form-element phase-selector']//select[@class='slds-select']");
    SelenideElement productDropdown = parentStudy.$x(".//div[@class='slds-form-element product-selector']//select[@class='slds-select']");
    SelenideElement addAllProduct = parentForNewEditStudyDialog.$x(".//button[text()='" + LocalizationUtils.translate("Add All") + "']");
    SelenideElement addProduct = parentForNewEditStudyDialog.$x(".//button[text()='" + LocalizationUtils.translate("Add") + "']");
    SelenideElement addStudyArmButton = parentStudy.$x(".//div[contains(@class,'slds-p-right_small')]" +
            "[.//*[text()='" + LocalizationUtils.translate("Study Arm Name | Study Arm Stage") + "']]" +
            "//following-sibling::div//button[text()='" + LocalizationUtils.translate("Add") + "']");
    SelenideElement addStudyProductButton = parentStudy.$x(".//div[contains(@class,'slds-p-right_small')]" +
            "[.//*[text()='" + LocalizationUtils.translate("Study Product(s)") + "']]" +
            "//following-sibling::div//button[text()='" + LocalizationUtils.translate("Add") + "']");
    private final By checkBox = By.xpath(".//span[@class='slds-radio']//label[not(ancestor::div[contains(@class,'Hide')])]");
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parentForNewEditStudyDialog);
    private final String INLINE_CENTER = "{block: 'center', inline: 'nearest'}";

    private By studyArmsOrStudyProductsGridRowWithExactText(String textInRow) {
        return By.xpath(".//tbody//tr[.//*[text() ='" + textInRow + "']]");
    }

    private final By trashIconOnStudyArmsOrStudyProductsGrid() {
        return By.xpath(".//button[@title='" + LocalizationUtils.translate("Delete") + "']");
    }

    private final By studyArmsOrStudyProductsGridRowCollection(String firstColumnLabel) {
        return By.xpath(".//table[thead//th[@aria-label][1][@aria-label='" + firstColumnLabel + "']]//tbody/tr");
    }

    @Override
    public IStudyFullViewEdit clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public ICaseDetails clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IStudyFullView verifyGridText(String labelName, String linkValue) {
        Selenide.sleep(3000);
        JavaScriptFunction.waitForPageLoad();
        SelenideElement gridLink = $x("//div[@class='modal-body scrollable slds-modal__content slds-p-around--medium']//span[contains(text(), '" + labelName + "')]/ancestor::thead/following-sibling::tbody//*[contains(text(),'" + linkValue + "')]");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            gridLink = $x("(//section[@class='tabContent active' or contains(@class,'tabContent active')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//lightning-base-formatted-text)[2]");

        }
        gridLink.scrollIntoView(INLINE_CENTER).shouldBe(visible, Duration.ofSeconds(15));
        return UnifiedPageFactory.getStudyFullView();
    }

    @Override
    public IStudyFullViewEdit verifyFieldValue(String labelName, String value) {
        JavaScriptFunction.waitForPageLoad();
        SelenideElement element = parentForFullView.$$("*")
                .findBy(exactText(labelName))
                .closest("div")
                .$$("*")
                .findBy(cssClass("slds-form-element__static"));
        JavaScriptFunction.scrollIntoView(element);
        element.shouldBe(visible)
                .shouldHave(text(value));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit fillProtocolID(String protocolID) {
        protocolIdInput.shouldBe(enabled).sendKeys(protocolID);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit fillProtocolIDAndPressEnter(String protocolID) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(StudyFields.PROTOCOL_ID.getLabel(), protocolID);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyOverlay clickStudyBrowser() {
        studyBrowser_Btn.shouldBe(visible, Duration.ofSeconds(25)).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay pressEnter() {
        protocolIdInput.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled, Duration.ofSeconds(5));
        protocolIdInput.pressEnter();
        return UnifiedPageFactory.getStudyOverlay();
    }

    @Override
    public IStudyFullViewEdit pressEnterButton() {
        protocolIdInput
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .shouldBe(enabled, TimeUtils.TIMEOUT_XL)
                .pressEnter();
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyNewStudyFormPresent() {
        SelenideElement studyForm = $x("//h2[text()='" + LocalizationUtils.translate("New Study") + "']");
        SelenideElement studyBrowserForm = $x("//h2[text()='" + LocalizationUtils.translate("Study Browser") + "']");
        studyForm.shouldBe(exist, TimeUtils.TIMEOUT_XL);
        studyBrowserForm.shouldNotBe(exist);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyStudyAutoEncodeFailureResultPopUpMessage(String message) {
        SelenideElement studyAutoEncodeFailureMessage = $x("//lightning-notice-content//lightning-formatted-text");
        studyAutoEncodeFailureMessage.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(exactText(message));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyOrderOfComponentsInStudyArmGrid() {
        getCaseProcessingComponents()
                .verifyOrderOfComponentsInGridForModalWindow(LocalizationUtils.translate("Study Arm Name"),
                        Arrays.asList(
                                LocalizationUtils.translate("Study Arm Name"),
                                LocalizationUtils.translate("Study Arm Phase"),
                                LocalizationUtils.translate("Study Arm Stage"),
                                LocalizationUtils.translate("Blinding Type"),
                                LocalizationUtils.translate("Active (Y/N)")
                        ));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyStudyArmGridValues(String studyArmName, String studyArmPhase, String studyArmStage,
                                                       String blindingType, String active) {
        verifyGridText(LocalizationUtils.translate("Study Arm Name"), studyArmName);
        verifyGridText(LocalizationUtils.translate("Study Arm Phase"), LocalizationUtils.translate(studyArmPhase));
        verifyGridText(LocalizationUtils.translate("Study Arm Stage"), LocalizationUtils.translate(studyArmStage));
        verifyGridText(LocalizationUtils.translate("Blinding Type"), LocalizationUtils.translate(blindingType));
        verifyGridText(LocalizationUtils.translate("Active (Y/N)"), active);

        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyStudyArmDropDownTitle(String title) {
        SelenideElement dropDownTitle = studyArmDropdown.$x(".//ancestor::div[contains(@class,'slds-form-element')]//span");
        dropDownTitle.shouldBe(visible, Duration.ofSeconds(20))
                .shouldHave(exactText(title));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit addProduct() {
        waitForSpinnerToDisappear();
        addProduct.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled);
        waitForSpinnerToDisappear();
        addProduct.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyOptionsInStudyArmDropDown(List<String> listOfExpectedStudyArms) {
        studyArmDropdown.scrollIntoView(true).click();
        studyArmDropdown.$$x(".//option")
                .shouldHave(CollectionCondition.exactTexts(listOfExpectedStudyArms));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyStudyArmDropDownContainsItem(String studyArmName) {
        studyArmDropdown.$$x(".//option").findBy(exactText(studyArmName)).exists();
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyProductsDropDownContainsItem(String productName) {
        productDropdown.$$x(".//option").findBy(exactText(productName)).exists();
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyProductsInProductSectionDropDown(List<String> productsList) {
        TimeUtils.tryWaitUntil(() -> productDropdown.$$x(".//option").size() == productsList.size());
        Assert.assertEquals(productDropdown.$$x(".//option").texts(), productsList);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyStudyArmGridSize(int expectedCountOfRecord) {
        int actualSize = parentStudy.$$(studyArmsOrStudyProductsGridRowCollection(LocalizationUtils.translate("Study Arm Name"))).size();
        Assert.assertEquals(actualSize, expectedCountOfRecord);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyStudyArmsGridContainsItem(String studyArmName) {
        verifyGridText(LocalizationUtils.translate("Study Arm Name"), studyArmName);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyProductsGridContainsItem(String productName) {
        verifyGridText(LocalizationUtils.translate("Product Name"), productName);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit pressAddButtonForStudyArm() {
        addStudyArmButton.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit pressAddButtonForStudyProduct() {
        addStudyProductButton.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit selectStudyArmFromDropDownAndAddIt(String studyArmName) {
        studyArmDropdown.scrollIntoView(true).click();
        studyArmDropdown.$$x(".//option").findBy(exactText(studyArmName)).click();
        pressAddButtonForStudyArm();
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit selectProductFromDropDownAndAddIt(String productName) {
        productDropdown.scrollIntoView(true).click();
        productDropdown.$$x(".//option").findBy(exactText(productName)).click();
        pressAddButtonForStudyProduct();
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit deleteRecordFromGridByFirstColumnValue(String firstColumnValue) {
        parentStudy.$(studyArmsOrStudyProductsGridRowWithExactText(firstColumnValue))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .$(trashIconOnStudyArmsOrStudyProductsGrid())
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .click();
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyTrashIconIsDisabledForRecordByFirstColumnValue(String firstColumnValue) {
        boolean actualResult = parentStudy.$(studyArmsOrStudyProductsGridRowWithExactText(firstColumnValue))
                .shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .$(trashIconOnStudyArmsOrStudyProductsGrid())
                .isEnabled();
        Assert.assertFalse(actualResult);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit selectStudyArmCheckBoxByStudyArmName(String studyArmName) {
        parentStudy.$(studyArmsOrStudyProductsGridRowWithExactText(studyArmName))
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(true)
                .$(checkBox)
                .click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyThatNotificationNumberFieldIsPresent() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldExists(translate(StudyFields.NOTIFICATION_NUMBER.getLabel())));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyNotificationNumber(String notificationNumber) {
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(
                LocalizationUtils.translate(StudyFields.NOTIFICATION_NUMBER.getLabel())), notificationNumber);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyThatTargetDiseaseFieldIsPresent() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldExists(translate(StudyFields.TARGET_DISEASE_JA.getLabel())));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyTargetDisease(String targetDisease) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextAreaText(
                LocalizationUtils.translate(StudyFields.TARGET_DISEASE_JA.getLabel())), targetDisease);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyThatDevelopmentPhaseFieldIsPresent() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldExists(translate(StudyFields.DEVELOPMENT_PHASE.getLabel())));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyDevelopmentPhase(String developmentPhase) {
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(
                LocalizationUtils.translate(StudyFields.DEVELOPMENT_PHASE.getLabel())), developmentPhase);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyThatAreSubjectsGivenInvestigationalDrugFieldIsPresent() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldExists(translate(StudyFields.ARE_ANY_SUBJECTS_GIVEN_THIS_INVESTIGATIONAL_DRUG.getLabel())));
        return UnifiedPageFactory.getStudyFullViewEdit();
    }

    @Override
    public IStudyFullViewEdit verifyAreSubjectsGivenInvestigationalDrug(String areSubjectsGivenInvestigationalDrug) {
        Assert.assertEquals(fullViewEditComponent.getTextFromButtonField(
                LocalizationUtils.translate(StudyFields.ARE_ANY_SUBJECTS_GIVEN_THIS_INVESTIGATIONAL_DRUG.getLabel())), areSubjectsGivenInvestigationalDrug);
        return UnifiedPageFactory.getStudyFullViewEdit();
    }
}
