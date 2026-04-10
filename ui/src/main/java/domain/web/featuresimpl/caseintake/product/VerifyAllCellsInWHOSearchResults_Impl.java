package domain.web.featuresimpl.caseintake.product;

import data.dto.WHODDSearchFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyAllCellsInWHOSearchResults_Impl implements Feature {


    private final WHODDSearchFieldsDto whoddSearchFieldsDto;

    public VerifyAllCellsInWHOSearchResults_Impl(WHODDSearchFieldsDto whoddSearchFieldsDto) {
        this.whoddSearchFieldsDto = whoddSearchFieldsDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IWhoDrugBrowserOverlay whoDrugBrowserOverlay = UnifiedPageFactory.getWhoDrugBrowserOverlay();
        if (whoddSearchFieldsDto.getCountry() != null) {
            whoDrugBrowserOverlay.verifyAllCountryCellsAre(whoddSearchFieldsDto.getCountry());
        }
        if (whoddSearchFieldsDto.getIngredient() != null) {
            whoDrugBrowserOverlay.verifyAllIngredientCellsInSearchResultsAre(whoddSearchFieldsDto.getIngredient());
        }
        if (whoddSearchFieldsDto.getFormulation() != null) {
            whoDrugBrowserOverlay.verifyAllFormulationCellsInSearchResultsAre(whoddSearchFieldsDto.getFormulation());
        }
        if (whoddSearchFieldsDto.getStrengthAndUnit() != null) {
            whoDrugBrowserOverlay.verifyAllStrengthAndUnitCellsInSearchResultsAre(whoddSearchFieldsDto.getStrengthAndUnit());
        }
        if (whoddSearchFieldsDto.getMah() != null) {
            whoDrugBrowserOverlay.verifyAllMahCellsInSearchResultsAre(whoddSearchFieldsDto.getMah());
        }
        if (whoddSearchFieldsDto.getProductName() != null) {
            whoDrugBrowserOverlay.verifyAllProductNameCellsInSearchResultsContains(whoddSearchFieldsDto.getProductName());
        }
        if (whoddSearchFieldsDto.getIngredientsList() != null) {
            whoDrugBrowserOverlay.verifyListOfIngredientCellsInSearchResultsContains(whoddSearchFieldsDto.getIngredientsList());
        }
    }
}

