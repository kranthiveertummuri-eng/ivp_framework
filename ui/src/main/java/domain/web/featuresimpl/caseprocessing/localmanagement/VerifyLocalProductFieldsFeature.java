package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.models.caseprocessing.LocalProductModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalProductFieldsFeature implements Feature {

    private final LocalProductModel localProductModel;
    private final String productNameAsReported;

    public VerifyLocalProductFieldsFeature(String productNameAsReported, LocalProductModel localProductModel) {
        this.productNameAsReported = productNameAsReported;
        this.localProductModel = localProductModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickLocalProductGridLink(productNameAsReported)
                .verifyAllFields(localProductModel);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();

    }
}
