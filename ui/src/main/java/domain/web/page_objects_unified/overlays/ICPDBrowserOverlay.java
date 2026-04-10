package domain.web.page_objects_unified.overlays;

import data.dto.CPDSearchFieldsForDto;
import domain.web.page_objects_unified.pages.IProductFullViewEdit;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;

import java.util.List;

public interface ICPDBrowserOverlay {
    ICPDBrowserOverlay selectItem(String item);

    ICPDBrowserOverlay setSearchKey(String searchKey);

    ICPDBrowserOverlay clearSearchKey();

    ICPDBrowserOverlay selectAnyItem(String itemNumber);

    ICPDBrowserOverlay selectItemByApprovalname(String name);

    ICPDBrowserOverlay selectItemByLicenseNumber(String licenseNumber);

    ICPDBrowserOverlay selectItemWithWithdrawnLicenseByInactiveDate(String inactiveDate);

    ICPDBrowserOverlay verifyCPDSearchPanelField();

    ICPDBrowserOverlay selectCountry(String countryName);
    ICPDBrowserOverlay clearCountry();
    ICPDBrowserOverlay executeBrowserSearch();

    ICPDBrowserOverlay selectItemOne();
    ICPDBrowserOverlay clickSelectBtn();
    IProductSectionOverlay clickCancelBtn();
    IProductFullViewEdit clickConfirmSelectionBtn();

    ICPDBrowserOverlay verifyCPDSearchPanelDefaultField();


    void verifyNameTypeCodeListValues();

    void verifyCountryRegionCodeListValues();

    ICPDBrowserOverlay clickContinueBtn();

    ICPDBrowserOverlay verifyCPDResultSection();

    ICPDBrowserOverlay pageButtonDisable(String count);

    ICPDBrowserOverlay pageButtonEnable(String count);

    ICPDBrowserOverlay clickOnPageButton(String count);

    ICPDBrowserOverlay verifyCPD_ResultCount();

    ICPDBrowserOverlay turnWithdrawnLicenseToggleOnOff();

    ICPDBrowserOverlay turnWithdrawnLicenseToggle(boolean isOn);

    ICPDBrowserOverlay verifyfooterTestWithdrawnLicense(String footerString);

    ICPDBrowserOverlay verifyColumnPresentOnSearchResultPage(String column);

    ICPDBrowserOverlay verifyColumnnotPresentOnSearchResultPage(String column);

    ICPDBrowserOverlay verifyColumnIsLocked(String column);

    ICPDBrowserOverlay verifyValueInWithdrawnLicenseColumn(String data);

    ICPDBrowserOverlay verifyTextUnderWithdrawnLicenseToggleTurnOff(String text);

    ICPDBrowserOverlay verifyTextUnderWithdrawnLicenseToggleTurnOn(String text);

    ICPDBrowserOverlay verifyNameOfWithdrawnLicenseColumn(String columnName);

    ICPDBrowserOverlay verifyLicenseProductTypeOptions(List<String> expectedOptions);

    ICPDBrowserOverlay selectLicenseProductTypes(List<String> licenseProductTypes);

    ICPDBrowserOverlay selectProductTypes(List<String> productTypes);

    ICPDBrowserOverlay verifyTheColumnsOfTheResultsTable(List<String> listOfExpectedColumns);

    ICPDBrowserOverlay verifySortOrderForResultColumns(List<String> listOfExpectedColumns);

    ICPDBrowserOverlay clickGearIcon();

    ICPDBrowserOverlay saveSettings();

    ICPDBrowserOverlay moveAllAvailableFieldsToSelectedOnSettingsPopUp();

    ICPDBrowserOverlay verifyConstituentValues(List<String> expectedConstituentValues);

    ICPDBrowserOverlay verifyFormulationValue(String formulation);

    ICPDBrowserOverlay verifyIngredientValue(String ingredient);

    ICPDBrowserOverlay verifyIngredientValueBelongsToIngredientsList(List<String> ingredients);

    ICPDBrowserOverlay verifyStrengthValue(String strength);

    ICPDBrowserOverlay verifyStrengthUnitValue(String strengthUnit);

    ICPDBrowserOverlay verifyCompanyProductCodeValue(String expectedValue);

    ICPDBrowserOverlay verifyNameValue(String expectedValue);

    ICPDBrowserOverlay verifyCountryValue(String expectedValue);

    ICPDBrowserOverlay verifyAllFields(CPDSearchFieldsForDto cpdSearchFieldsForDto);

    ICPDBrowserOverlay setName(String name);

    ICPDBrowserOverlay setFormulation(String formulation);

    ICPDBrowserOverlay setIngredient(String ingredient);

    ICPDBrowserOverlay selectIngredient(String ingredient);

    ICPDBrowserOverlay setStrength(String concentration);

    ICPDBrowserOverlay setStrengthUnit(String strengthUnit);

    ICPDBrowserOverlay setCompanyProductCode(String companyProductCode);

    ICPDBrowserOverlay verifyFormulationInSearchResults(String formulation);

    ICPDBrowserOverlay verifyIngredientsInSearchResults(String ingredient);

    ICPDBrowserOverlay verifyStrengthAndUnitInSearchResults(String strengthAndUnit);

    ICPDBrowserOverlay verifyAllStrengthAndUnitColumnCellsContainsValueInSearchResults(String strengthAndUnit);

    ICPDBrowserOverlay verifyAllApprovalNameColumnCellsContainsValueInSearchResults(String value);

    ICPDBrowserOverlay verifyAllCompanyProductCodeColumnCellsContainsValueInSearchResults(String value);

    ICPDBrowserOverlay verifyAllLicenseTypeColumnCellsContainsOneOfPossibleValuesInSearchResults(List<String> possibleValues);

    ICPDBrowserOverlay verifyAllIngredientsColumnCellsValueInSearchResults(String value);

    ICPDBrowserOverlay verifyAtLeastOneIngredientColumnCellValueInSearchResults(String value);

    ICPDBrowserOverlay verifySelectedProductType(String productType);

    ICPDBrowserOverlay moveSpecificAvailableFieldsToSelectedOnSettingsPopUp(String availableField);

    ICPDBrowserOverlay verifyNonCompanyProductInSearchResults(String productType);

    ICPDBrowserOverlay clickToEnableFullSearch();

    ICPDBrowserOverlay fillAllFields(CPDSearchFieldsForDto cpdSearchFieldsForDto);

    ICPDBrowserOverlay deSelectIngredient(String ingredient);

    ICPDBrowserOverlay setIngredient(List<String> ingredientList);

    ICPDBrowserOverlay verifyListOfIngredientsColumnCellsContainValueInSearchResults(List<String> ingredientList);
    ICPDBrowserOverlay verifyRecordsCountUnderResultSection(int expectedCount);
}
