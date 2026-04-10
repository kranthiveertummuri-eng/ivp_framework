package domain.web.featuresimpl.caseintake.product.dcb;

import data.dto.ProductDeviceCodeDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClickNewProductDeviceCodesAndOpenDcbBrowserFeature implements Feature {

    private final ProductDeviceCodeDto productDeviceCodeDto;

    public ClickNewProductDeviceCodesAndOpenDcbBrowserFeature(ProductDeviceCodeDto productDeviceCodeDto) {
        this.productDeviceCodeDto = productDeviceCodeDto;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView()
                .clickNewProductDeviceCodes()
                .selectInvestigatorType(productDeviceCodeDto.getInvestigatorType().getLabelLocalized())
                .setDeviceCodingField(productDeviceCodeDto.getDeviceCodingField().getLabelLocalized())
                .clickDeviceCodingBrowserIcon();

    }
}

