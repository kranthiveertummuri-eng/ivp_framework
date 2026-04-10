package domain.web.page_objects_unified.overlays;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.pages.IProductFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;
import data.sobjectfields.ProductFields;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;
import utils.UiStringUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static db.labels.UiSheetLabelsFromSnowflake_A_C.*;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.NAME__COMPANY_PRODUCT_DICTIONARY__NA;

public class CPDBrowserOverlay implements ICPDBrowserOverlay {

    SelenideElement cpdBrowserParent = $x("//div[@role='dialog'][.//*[text() = '" + LocalizationUtils.translate(UIStrings.COMPANY_PRODUCT_DICTIONARY_BROWSER) + "']]");
    SelenideElement cpdBrowserSearchSectionParent = $x("//div[@role='dialog'][.//article[contains(@class, 'IVPBASECPDSearchPanel')]]");
    SelenideElement searchKey_Txt = cpdBrowserSearchSectionParent.$$("label").find(exactText("Name")).parent().$x(".//input");
    SelenideElement executeSearch_Btn = cpdBrowserParent.$$("button").find(text(LocalizationUtils.translate("Search")));

    SelenideElement selectItem_Radio = $x(".//span[text()='" + LocalizationUtils.translate("Select Item 1") + "']");
    //Select Button
    SelenideElement cpdBrowserBottomSectionParent = $("div.stickybottom." + SystemProperties.NAMESPACE_CORE + "CPDBrowser");

    SelenideElement select_Btn = $x(".//button[text()='" + LocalizationUtils.translate(UIStrings.SELECT) + "']");
    SelenideElement cancel_Btn = cpdBrowserBottomSectionParent.$$("button").find(text("Cancel"));
    SelenideElement selectConfirmation_Btn = $x(".//button[text()='OK']");
    SelenideElement nameType = $x(".//*[text()='Name Type']/parent::*/parent::*//select");

    SelenideElement nameTypeDropdownOption1Ingredients = $x(".//*[text()='Name Type']/parent::*/parent::*//select//option[@value='ingredient']");
    SelenideElement nameTypeDropdownOption2ProductName = $x(".//*[text()='Name Type']/parent::*/parent::*//select//option[@value='productName']");
    SelenideElement nameTypeDropdownOption3GenericName = $x(".//*[text()='Name Type']/parent::*/parent::*//select//option[@value='genericName']");
    SelenideElement nameTypeDropdownOption4ClinicalName = $x(".//*[text()='Name Type']/parent::*/parent::*//select//option[@value='clinicalName']");
    SelenideElement nameTypeDropdownOption5ApprovalName = $x(".//*[text()='Name Type']/parent::*/parent::*//select//option[@value='approvalName']");
    SelenideElement nameTypeDropdownOption6ALL = $x(".//*[text()='Name Type']/parent::*/parent::*//select//option[@value='All']");


