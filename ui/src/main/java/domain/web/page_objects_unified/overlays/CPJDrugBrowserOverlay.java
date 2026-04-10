package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import data.constans.UIStrings;
import data.enums.InterfaceLanguage;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.pages.IProductFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TestContext;
import utils.TimeUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static data.SystemProperties.NAMESPACE_CORE;
import static utils.LocalizationUtils.translate;

public class CPJDrugBrowserOverlay implements ICPJDrugBrowserOverlay {
    private final SelenideElement saveButtonOnSettingsPopUp = popUpParent("Customize Columns").$$("button").find(exactText(LocalizationUtils.translate("Save")));
    private final SelenideElement toSelectedIconOnSettingsPopUp = popUpParent("Customize Columns").$$("button").find(attribute("title", LocalizationUtils.translate("Move selection to Selected")));
    private final SelenideElement toAvailableIconOnSettingsPopUp = popUpParent("Customize Columns").$$("button").find(attribute("title", LocalizationUtils.translate("Move selection to Available")));
    SelenideElement jdrugBrowserParent = $x("//div[@role='dialog'][.//*[text() = '" + LocalizationUtils.translate("JDrug Browser") + "']]");
    SelenideElement whoddEncodingSectionParent = jdrugBrowserParent.$x(".//div[@data-aura-class='" + NAMESPACE_CORE + "JDrugSelectionPanel']");
    private final OverlaysComponent overlaysComponent = new OverlaysComponent(jdrugBrowserParent);
    private final SelenideElement gearButton = jdrugBrowserParent.$$("button").find(attribute("title", LocalizationUtils.translate("Settings")));
    SelenideElement confirmationPopUpParent = $x("//div[@role='dialog'][.//*[text() = '" + LocalizationUtils.translate("Confirmation") + "']]");

    SelenideElement searchButton = jdrugBrowserParent.$$("button").find(exactText(UiSheetLabelsFromSnowflake_M_Z.SEARCH__JDRUG_BROWSER__JDRUG.getLocalizedLabel().replaceAll("\\[|\\]", "")));
    SelenideElement closeButton = jdrugBrowserParent.$$("button").find(exactText(LocalizationUtils.translate(UIStrings.CLOSE)));
    SelenideElement submitButton = jdrugBrowserParent.$$("button").find(name("submit"));
    SelenideElement skipWHODDEncoding = whoddEncodingSectionParent.$x(".//button[text()='スキップ']");

    SelenideElement proceedWHODDEncoding = whoddEncodingSectionParent.$x(".//button[text()='" + LocalizationUtils.translate(UIStrings.PROCEED) + "']");

    SelenideElement whoddEncodingMessage = whoddEncodingSectionParent.$x("./h2/span");
    SelenideElement yesButtonOnConfirmationPopUp = confirmationPopUpParent.$$("button").find(exactText(LocalizationUtils.translate("Yes")));
    SelenideElement okButtonOnConfirmationPopUp = confirmationPopUpParent.$$("button").find(exactText("OK"));
    SelenideElement noButtonOnConfirmationPopUp = confirmationPopUpParent.$$("button").find(exactText(LocalizationUtils.translate("No")));
    SelenideElement confirmationPopupMessage = $x("//p[@class='styleMessage " + SystemProperties.NAMESPACE_CORE + "MessageOverlayContent']");
    SelenideElement errorPopupMessage = $x("//section[@role='alertdialog']//li");
    SelenideElement jdrugToggle = $x("//label[text()='" + LocalizationUtils.translate("Full Search") + "']//following::span[contains(@id,'toggle-description')]");

    SelenideElement resultFooter = jdrugBrowserParent.$x(".//div[@class='customboxshadow']");
    SelenideElement jDrugSectionParentOnPreviewScreen = $x("//article[contains(@class, 'PreviewPanel')][.//text()='" + translate(UIStrings.JDRUG_SELECTED_PRODUCT) + "']");
    SelenideElement whoDdSectionParentOnPreviewScreen = $x("//article[contains(@class, 'PreviewPanel')][.//text()='" + translate(UIStrings.WHODD_SELECTED_PRODUCT) + "']");
    private static final String SCROLL_TO_CENTER_PARAMETR = "{block: 'center', inline: 'nearest'}";
    private SelenideElement popUpParent(String header) {

        return $x("//div[@role='dialog'][.//*[text() = '" + LocalizationUtils.translate(header) + "']]");


    }

    private SelenideElement lockIconOnSelectedSectionOfSettingsPopUp(String field) {
        return elementOnSelectedSectionOfSettingsPopUp(field)
                .$x(".//lightning-icon[contains(@class,'slds-icon-utility-lock')]");
    }

    private SelenideElement elementOnSelectedSectionOfSettingsPopUp(String fieldLabel) {
        return popUpParent("Customize Columns")
                .$x(".//div[*[text()='" + LocalizationUtils.translate("Selected") + "']]")
                .$x(".//span[text()='" + LocalizationUtils.translate(fieldLabel) + "']//ancestor::li");
    }

