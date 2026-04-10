package domain.web.featuresimpl.caseprocessing.localmanagement;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Map;

public class VerifyLocalProductDeviceFieldsPresentFeature implements Feature {
    private final String productNameAsReported;
    private final String productName;
    private final Map<String, Boolean> shouldFieldsBePresent;

    public VerifyLocalProductDeviceFieldsPresentFeature(String productNameAsReported, String productName, Map<String, Boolean> shouldFieldsBePresent) {
        this.productNameAsReported = productNameAsReported;
        this.productName = productName;
        this.shouldFieldsBePresent = shouldFieldsBePresent;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickLocalProductGridLink(productNameAsReported)
                .clickOnDeviceInGrid(productName)
                .verifyIfFieldsArePresent(shouldFieldsBePresent);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI()
                .closeActiveSubtabForCI();
    }

}