    SelenideElement nameTypeDefaultValue = $x("//article[contains(@class, 'CPDSearchPanel')]//span[text()='Name Type']/parent::*/following-sibling::div//div/select");
    SelenideElement FullSearchToggelOff = $x("//article[contains(@class, 'CPDSearchPanel')]//label[text()='Full Search']/following-sibling::lightning-input/div//span[contains(@class, 'slds-checkbox_faux_container')]//span[@class='slds-checkbox_off']");
    SelenideElement countryToggelOff = $x("//article[contains(@class, 'CPDSearchPanel')]//label[text()='Country/Region']/following-sibling::lightning-input/div//span[contains(@class, 'slds-checkbox_faux_container')]//span[@class='slds-checkbox_off']");
    SelenideElement name = $x("//label[text()='Name']//following-sibling::div/input");
    SelenideElement country = $x("//label[text()='" + COUNTRY__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel() + "']//following-sibling::div/input");
    SelenideElement region = $x("//label[text()='Region']//following-sibling::div/input");
    SelenideElement fullSearch = $x("//label[text()='Full Search']/parent::div//span[@class='slds-checkbox_faux_container']");
    SelenideElement country_Region = $x("//label[text()='Country/Region']/parent::div//span[@class='slds-checkbox_faux_container']");
    SelenideElement continue_Btn = $x("//button[text()='Continue']");
    SelenideElement cp_ResultPanel = $("article." + SystemProperties.NAMESPACE_CORE + "CPDBrowser");
    SelenideElement cp_PaginationPanel = $("div.stickybottom." + SystemProperties.NAMESPACE_CORE + "CPDBrowser");
    SelenideElement cp_ResultCountTop = $("div.customPagination span.slds-badge");
    SelenideElement cp_ResultCountBottom = $("div.stickybottom span");
    ElementsCollection cpd_selectItem_Result = $$x(".//article[contains(@class, '" + SystemProperties.NAMESPACE_CORE + "CPDBrowser')]//tr//label");
    SelenideElement withDrawnLicenceToggle = cpdBrowserSearchSectionParent.$x(".//lightning-input[@title='" + LocalizationUtils.translate("Withdrawn License") + "']");
    SelenideElement withDrawnLicenceToggleOn = cpdBrowserSearchSectionParent.$$("label").findBy(exactText("Include Withdrawn License"));
    SelenideElement withDrawnLicenceToggleOff = cpdBrowserSearchSectionParent.$$("label").findBy(exactText("Exclude Withdrawn License"));
    SelenideElement gearIcon = $x(".//button[@title='" + LocalizationUtils.translate("Settings") + "']");
    OverlaysComponent overlaysComponent = new OverlaysComponent(cpdBrowserParent);
    private SelenideElement settingsPopUpParent = $x("//div[@role='dialog'][.//*[text() = '" + LocalizationUtils.translate("Customize Columns") + "']]");

    private SelenideElement toSelectedIconOnSettingsPopUp = settingsPopUpParent.$x(".//button[@title = '" + LocalizationUtils.translate("Move selection to Selected") + "' or @title='Move to Selected']");
    private SelenideElement saveButtonOnSettingsPopUp = settingsPopUpParent.$$("button").find(exactText(LocalizationUtils.translate("Save")));

