package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.*;
import data.SystemProperties;
import data.constans.UIStrings;
import data.dto.WHODDSearchFieldsDto;
import data.picklists.CountrySnowflake;
import data.sobjectfields.ProductFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.assertj.core.api.Assertions.assertThat;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.TimeUtils.waitABit;

public class WhoDrugBrowserOverlay implements IWhoDrugBrowserOverlay {

    private final SelenideElement parent = $x(".//div[@role='dialog'][.//h1/text()[contains(. , 'WHO')]]"),

            closeButton = parent.$$x(".//button").findBy(attribute("title", "Close this window")),
            countryInput = parent.$$("input").findBy(attribute("placeholder", "Search Country")),
            searchButton = parent.$$x(".//button").findBy(text("Search")),
            selectButton = parent.$$x(".//button").findBy(text("Select")),
            productTypeDropdown = parent.$x(".//span[text() = 'Product Type']/../..//select"),
            confirmEncodingButton = $x("//h2[contains(text(), 'Confirmation')]/../..//button[text() = 'OK']");

    SelenideElement browserSearchSectionParent = $("div.sticky."+ SystemProperties.CORE_PACKAGE +"WHODrugBrowser");
    SelenideElement executeSearch_Btn = browserSearchSectionParent.$$("button").find(text("Search"));
    SelenideElement browserResultSectionParent = $("article."+SystemProperties.CORE_PACKAGE+"WHODrugResultPanel."+SystemProperties.CORE_PACKAGE+"WHODrugBrowser");

    SelenideElement selectItem_Radio = browserResultSectionParent.$x(".//span[text()='Select Item 1']");
    SelenideElement select_Btn = $x("//div[contains(@class,'modal-body')] //button[@name='submit']");
    SelenideElement selectConfirmation_Btn = $x(".//button[text()='OK']");
    SelenideElement removeIcon = $x("//*[@title='Remove']");

    private final ElementsCollection radioButtonList = parent.$$x(".//input[@type = 'radio']");
    private final SelenideElement selectFirstRadioButton = $x("(//*[contains(@class,'modal-body')] //input[@type = 'radio'])[1]");
    SelenideElement fullSearchToggle = $x(".//lightning-input[@title='" + LocalizationUtils.translate(UIStrings.PERFORM_A_SUBSTRING_SEARCH) + "']//input");

    private final By input = By.xpath(".//input[@type='text'][not(ancestor::div[contains(@class,'Hide')])]");
    //Search Section
    SelenideElement country_Txt = browserSearchSectionParent.$(fieldParent("Country")).parent().$(input);
    SelenideElement productName_Txt = browserSearchSectionParent.$(fieldParent("Product Name")).parent().$(input);
    SelenideElement nameSearch=$x("//input[@placeholder='Search Name']");
    ElementsCollection countryCells = browserResultSectionParent.$$x(".//td[@data-label='Country']//lightning-base-formatted-text");
    ElementsCollection footerSectionFields = $$x(".//div[@class='customboxshadow']//b");
    SelenideElement mah = browserSearchSectionParent.$(fieldParent(UIStrings.MARKETING_AUTHORIZATION_HOLDER)).parent().$(input);
    SelenideElement medicalProductId = browserSearchSectionParent.$(advancedSearchFieldParent(UIStrings.MEDICINAL_PRODUCT_ID)).$(input);
    SelenideElement atcCodeDescription = browserSearchSectionParent.$(advancedSearchFieldParent(UiSheetLabelsFromSnowflake_A_C.ATC_CODE_DESCRIPTION__WHODRUG_BROWSER__ADVANCED_SEARCH.getLocalizedLabel())).$(input);
    ElementsCollection availableFilterLabels = parent.$$x(".//div[contains(@class, 'slds-grid')]//label");
    ElementsCollection selectedIngredients = parent.$$x(".//div[contains(@class, 'TypeaheadPicklist')][.//label='" + UIStrings.INGREDIENT + "']//div[@role='option']/span");

    private final By fieldParent(String fieldLabel) {
        return By.xpath(".//div[contains(@class, 'slds-form-element')][.//text()=\"" + fieldLabel + "\"]");
    }

