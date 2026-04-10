package domain.web.featuresimpl.caseintake.product;

import data.dto.WHODDSearchFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyAllCellsContainsInWHOSearchResults_Impl implements Feature {


    private final WHODDSearchFieldsDto whoddSearchFieldsDto;

    public VerifyAllCellsContainsInWHOSearchResults_Impl(WHODDSearchFieldsDto whoddSearchFieldsDto) {
        this.whoddSearchFieldsDto = whoddSearchFieldsDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IWhoDrugBrowserOverlay whoDrugBrowserOverlay = UnifiedPageFactory.getWhoDrugBrowserOverlay();
        if (whoddSearchFieldsDto.getIngredient() != null) {
            whoDrugBrowserOverlay.verifyAllIngredientCellsInSearchResultsContains(whoddSearchFieldsDto.getIngredient());
        }
        if (whoddSearchFieldsDto.getFormulation() != null) {
            whoDrugBrowserOverlay.verifyAllFormulationCellsInSearchResultsContains(whoddSearchFieldsDto.getFormulation());
        }
        if (whoddSearchFieldsDto.getStrengthAndUnit() != null) {
            whoDrugBrowserOverlay.verifyAllStrengthAndUnitCellsInSearchResultsContains(whoddSearchFieldsDto.getStrengthAndUnit());
        }
    }

}