    @Override
    public ICPDBrowserOverlay selectItem(String item) {
        nameType.shouldBe(visible, Duration.ofSeconds(8)).selectOptionByValue(item);
        //Selenide.sleep(300);
        // actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectAnyItem(String itemNumber) {
        SelenideElement selectRadio = $x("//span[text()='Select Item " + itemNumber + "']//parent::label");
        selectRadio.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectItemByApprovalname(String name) {
        overlaysComponent.selectRadioButtonByColumnAndValue(UIStrings.APPROVAL_NAME, name);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectItemByLicenseNumber(String licenseNumber) {
        overlaysComponent.selectRadioButtonByColumnAndValue(UIStrings.LICENSE_NUMBER, licenseNumber);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectItemWithWithdrawnLicenseByInactiveDate(String inactiveDate) {
        overlaysComponent.selectRadioButtonByColumnAndValue(UIStrings.WITHDRAWN_LICENSE, inactiveDate);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyCPDSearchPanelField() {

        searchKey_Txt.shouldBe(visible);
        nameType.shouldBe(visible);
        name.shouldBe(visible);
        country.shouldBe(visible);
        country_Region.shouldBe(visible);
        fullSearch.shouldBe(visible);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyCPDSearchPanelDefaultField() {

        nameTypeDefaultValue.shouldBe(visible);
        FullSearchToggelOff.shouldBe(visible);
        countryToggelOff.shouldBe(visible);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay setSearchKey(String searchKey) {
        searchKey_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).setValue(searchKey);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay clearSearchKey() {
        searchKey_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectCountry(String countryName) {
        clearCountry();
        selectItem(cpdBrowserSearchSectionParent, COUNTRY__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel(), countryName);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay clearCountry() {
        country.shouldBe(exist).setValue("");
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay executeBrowserSearch() {
        executeSearch_Btn.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectItemOne() {
        selectItem_Radio.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(enabled, Duration.ofSeconds(40));
        JavaScriptFunction.scrollIntoView(selectItem_Radio);
        selectItem_Radio.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay clickSelectBtn() {
        select_Btn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(select_Btn);
        select_Btn.click(ClickOptions.usingJavaScript());
        //encodeSuccessMessage.shouldBe(visible, Duration.ofSeconds(15));
        //Selenide.sleep(1000);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public IProductSectionOverlay clickCancelBtn() {
        cancel_Btn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(cancel_Btn);
        cancel_Btn.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductFullViewEdit clickConfirmSelectionBtn() {
        selectConfirmation_Btn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = parent.$$x(".//label").find(exactText(comboboxName)).parent().parent().parent().$x(".//input");
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }


    @Override
    public void verifyNameTypeCodeListValues() {

        nameType.click(ClickOptions.usingJavaScript());
        nameTypeDropdownOption1Ingredients.shouldBe(visible);
        nameTypeDropdownOption2ProductName.shouldBe(visible);
        nameTypeDropdownOption3GenericName.shouldBe(visible);
        nameTypeDropdownOption4ClinicalName.shouldBe(visible);
        nameTypeDropdownOption5ApprovalName.shouldBe(visible);
        nameTypeDropdownOption6ALL.shouldBe(visible);


    }

    @Override
    public void verifyCountryRegionCodeListValues() {

        country_Region.click(ClickOptions.usingJavaScript());
        Selenide.sleep(3000);
        region.getText().contains("World");


    }


    @Override
    public ICPDBrowserOverlay clickContinueBtn() {
        try {
            continue_Btn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        } catch (Throwable ignored) {
        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyCPDResultSection() {
        cp_ResultPanel.shouldBe(visible).isDisplayed();
        cp_PaginationPanel.shouldBe(visible).isDisplayed();
        cp_ResultCountTop.shouldBe(visible).isDisplayed();
        cp_ResultCountBottom.shouldBe(visible).isDisplayed();
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay pageButtonDisable(String count) {
        SelenideElement pageButton = $x("//div[contains(@class, '" + SystemProperties.NAMESPACE_CORE + "CPDBrowser')]//button[@name='" + count + "']");
        pageButton.shouldBe(disabled);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay pageButtonEnable(String count) {
        SelenideElement pageButton = $x("//div[contains(@class, '" + SystemProperties.NAMESPACE_CORE + "CPDBrowser')]//button[@name='" + count + "']");
        pageButton.shouldBe(enabled);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay clickOnPageButton(String count) {
        SelenideElement pageButton = $x("//div[contains(@class, '" + SystemProperties.NAMESPACE_CORE + "CPDBrowser')]//button[@name='" + count + "']");
        pageButton.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyCPD_ResultCount() {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode("Verifying CPD Result count");
        ElementsCollection count = cpd_selectItem_Result.shouldHave(size(50));
        //return count.intValue();
        if (count.size() == 50) {
            extentTest.log(Status.PASS, "CPD result count : " + count.size());
        } else {
            extentTest.log(Status.FAIL, "CPD result count : " + count.size());
        }

        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay turnWithdrawnLicenseToggleOnOff() {
        withDrawnLicenceToggle.shouldBe(visible, Duration.ofSeconds(10));
        withDrawnLicenceToggle.shouldBe(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay turnWithdrawnLicenseToggle(boolean isOn) {
        withDrawnLicenceToggle.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        final boolean isToggleCurrentStateOn = "true".equals(withDrawnLicenceToggle.getAttribute("checked"));
        if (isOn != isToggleCurrentStateOn) {
            withDrawnLicenceToggle.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyfooterTestWithdrawnLicense(String footerString) {

        if (footerString.equals("Include Withdrawn License")) {
            String footer = withDrawnLicenceToggleOn.shouldBe(visible, Duration.ofSeconds(10)).getText();
            Assert.assertEquals(footerString, footer);
        } else {
            String footer = withDrawnLicenceToggleOff.shouldBe(visible, Duration.ofSeconds(10)).getText();
            Assert.assertEquals(footerString, footer);
        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyColumnPresentOnSearchResultPage(String column) {
        SelenideElement columnEl = $x("//span[text()='" + column + "']");
        columnEl.shouldBe(visible, Duration.ofSeconds(20));
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyColumnnotPresentOnSearchResultPage(String column) {
        SelenideElement columnEl = $x("//span[text()='" + column + "']");
        columnEl.shouldBe(disappear, Duration.ofSeconds(20));
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyColumnIsLocked(String column) {
        SelenideElement columnLock = $x("//span[text()='" + column + "']").parent().sibling(0);
        gearIcon.shouldBe(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(2000);
        columnLock.shouldBe(visible, Duration.ofSeconds(20));
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyValueInWithdrawnLicenseColumn(String data) {
        //lightning-formatted-date-time
        ArrayList list = new ArrayList<String>();
        ElementsCollection columnItems = $$x("//span[@title='Withdrawn License']//following::lightning-base-formatted-text");
        columnItems.forEach((e) -> {
            list.add(e.getText());
        });
        Assert.assertTrue(list.contains(data), "" + data + " doesn't exist in the column");
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyTextUnderWithdrawnLicenseToggleTurnOff(String text) {
        SelenideElement textUnderToggle = $x("//label[text()='" + LocalizationUtils.translate("Withdrawn License") + "']/parent::*//span[@class='slds-checkbox_off']");
        textUnderToggle.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .shouldHave(exactText(text));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyTextUnderWithdrawnLicenseToggleTurnOn(String text) {
        SelenideElement textUnderToggle = $x("//label[text()='" + LocalizationUtils.translate("Withdrawn License") + "']/parent::*//span[@class='slds-checkbox_on']");
        textUnderToggle.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .shouldHave(exactText(text));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyNameOfWithdrawnLicenseColumn(String columnName) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfGridColumns().contains(columnName));
        Assert.assertTrue(overlaysComponent.getListOfGridColumns().contains(columnName));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyLicenseProductTypeOptions(List<String> expectedOptions) {
        SelenideElement licenseProductTypeComboBox = cpdBrowserParent.$x(".//div[@role = 'combobox'][.//label[text()='" + LICENSE_PRODUCT_TYPE__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel() + "']]");
        licenseProductTypeComboBox.click();
        By comboboxOptions = By.xpath(".//div[@role='option']//span[@part='label']");
        TimeUtils.tryWaitUntil(() -> !licenseProductTypeComboBox.$$(comboboxOptions).isEmpty());
        List<String> actualOptions = licenseProductTypeComboBox
                .$$(comboboxOptions).texts();
        licenseProductTypeComboBox.shouldBe(enabled).click();
        Assert.assertEquals(Set.copyOf(actualOptions), Set.copyOf(expectedOptions));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectLicenseProductTypes(List<String> licenseProductTypes) {
        SelenideElement licenseProductTypeComboBox = cpdBrowserParent.$x(".//div[@role = 'combobox'][.//label[text()='" + LICENSE_PRODUCT_TYPE__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel() + "']]");
        licenseProductTypeComboBox.click();
        licenseProductTypes.forEach((el) -> licenseProductTypeComboBox.$x(".//div[@role='option'][.//text()='" + el + "']//input").click(ClickOptions.usingJavaScript()));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectProductTypes(List<String> productTypes) {
        SelenideElement productTypeComboBox = cpdBrowserParent.$x(".//div[@role = 'combobox'][.//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.PRODUCT_TYPE__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel() + "']]");
        productTypeComboBox.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        productTypes.forEach((el) -> productTypeComboBox.$x(".//div[@role='option'][.//text()='" + el + "']//input").click(ClickOptions.usingJavaScript()));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyTheColumnsOfTheResultsTable(List<String> listOfExpectedColumns) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfGridColumns() == listOfExpectedColumns);
        Assert.assertTrue(overlaysComponent.getListOfGridColumns().containsAll(listOfExpectedColumns) &&
                        listOfExpectedColumns.containsAll(overlaysComponent.getListOfGridColumns()),
                "Expected: " + listOfExpectedColumns + "; but obtained: " + overlaysComponent.getListOfGridColumns());
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifySortOrderForResultColumns(List<String> listOfExpectedColumns) {
        TimeUtils.tryWaitUntil(() -> !overlaysComponent.getListOfGridColumns().isEmpty());
        Assert.assertEquals(overlaysComponent.getListOfGridColumns(), listOfExpectedColumns);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay clickGearIcon() {
        gearIcon.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay saveSettings() {
        saveButtonOnSettingsPopUp.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        saveButtonOnSettingsPopUp.shouldBe(disappear, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    private ElementsCollection availableElementsOnSettingsPopUp() {
        return settingsPopUpParent.shouldBe(visible)
                .$$x(".//div[*[text()='" + LocalizationUtils.translate("Available") + "']]//li");
    }

    @Override
    public ICPDBrowserOverlay moveAllAvailableFieldsToSelectedOnSettingsPopUp() {
        for (SelenideElement el : availableElementsOnSettingsPopUp()) {
            el.click();
            el.$x("./div").shouldHave(attribute("aria-selected", "true"));
            toSelectedIconOnSettingsPopUp.click();

        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyConstituentValues(List<String> expectedConstituentValues) {
        ElementsCollection constituentElements = cpdBrowserParent.$$x(".//div[./*/b/text()[contains(., 'Details')]]//preceding-sibling::div/lightning-formatted-text");
        TimeUtils.tryWaitUntil(() -> !constituentElements.isEmpty());
        constituentElements.last().scrollIntoView("{block: 'center', inline: 'nearest'}");
        List<String> constituentValues = constituentElements.texts();
        Assert.assertEquals(Set.copyOf(constituentValues), Set.copyOf(expectedConstituentValues));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyFormulationValue(String formulation) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getInputFieldValue(LocalizationUtils.translate(ProductFields.FORMULATION_ID.getLabel())).equals(formulation));
        Assert.assertEquals(overlaysComponent.getInputFieldValue(LocalizationUtils.translate(ProductFields.FORMULATION_ID.getLabel())), formulation);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyIngredientValue(String ingredient) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.INGREDIENT)).equals(ingredient));
        Assert.assertEquals(overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.INGREDIENT)), ingredient);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyIngredientValueBelongsToIngredientsList(List<String> ingredients) {
        TimeUtils.tryWaitUntil(() -> ingredients.contains(overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.INGREDIENT))));
        Assert.assertTrue(ingredients.contains(overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.INGREDIENT))));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyStrengthValue(String strength) {
        TimeUtils.tryWaitUntil(() -> UiStringUtils.removeTrailingZeros(overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.STRENGTH))).equals(strength));
        Assert.assertEquals(UiStringUtils.removeTrailingZeros(overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.STRENGTH))), strength);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyStrengthUnitValue(String strengthUnit) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.STRENGTH_UNIT)).equals(strengthUnit));
        Assert.assertEquals(overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.STRENGTH_UNIT)), strengthUnit);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyCompanyProductCodeValue(String expectedValue) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getInputFieldValue(COMPANY_PRODUCT_CODE__PRODUCT_CONFIG__PRODUCT_INFORMATION.getLocalizedLabel()).equals(expectedValue));
        Assert.assertEquals(overlaysComponent.getInputFieldValue(COMPANY_PRODUCT_CODE__PRODUCT_CONFIG__PRODUCT_INFORMATION.getLocalizedLabel()), expectedValue);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }
    @Override
    public ICPDBrowserOverlay verifyNameValue(String expectedValue) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getInputFieldValue(NAME__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel()).equals(expectedValue));
        Assert.assertEquals(overlaysComponent.getInputFieldValue(NAME__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel()), expectedValue);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }
    @Override
    public ICPDBrowserOverlay verifyCountryValue(String expectedValue) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getInputFieldValue(COUNTRY__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel()).equals(expectedValue));
        Assert.assertEquals(overlaysComponent.getInputFieldValue(COUNTRY__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel()), expectedValue);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }


    @Override
    public ICPDBrowserOverlay verifyAllFields(CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        if (Objects.nonNull(cpdSearchFieldsForDto.getCompanyProductCode())) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .verifyCompanyProductCodeValue(cpdSearchFieldsForDto.getCompanyProductCode());
        }
        if (Objects.nonNull(cpdSearchFieldsForDto.getName())) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .verifyNameValue(cpdSearchFieldsForDto.getName());
        }
        if (Objects.nonNull(cpdSearchFieldsForDto.getCountry())) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .verifyCountryValue(cpdSearchFieldsForDto.getCountry());
        }
        if (Objects.nonNull(cpdSearchFieldsForDto.getStrength())) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .verifyStrengthValue(cpdSearchFieldsForDto.getStrength());
        }
        if (Objects.nonNull(cpdSearchFieldsForDto.getStrengthUnit())) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .verifyStrengthUnitValue(cpdSearchFieldsForDto.getStrengthUnit());
        }
        if (Objects.nonNull(cpdSearchFieldsForDto.getFormulation())) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .verifyFormulationValue(cpdSearchFieldsForDto.getFormulation());
        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay setName(String name) {
        overlaysComponent.setValueToInputField(NAME__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel(), name);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay setFormulation(String formulation) {
        overlaysComponent.fillAndSelectInputField(LocalizationUtils.translate(ProductFields.FORMULATION_ID.getLabel()), formulation);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay setIngredient(String ingredient) {
        overlaysComponent.fillAndSelectByClickingInputField(LocalizationUtils.translate(UIStrings.INGREDIENT), ingredient);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectIngredient(String ingredient) {
        overlaysComponent.fillAndSelectInputField(LocalizationUtils.translate(UIStrings.INGREDIENT), ingredient);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay setStrength(String concentration) {
        overlaysComponent.setValueToInputField(LocalizationUtils.translate(UIStrings.STRENGTH), concentration);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay setStrengthUnit(String strengthUnit) {
        overlaysComponent.fillAndSelectInputField(LocalizationUtils.translate(UIStrings.STRENGTH_UNIT), strengthUnit);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay setCompanyProductCode(String companyProductCode) {
        overlaysComponent.fillAndSelectInputField(COMPANY_PRODUCT_CODE__PRODUCT_CONFIG__PRODUCT_INFORMATION.getLocalizedLabel(), companyProductCode);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyFormulationInSearchResults(String formulation) {
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(ProductFields.FORMULATION_ID.getLabel()).stream().allMatch(el -> el.equals(formulation)));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyIngredientsInSearchResults(String ingredient) {
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).stream().allMatch(el -> el.equals(ingredient)));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyStrengthAndUnitInSearchResults(String strengthAndUnit) {
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.STRENGTH_AND_UNIT)).stream().allMatch(el -> el.equals(strengthAndUnit)));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyAllStrengthAndUnitColumnCellsContainsValueInSearchResults(String strengthAndUnit) {
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.STRENGTH_AND_UNIT)).stream().allMatch(el -> el.contains(strengthAndUnit)));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyAllApprovalNameColumnCellsContainsValueInSearchResults(String value) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfColumnValues(APPROVAL_NAME__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel()).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(APPROVAL_NAME__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel()).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(APPROVAL_NAME__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel()).stream().allMatch(e -> e.contains(value)));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyAllCompanyProductCodeColumnCellsContainsValueInSearchResults(String value) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfColumnValues(COMPANY_PRODUCT_CODE__PRODUCT_CONFIG__PRODUCT_INFORMATION.getLocalizedLabel()).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(COMPANY_PRODUCT_CODE__PRODUCT_CONFIG__PRODUCT_INFORMATION.getLocalizedLabel()).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(COMPANY_PRODUCT_CODE__PRODUCT_CONFIG__PRODUCT_INFORMATION.getLocalizedLabel()).stream().allMatch(e -> e.contains(value)));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyAllLicenseTypeColumnCellsContainsOneOfPossibleValuesInSearchResults(List<String> possibleValues) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfColumnValues(LICENSE_TYPE__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel()).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(LICENSE_TYPE__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel()).size() > 0);
        for (String licenseTypeCellValue : overlaysComponent.getListOfColumnValues(LICENSE_TYPE__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel())) {
            Assert.assertTrue(possibleValues.stream().anyMatch(licenseTypeCellValue::contains), licenseTypeCellValue + " should be in possible values: " + possibleValues);
        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyAllIngredientsColumnCellsValueInSearchResults(String value) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).stream().allMatch(e -> e.equals(value)));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyAtLeastOneIngredientColumnCellValueInSearchResults(String value) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).stream().anyMatch(e -> e.equals(value)));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifySelectedProductType(String productType) {
        SelenideElement productTypeComboBox = cpdBrowserParent.$x(".//div[@role = 'combobox'][.//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.PRODUCT_TYPE__COMPANY_PRODUCT_DICTIONARY__NA.getLocalizedLabel() + "']]");
        Assert.assertEquals(productTypeComboBox.parent().$x(".//span/span").getText(), productType);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay moveSpecificAvailableFieldsToSelectedOnSettingsPopUp(String availableField) {
        for (SelenideElement el : availableElementsOnSettingsPopUp()) {
            if (el.getText().equals(availableField)) {
                el.click();
                el.$x("./div").shouldHave(attribute("aria-selected", "true"));
                toSelectedIconOnSettingsPopUp.click();
            }
        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyNonCompanyProductInSearchResults(String productType) {
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(UIStrings.NON_COMPANY_PRODUCT).stream().anyMatch(el -> el.equals(productType)));
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay clickToEnableFullSearch() {
        fullSearch.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay fillAllFields(CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        if (cpdSearchFieldsForDto.getNameType() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .selectItem(cpdSearchFieldsForDto.getNameType());
        }
        if (cpdSearchFieldsForDto.getName() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setName(cpdSearchFieldsForDto.getName());
        }
        if (cpdSearchFieldsForDto.getCountry() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .selectCountry(cpdSearchFieldsForDto.getCountry());
        }
        if (cpdSearchFieldsForDto.getLicenseProductTypes() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .selectLicenseProductTypes(cpdSearchFieldsForDto.getLicenseProductTypes());
        }
        if (cpdSearchFieldsForDto.getFormulation() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setFormulation(cpdSearchFieldsForDto.getFormulation());
        }
        if (cpdSearchFieldsForDto.getIngredient() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .selectIngredient(cpdSearchFieldsForDto.getIngredient());
        }
        if (cpdSearchFieldsForDto.getStrength() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setStrength(cpdSearchFieldsForDto.getStrength());
        }
        if (cpdSearchFieldsForDto.getStrengthUnit() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setStrengthUnit(cpdSearchFieldsForDto.getStrengthUnit());
        }

        if (cpdSearchFieldsForDto.getWithdrawnLicense() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .turnWithdrawnLicenseToggleOnOff();
        }
        if (cpdSearchFieldsForDto.getProductTypes() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .selectProductTypes(cpdSearchFieldsForDto.getProductTypes());
        }
        if (cpdSearchFieldsForDto.getCompanyProductCode() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setCompanyProductCode(cpdSearchFieldsForDto.getCompanyProductCode());
        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay deSelectIngredient(String ingredient) {
        overlaysComponent.deSelectInputValue(ingredient);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay setIngredient(List<String> ingredientList) {
        for (String ingredient : ingredientList) {
            overlaysComponent.fillAndSelectByClickingInputField(LocalizationUtils.translate(UIStrings.INGREDIENT), ingredient);
        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyListOfIngredientsColumnCellsContainValueInSearchResults(List<String> ingredientList) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).size() > 0);
        Assert.assertTrue(overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).size() > 0);
        for (String ingredient : ingredientList) {
            Assert.assertTrue(overlaysComponent.getListOfColumnValues(LocalizationUtils.translate(UIStrings.INGREDIENTS)).stream().allMatch(e -> e.contains(ingredient)));
        }
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay verifyRecordsCountUnderResultSection(int expectedCount) {
        String[] partsToSpace = cp_ResultCountBottom.shouldBe(visible, TimeUtils.TIMEOUT_XL).getText().split(" ");
        //partsToSpace.length - 1 is the last element of Array
        int count = Integer.parseInt(partsToSpace[partsToSpace.length - 1]);
        Assert.assertEquals(count, expectedCount);
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }
}