    private final By advancedSearchFieldParent(String fieldLabel) {
        return By.xpath(".//div[contains(@class, 'customInlineBlock')][.//text()=\"" + fieldLabel + "\"]");
    }

    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parent);

    @Override
    public IWhoDrugBrowserOverlay verifyCountryFilled(CountrySnowflake expectedCountry) {
        assertThat(countryInput.getValue()).isEqualTo(expectedCountry.getLabelLocalized());
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IProductOverlay closeBrowser() {
        closeButton.execute(jsClick());
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay clickSearchBtn(String nameType) {
        productTypeDropdown.selectOption(nameType);
        searchButton.execute(jsClick());
        waitForHTML();
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay selectFirstRecord() {
        waitABit();
        radioButtonList.get(0).shouldBe(exist,Duration.ofSeconds(20)).execute(jsClick());
        selectButton.shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay selectFirstRadioButton() {

        selectFirstRadioButton.shouldBe(exist,Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay clickOnCrossRemoveIcon() {

        removeIcon.shouldBe(exist,Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay confirmEncoding() {
        confirmEncodingButton.shouldBe(visible).execute(jsClick());
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay executeSearch() {
        executeSearch_Btn.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(enabled,Duration.ofSeconds(50)).execute(jsClick());
        WaitUtils.waitForSpinnerToDisappear();
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay selectItemOne() {
        overlaysComponent.selectFirstFoundRadioButtonInTable();
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay clickSelectBtn() {
        select_Btn.shouldBe(exist,Duration.ofSeconds(20)).shouldBe(enabled,Duration.ofSeconds(20)).
        execute(jsClick());
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IProductSectionOverlay clickConfirmSelectionBtn() {
        selectConfirmation_Btn.shouldBe(visible,TimeUtils.TIMEOUT_XL).shouldBe(enabled,TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay selectItemByProductId(String productId) {
        overlaysComponent.selectRadioButtonByColumnAndValue(UiSheetLabelsFromSnowflake_M_Z.MEDICINAL_PRODUCT_ID__WHODRUG_BROWSER__RESULTS.getLocalizedLabel(), productId);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay verifyItemWithProductIdIsSelected(String productId) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.checkIfCheckBoxWithColumnAndValueSelected(UiSheetLabelsFromSnowflake_M_Z.MEDICINAL_PRODUCT_ID__WHODRUG_BROWSER__RESULTS.getLocalizedLabel(),productId));
        Assert.assertTrue(overlaysComponent.checkIfCheckBoxWithColumnAndValueSelected(UiSheetLabelsFromSnowflake_M_Z.MEDICINAL_PRODUCT_ID__WHODRUG_BROWSER__RESULTS.getLocalizedLabel(),productId), "CheckBox with Medicinal Prod Id " + productId + " should be selected");
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyItemWithProductIdPresentInResult(String productId) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.checkIfRowWithColumnTextExists(UiSheetLabelsFromSnowflake_M_Z.MEDICINAL_PRODUCT_ID__WHODRUG_BROWSER__RESULTS.getLocalizedLabel(),productId));
        Assert.assertTrue(overlaysComponent.checkIfRowWithColumnTextExists(UiSheetLabelsFromSnowflake_M_Z.MEDICINAL_PRODUCT_ID__WHODRUG_BROWSER__RESULTS.getLocalizedLabel(),productId), "WHO Drug with Medicinal Prod Id " + productId + " not present in results");
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setCountry(String countryName) {
        overlaysComponent.setValueToInputField(UiSheetLabelsFromSnowflake_A_C.COUNTRY__WHODRUG_BROWSER__NA.getLocalizedLabel(), countryName);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay selectDrugByCountry(String country) {
        overlaysComponent.selectRadioButtonByColumnAndValue(UiSheetLabelsFromSnowflake_A_C.COUNTRY__WHODRUG_BROWSER__RESULTS.getLocalizedLabel(), country);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay turnFullSearch(boolean isOn) {
        if (fullSearchToggle.shouldBe(visible).isSelected() != isOn) {
            fullSearchToggle.click(ClickOptions.usingJavaScript());
        }
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay nameSearchField(String productname) {
        JavaScriptFunction.waitForPageLoad();
        nameSearch.shouldBe(visible,Duration.ofSeconds(30)).shouldBe(enabled,Duration.ofSeconds(30)).clear();
        Selenide.sleep(1000);
        nameSearch.shouldBe(visible,Duration.ofSeconds(30)).shouldBe(enabled,Duration.ofSeconds(30)).setValue(productname);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setCountryText(String countryName) {
        country_Txt.shouldBe(visible,Duration.ofSeconds(30)).shouldBe(enabled,Duration.ofSeconds(30)).clear();
        country_Txt.setValue(countryName);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyCountryText(String countryName) {
        country_Txt.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(Condition.value(countryName));
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setProductName(String productName) {
        productName_Txt.shouldBe(visible,Duration.ofSeconds(30)).shouldBe(enabled,Duration.ofSeconds(30)).setValue(productName);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyProductName(String productName) {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getInputFieldValue(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()).equals(productName));
        Assert.assertEquals(overlaysComponent.getInputFieldValue(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), productName);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setIngredient(String ingredient) {
        overlaysComponent.fillAndSelectByClickingInputField(LocalizationUtils.translate(UIStrings.INGREDIENT), ingredient);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setFormulation(String formulation) {
        overlaysComponent.setValueToInputField(LocalizationUtils.translate(ProductFields.FORMULATION_ID.getLabel()), formulation);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setStrengthAndUnit(String strengthAndUnit) {
        overlaysComponent.setValueToInputField(LocalizationUtils.translate(UIStrings.STRENGTH_AND_UNIT), strengthAndUnit);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay verifySearchButtonIsDisplayed(boolean isDisplayed) {
        TimeUtils.tryWaitUntil(()-> executeSearch_Btn.isDisplayed() == isDisplayed);
        Assert.assertEquals(executeSearch_Btn.scrollIntoView(true).isDisplayed(), isDisplayed, "Search button is not displayed");
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay selectDrugByMAH(String mah) {
        overlaysComponent.selectRadioButtonByColumnAndValue(UIStrings.MAH, mah);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyAllCountryCellsAre(String expectedCountry) {
        TimeUtils.tryWaitUntil(()->countryCells.size() > 0);
        countryCells.should(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(20));
        countryCells.stream().distinct().forEach(e->e.shouldBe(exactText(expectedCountry), Duration.ofSeconds(20)));
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyIngredientValue(List<String> ingredients) {
        TimeUtils.tryWaitUntil(()->!ingredients.containsAll(selectedIngredients.texts()));
        Assert.assertEqualsNoOrder(selectedIngredients.texts(), ingredients);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay verifyIngredientValueBelongsToIngredientsList(List<String> ingredients) {
        TimeUtils.tryWaitUntil(()->ingredients.contains(overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.INGREDIENT))));
        Assert.assertTrue(ingredients.contains(overlaysComponent.getInputFieldValue(LocalizationUtils.translate(UIStrings.INGREDIENT))), "Ingredient is not present in expected ingredients list: " + ingredients);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay verifyAllFormulationCellsInSearchResultsAre(String formulation) {
        List<String> listOfColumnValues = overlaysComponent.getListOfColumnValues(ProductFields.FORMULATION_ID.getLabel());
        Assert.assertTrue(listOfColumnValues.size() > 0, "Empty result returned");
        Assert.assertTrue(listOfColumnValues.stream().allMatch(el -> el.equals(formulation)), "Expected all values to be '" + formulation + "' , but got " + listOfColumnValues);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay verifyAllIngredientCellsInSearchResultsAre(String ingredient) {
        List<String> listOfColumnValues = overlaysComponent.getListOfColumnValues(UIStrings.INGREDIENTS);
        Assert.assertTrue(listOfColumnValues.size() > 0, "Empty result returned");
        Assert.assertTrue(listOfColumnValues.stream().allMatch(el -> el.equals(ingredient)), "Expected all values to be '" + ingredient + "' , but got " + listOfColumnValues);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay verifyAllStrengthAndUnitCellsInSearchResultsAre(String strengthAndUnit) {
        List<String> listOfColumnValues = overlaysComponent.getListOfColumnValues(UIStrings.STRENGTH_AND_UNIT);
        Assert.assertTrue(listOfColumnValues.size() > 0, "Empty result returned");
        Assert.assertTrue(listOfColumnValues.stream().allMatch(el -> el.equals(strengthAndUnit)), "Expected all values to be '" + strengthAndUnit + "' , but got " + listOfColumnValues);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyAllMahCellsInSearchResultsAre(String mah) {
        List<String> listOfColumnValues = overlaysComponent.getListOfColumnValues(UIStrings.MAH);
        Assert.assertTrue(listOfColumnValues.size() > 0, "Empty result returned");
        Assert.assertTrue(listOfColumnValues.stream().allMatch(el -> el.equals(mah)), "Expected all values to be '" + mah + "' , but got " + listOfColumnValues);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyAllProductNameCellsInSearchResultsContains(String name) {
        List<String> listOfColumnValues = overlaysComponent.getListOfColumnValues(UIStrings.PRODUCT_NAME);
        Assert.assertTrue(listOfColumnValues.size() > 0, "Empty result returned");
        Assert.assertTrue(listOfColumnValues.stream().allMatch(el -> el.contains(name)), "Expected all values to contain '" + name + "' , but got " + listOfColumnValues);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyAllFormulationCellsInSearchResultsContains(String formulation) {
        List<String> listOfColumnValues = overlaysComponent.getListOfColumnValues(ProductFields.FORMULATION_ID.getLabel());
        Assert.assertTrue(listOfColumnValues.size() > 0, "Empty result returned");
        Assert.assertTrue(listOfColumnValues.stream().allMatch(el -> el.contains(formulation)), "Expected all values to contain '" + formulation + "' , but got " + listOfColumnValues);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay verifyAllIngredientCellsInSearchResultsContains(String ingredient) {
        List<String> listOfColumnValues = overlaysComponent.getListOfColumnValues(UIStrings.INGREDIENTS);
        Assert.assertTrue(listOfColumnValues.size() > 0, "Empty result returned");
        Assert.assertTrue(listOfColumnValues.stream().allMatch(el -> el.contains(ingredient)), "Expected all values to contain '" + ingredient + "' , but got " + listOfColumnValues);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay verifyAllStrengthAndUnitCellsInSearchResultsContains(String strengthAndUnit) {
        List<String> listOfColumnValues = overlaysComponent.getListOfColumnValues(UIStrings.STRENGTH_AND_UNIT);
        Assert.assertTrue(listOfColumnValues.size() > 0, "Empty result returned");
        Assert.assertTrue(listOfColumnValues.stream().allMatch(el -> el.contains(strengthAndUnit)), "Expected all values to contain '" + strengthAndUnit + "' , but got " + listOfColumnValues);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyFooterFields(List<String> fields) {
        footerSectionFields.shouldHave(CollectionCondition.texts(fields));
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyColumnsOnSearchResultTable(final List<String> expectedColumns) {
        List<String> actualColumns = overlaysComponent.getListOfGridColumns();
        Assert.assertEquals(actualColumns, expectedColumns);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyFieldLabelsInSearchCriteria(List<String> fieldLabels) {
        expandAdvancedSearch();
        ElementsCollection searchFieldsLabels = browserSearchSectionParent.$$x(".//label[contains(@class,'slds-form-element__label')]");
        TimeUtils.tryWaitUntil(()->searchFieldsLabels.texts().equals(fieldLabels.size()));
        Assert.assertEquals(searchFieldsLabels.texts(), fieldLabels, "Search field labels do not match");
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay verifySearchFields(WHODDSearchFieldsDto whoddSearchFieldsDto) {
        if (Objects.nonNull(whoddSearchFieldsDto.getProductName())) {
            verifyProductName(whoddSearchFieldsDto.getProductName());
        }
        if (Objects.nonNull(whoddSearchFieldsDto.getCountry())) {
            verifyCountryText(whoddSearchFieldsDto.getCountry());
        }

        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    public IWhoDrugBrowserOverlay expandAdvancedSearch() {
        overlaysComponent.expandSection(UIStrings.ADVANCED_SEARCH);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
    @Override
    public IWhoDrugBrowserOverlay closeErrorMessage() {
        overlaysComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setMAH(String productName) {
        mah.shouldBe(visible,TimeUtils.TIMEOUT_XL).setValue(productName);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setMedicalProductId(String productName) {
        medicalProductId.shouldBe(visible,TimeUtils.TIMEOUT_XL).setValue(productName);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setAtcCodeDescription(String productName) {
        atcCodeDescription.shouldBe(visible,TimeUtils.TIMEOUT_XL).setValue(productName);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyAvailableFilters(final List<String> values) {
        Assert.assertTrue(availableFilterLabels.texts().containsAll(values));
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay deSelectIngredient(String ingredient) {
        overlaysComponent.deSelectInputValue(ingredient);
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay setIngredient(List<String> ingredientList) {
        for(String ingredient:ingredientList) {
            overlaysComponent.fillAndSelectByClickingInputField(LocalizationUtils.translate(UIStrings.INGREDIENT), ingredient);
        }
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay verifyListOfIngredientCellsInSearchResultsContains(List<String> ingredientList) {
        List<String> listOfColumnValues = overlaysComponent.getListOfColumnValues(UIStrings.INGREDIENTS);
        Assert.assertTrue(listOfColumnValues.size() > 0, "Empty result returned");
        for(String ingredient:ingredientList) {
            Assert.assertTrue(listOfColumnValues.stream().allMatch(el -> el.contains(ingredient)), "Expected all values to contain '" + ingredient + "' , but got " + listOfColumnValues);
        }
        return UnifiedPageFactory.getWhoDrugBrowserOverlay();
    }
}