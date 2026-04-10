package domain.web.featuresimpl.caseintake.product;

import data.dto.CPDSearchFieldsForDto;
import data.dto.WHODDSearchFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.WaitUtils;

public class DeSelectIngredientInCPDSearchFieldsAndClickSearch_Impl implements Feature {


    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;

    public DeSelectIngredientInCPDSearchFieldsAndClickSearch_Impl(CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
         WaitUtils.waitForSpinnerToDisappear();

        if (cpdSearchFieldsForDto.getIngredient() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .deSelectIngredient(cpdSearchFieldsForDto.getIngredient());
        }

        UnifiedPageFactory.getCPDBrowserOverlay()
                .executeBrowserSearch();
    }
}

