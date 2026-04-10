package domain.web.featuresimpl.caseintake.product.dcb;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyInputFieldLabelsOnDcbOverlayFeature implements Feature {

    private final List<String> labels;
    private final Boolean shouldBeEnabled = true;

    public VerifyInputFieldLabelsOnDcbOverlayFeature(List<String> labels) {
        this.labels = labels;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        for (String label : labels) {
            UnifiedPageFactory.getProductDeviceCodeOverlay()
                    .verifyFieldIsPresent(label, shouldBeEnabled);
        }
    }
}

