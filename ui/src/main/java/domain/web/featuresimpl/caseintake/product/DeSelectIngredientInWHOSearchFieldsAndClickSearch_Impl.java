package domain.web.featuresimpl.caseintake.product;

import data.dto.WHODDSearchFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.WaitUtils;

public class DeSelectIngredientInWHOSearchFieldsAndClickSearch_Impl implements Feature {


    private final WHODDSearchFieldsDto whoddSearchFieldsDto;

    public DeSelectIngredientInWHOSearchFieldsAndClickSearch_Impl(WHODDSearchFieldsDto whoddSearchFieldsDto) {
        this.whoddSearchFieldsDto = whoddSearchFieldsDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IWhoDrugBrowserOverlay whoDrugBrowserOverlay = UnifiedPageFactory.getWhoDrugBrowserOverlay();
        WaitUtils.waitForSpinnerToDisappear();

        if (whoddSearchFieldsDto.getIngredient() != null) {
            whoDrugBrowserOverlay.deSelectIngredient(whoddSearchFieldsDto.getIngredient());
        }

        whoDrugBrowserOverlay.executeSearch();
    }
}

