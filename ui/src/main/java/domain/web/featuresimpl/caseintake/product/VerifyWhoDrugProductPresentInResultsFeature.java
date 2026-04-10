package domain.web.featuresimpl.caseintake.product;

import data.dto.WHODDSearchFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyWhoDrugProductPresentInResultsFeature implements Feature {

    private final WHODDSearchFieldsDto whoddSearchFieldsDto;

    public VerifyWhoDrugProductPresentInResultsFeature(WHODDSearchFieldsDto whoddSearchFieldsDto) {
        this.whoddSearchFieldsDto = whoddSearchFieldsDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IWhoDrugBrowserOverlay whoDrugBrowserOverlay = UnifiedPageFactory.getWhoDrugBrowserOverlay();
        if (Objects.nonNull(whoddSearchFieldsDto.getMedicalProductId())) {
            whoDrugBrowserOverlay.verifyItemWithProductIdPresentInResult(whoddSearchFieldsDto.getMedicalProductId());
        }
    }
}
