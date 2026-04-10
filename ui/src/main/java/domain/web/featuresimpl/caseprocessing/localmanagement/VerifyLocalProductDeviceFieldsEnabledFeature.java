package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.dto.LocalProductDeviceBooleanDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalProductDeviceFieldsEnabledFeature implements Feature {
    private final String productNameAsReported;
    private final String productName;
    private final LocalProductDeviceBooleanDto localProductDeviceBooleanDto;

    public VerifyLocalProductDeviceFieldsEnabledFeature(String productNameAsReported, String productName, LocalProductDeviceBooleanDto localProductDeviceBooleanDto) {
        this.productNameAsReported = productNameAsReported;
        this.productName = productName;
        this.localProductDeviceBooleanDto = localProductDeviceBooleanDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickLocalProductGridLink(productNameAsReported)
                .clickOnDeviceEditInGrid(productName)
                .verifyIfFieldsAreEnabled(localProductDeviceBooleanDto)
                .clickCancelButton();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }

}
