package domain.web.page_objects_unified.overlays;

import data.dto.WHODDSearchFieldsDto;
import data.picklists.CountrySnowflake;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;

import java.util.List;

public interface IWhoDrugBrowserOverlay {
    IWhoDrugBrowserOverlay verifyCountryFilled(CountrySnowflake expectedCountry);

    IProductOverlay closeBrowser();

    IWhoDrugBrowserOverlay clickSearchBtn(String nameType);

    IWhoDrugBrowserOverlay selectFirstRecord();

    IWhoDrugBrowserOverlay selectFirstRadioButton();

    IWhoDrugBrowserOverlay clickOnCrossRemoveIcon();

    IWhoDrugBrowserOverlay confirmEncoding();

    IWhoDrugBrowserOverlay executeSearch();

    IWhoDrugBrowserOverlay selectItemOne();

    IWhoDrugBrowserOverlay clickSelectBtn();

    IProductSectionOverlay clickConfirmSelectionBtn();

    IWhoDrugBrowserOverlay selectItemByProductId(String productId);

    IWhoDrugBrowserOverlay verifyItemWithProductIdIsSelected(String productId);

    IWhoDrugBrowserOverlay verifyItemWithProductIdPresentInResult(String productId);

    IWhoDrugBrowserOverlay setCountry(String countryName);

    IWhoDrugBrowserOverlay selectDrugByCountry(String country);

    IWhoDrugBrowserOverlay turnFullSearch(boolean isOn);

    IWhoDrugBrowserOverlay nameSearchField(String productname);

    IWhoDrugBrowserOverlay setCountryText(String countryName);

    IWhoDrugBrowserOverlay verifyCountryText(String countryName);

    IWhoDrugBrowserOverlay setProductName(String productName);

    IWhoDrugBrowserOverlay verifyProductName(String productName);

    IWhoDrugBrowserOverlay setIngredient(String ingredient);

    IWhoDrugBrowserOverlay setFormulation(String formulation);

    IWhoDrugBrowserOverlay setStrengthAndUnit(String strengthAndUnit);

    IWhoDrugBrowserOverlay verifySearchButtonIsDisplayed(boolean isDisplayed);

    IWhoDrugBrowserOverlay selectDrugByMAH(String mah);

    IWhoDrugBrowserOverlay verifyAllCountryCellsAre(String expectedCountry);

    IWhoDrugBrowserOverlay verifyIngredientValue(List<String> ingredients);

    IWhoDrugBrowserOverlay verifyIngredientValueBelongsToIngredientsList(List<String> ingredients);

    IWhoDrugBrowserOverlay verifyAllFormulationCellsInSearchResultsAre(String formulation);

    IWhoDrugBrowserOverlay verifyAllIngredientCellsInSearchResultsAre(String ingredient);

    IWhoDrugBrowserOverlay verifyAllStrengthAndUnitCellsInSearchResultsAre(String strengthAndUnit);
    IWhoDrugBrowserOverlay verifyAllMahCellsInSearchResultsAre(String mah);
    IWhoDrugBrowserOverlay verifyAllProductNameCellsInSearchResultsContains(String name);

    IWhoDrugBrowserOverlay verifyAllFormulationCellsInSearchResultsContains(String formulation);

    IWhoDrugBrowserOverlay verifyAllIngredientCellsInSearchResultsContains(String ingredient);

    IWhoDrugBrowserOverlay verifyAllStrengthAndUnitCellsInSearchResultsContains(String strengthAndUnit);

    IWhoDrugBrowserOverlay verifyFooterFields(List<String> fields);

    IWhoDrugBrowserOverlay verifyColumnsOnSearchResultTable(List<String> expectedColumns);

    IWhoDrugBrowserOverlay verifyFieldLabelsInSearchCriteria(List<String> fieldLabels);

    IWhoDrugBrowserOverlay verifySearchFields(WHODDSearchFieldsDto whoddSearchFieldsDto);

    IWhoDrugBrowserOverlay closeErrorMessage();
    IWhoDrugBrowserOverlay expandAdvancedSearch();
    IWhoDrugBrowserOverlay setMedicalProductId(String value);
    IWhoDrugBrowserOverlay setMAH(String value);
    IWhoDrugBrowserOverlay setAtcCodeDescription(String value);
    IWhoDrugBrowserOverlay verifyAvailableFilters(List<String> values);

    IWhoDrugBrowserOverlay deSelectIngredient(String ingredient);

    IWhoDrugBrowserOverlay setIngredient(List<String> ingredientList);

    IWhoDrugBrowserOverlay verifyListOfIngredientCellsInSearchResultsContains(List<String> ingredientList);
}
