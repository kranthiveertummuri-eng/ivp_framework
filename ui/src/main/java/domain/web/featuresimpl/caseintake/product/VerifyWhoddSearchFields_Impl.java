package domain.web.featuresimpl.caseintake.product;

import data.dto.CPDSearchFieldsForDto;
import data.dto.WHODDSearchFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyWhoddSearchFields_Impl implements Feature {

    private final WHODDSearchFieldsDto whoddSearchFieldsDto;

    public VerifyWhoddSearchFields_Impl(WHODDSearchFieldsDto whoddSearchFieldsDto) {
        this.whoddSearchFieldsDto = whoddSearchFieldsDto;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWhoDrugBrowserOverlay()
                .verifySearchFields(whoddSearchFieldsDto);
    }
}

