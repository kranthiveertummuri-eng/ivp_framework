package domain.web.featuresimpl.caseintake.product.dcb;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyDcbOverlayHeaderFeature implements Feature {

    private final String header;
    private final Boolean shouldBeEnabled = true;


    public VerifyDcbOverlayHeaderFeature(String header) {
        this.header = header;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductDeviceCodeOverlay()
                .verifyBrowserHeaderIsDisplayed(header, shouldBeEnabled);
    }
}