    private SelenideElement elementOnAvailableSectionOfSettingsPopUp(String fieldLabel) {
        return popUpParent("Customize Columns")
                .$x(".//div[*[text()='" + LocalizationUtils.translate("Available") + "']]")
                .$x(".//span[text()='" + LocalizationUtils.translate(fieldLabel) + "']//ancestor::li");
    }

    @Override
    public ICPJDrugBrowserOverlay clickToggleButton() {
        jdrugToggle.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyMessageOnPopupIfNoRecordsAreFound(String value) {
        errorPopupMessage.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(errorPopupMessage.getText(), value);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyConfirmationPopUpForm(String value) {
        confirmationPopupMessage.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL);
        noButtonOnConfirmationPopUp.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL);
        yesButtonOnConfirmationPopUp.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(confirmationPopupMessage.getText(), value);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay clearJDrugCode() {
        String jDrugCodeLabel = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? "JDrug コード" : "JDrug Code";
        overlaysComponent.clearFieldInput(jDrugCodeLabel);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay clearProductName() {
        overlaysComponent.clearFieldInput(LocalizationUtils.translate(UIStrings.PRODUCT_NAME));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay clearGenericName() {
        overlaysComponent.clearFieldInput(LocalizationUtils.translate(UIStrings.GENERIC_NAME));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyLabel(String field) {
        SelenideElement labelfield = jdrugBrowserParent.$$("*").find(exactText(LocalizationUtils.translate(field)));
        labelfield.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }


    @Override
    public ICPJDrugBrowserOverlay clickSearch() {
        searchButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay clickSelect() {
        overlaysComponent.clickButton(UiSheetLabelsFromSnowflake_M_Z.SELECT__JDRUG_BROWSER__RESULTS_WHO.getLocalizedLabel().replaceAll("[^\\p{L}]", ""));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay clickCloseOnPopUp() {
        closeButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay clickGearIcon() {
        gearButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay confirmSearchWithoutParameters() {
        yesButtonOnConfirmationPopUp.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay selectDrugByFullProductName(String drugName) {
        overlaysComponent.selectRadioButtonByColumnAndValue(UiSheetLabelsFromSnowflake_D_L.DRUG_NAME__JDRUG_BROWSER__RESULTS.getLocalizedLabel(), drugName);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay selectDrugByJdrugCode(String jdrugCode) {
        overlaysComponent.selectRadioButtonByColumnAndValue(LocalizationUtils.translate(UIStrings.DRUG_CODE), jdrugCode);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay selectFirstFoundDrug() {
        overlaysComponent.selectFirstFoundRadioButtonInTable();
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyDrugIsPresentByPartialDrugCode(String drugCode) {
        Assert.assertTrue(overlaysComponent.checkIfRowWithColumnTextExists(LocalizationUtils.translate(UIStrings.DRUG_CODE), drugCode));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyDrugIsPresentByPartialProductName(String productName) {
        Assert.assertTrue(overlaysComponent.checkIfRowWithColumnTextExists(LocalizationUtils.translate(UIStrings.DRUG_NAME), productName));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyDrugIsPresentByPartialGenericName(String genericName) {
        Assert.assertTrue(overlaysComponent.checkIfRowWithColumnTextExists(LocalizationUtils.translate(UIStrings.GENERIC_NAME), genericName));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay clickSubmit() {
        submitButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay clickSkipWHODDEncoding() {
        skipWHODDEncoding.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay clickProceedWHODDEncoding() {
        proceedWHODDEncoding.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IProductFullViewEdit confirmProductEncoding() {
        okButtonOnConfirmationPopUp.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public ICPJDrugBrowserOverlay setAndSelectInputForJDrugCode(String jDrugCode) {
        overlaysComponent.fillAndSelectInputField(UiSheetLabelsFromSnowflake_D_L.JDRUG_CODE__JDRUG_BROWSER__JDRUG.getLocalizedLabel(), jDrugCode);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay setJDrugCode(String jdrugCode) {
        String jDrugCodeLabel = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? "JDrug コード" : "JDrug Code";
        overlaysComponent.setValueToInputField(jDrugCodeLabel, jdrugCode);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay setProductName(String productName) {
        overlaysComponent.setValueToInputField(LocalizationUtils.translate(UIStrings.PRODUCT_NAME), productName);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay setGenericName(String genericName) {
        overlaysComponent.setValueToInputField(LocalizationUtils.translate(UIStrings.GENERIC_NAME), genericName);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyNamesOfExpectedTableColumnsEqualsObtainedOnUI(List<String> listOfExpectedColumns) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfGridColumns() == listOfExpectedColumns);
        Assert.assertTrue(overlaysComponent.getListOfGridColumns().containsAll(listOfExpectedColumns) &&
                        listOfExpectedColumns.containsAll(overlaysComponent.getListOfGridColumns()),
                "Expected: " + listOfExpectedColumns + "; but obtained: " + overlaysComponent.getListOfGridColumns());
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyTableContainsSpecifiedColumns(List<String> listOfSpecifiedColumns) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfGridColumns() == listOfSpecifiedColumns);
        Assert.assertTrue(overlaysComponent.getListOfGridColumns().containsAll(listOfSpecifiedColumns));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyTableContainsColumn(String column) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfGridColumns().contains(LocalizationUtils.translate(column)));
        Assert.assertTrue(overlaysComponent.getListOfGridColumns().contains(LocalizationUtils.translate(column)));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay verifyWHODDEncodingMessage(String message) {
        Assert.assertEquals(whoddEncodingMessage.shouldBe(visible,TimeUtils.TIMEOUT_XL).scrollIntoView("{block: 'center', inline: 'nearest'}").getText(), message);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay verifyWHODDEncodingButtons() {
        skipWHODDEncoding.shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(SCROLL_TO_CENTER_PARAMETR);
        Assert.assertTrue(skipWHODDEncoding.isDisplayed()&& proceedWHODDEncoding.isDisplayed());
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyTableDoesNotContainColumn(String column) {
        TimeUtils.tryWaitUntil(() -> !overlaysComponent.getListOfGridColumns().contains(LocalizationUtils.translate(column)));
        Assert.assertFalse(overlaysComponent.getListOfGridColumns().contains(LocalizationUtils.translate(column)));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay verifyLockIconForFieldOnSelectedSectionOfSettingsPopUp(String field) {
        lockIconOnSelectedSectionOfSettingsPopUp(field).shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay moveMandatoryFieldToAvailableSectionAndVerifyThatIsNotMoved(String field) {
        elementOnSelectedSectionOfSettingsPopUp(field).click();
        toAvailableIconOnSettingsPopUp.click();
        elementOnAvailableSectionOfSettingsPopUp(field).shouldNotBe(visible, TimeUtils.TIMEOUT_L);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay moveFieldToSelectedOnAndVerifyThatIsMoved(String field) {
        elementOnAvailableSectionOfSettingsPopUp(field).click();
        elementOnAvailableSectionOfSettingsPopUp(field)
                .$x("./div")
                .shouldHave(attribute("aria-selected", "true"));
        toSelectedIconOnSettingsPopUp.click();
        elementOnSelectedSectionOfSettingsPopUp(field).shouldBe(visible, TimeUtils.TIMEOUT_L);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay moveFieldToAvailableOnAndVerifyThatIsMoved(String field) {
        elementOnSelectedSectionOfSettingsPopUp(field).click();
        elementOnSelectedSectionOfSettingsPopUp(field)
                .$x("./div")
                .shouldHave(attribute("aria-selected", "true"));
        toAvailableIconOnSettingsPopUp.click();
        elementOnAvailableSectionOfSettingsPopUp(field).shouldBe(visible, TimeUtils.TIMEOUT_L);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay saveSettings() {
        saveButtonOnSettingsPopUp.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        saveButtonOnSettingsPopUp.shouldBe(disappear, TimeUtils.TIMEOUT_XL);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay verifyFieldTitlesInResultFooter(List<String> listOfExpectedFieldTitles) {
        resultFooter.$$x(".//b")
                .shouldHave(CollectionCondition.exactTexts(listOfExpectedFieldTitles));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay verifyFieldValuesInResultFooter(List<String> listOfExpectedFieldValues) {
        resultFooter.$$x(".//lightning-formatted-text")
                .shouldHave(CollectionCondition.exactTexts(listOfExpectedFieldValues));
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay clickReturnToWhoResults() {
        overlaysComponent.clickButton(LocalizationUtils.translate(UIStrings.RETURN_TO_RESULTS));
        return CaseIntakePageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay verifyJDrugLabelsOnPreviewScreen(List<String> previewScreenLabels) {
        TimeUtils.tryWaitUntil(() -> !new OverlaysComponent(jDrugSectionParentOnPreviewScreen).getListOfFieldLabelsUnderParentElement().isEmpty());
        Assert.assertEqualsNoOrder(new OverlaysComponent(jDrugSectionParentOnPreviewScreen).getListOfFieldLabelsUnderParentElement(), previewScreenLabels);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
    @Override
    public ICPJDrugBrowserOverlay verifyWhoDrugLabelsOnPreviewScreen(List<String> previewScreenLabels) {
        TimeUtils.tryWaitUntil(() -> !new OverlaysComponent(whoDdSectionParentOnPreviewScreen).getListOfFieldLabelsUnderParentElement().isEmpty());
        Assert.assertEqualsNoOrder(new OverlaysComponent(whoDdSectionParentOnPreviewScreen).getListOfFieldLabelsUnderParentElement(), previewScreenLabels);
        return CaseProcessingPageFactory.getCPJDrugBrowserOverlay();
    }
}
