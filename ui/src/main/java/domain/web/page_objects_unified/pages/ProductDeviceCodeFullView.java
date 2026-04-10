package domain.web.page_objects_unified.pages;

import data.sobjectfields.ProductDeviceCodeFields;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.TimeUtils;

public class ProductDeviceCodeFullView implements IProductDeviceCodeFullView {
    FullViewComponent fullViewComponent = new FullViewComponent(ProductDeviceCodeFields.PRODUCT_DEVICE_CODES_SOBJECT_NAME);


    @Override
    public IProductDeviceCodeFullView verifyCodingValue(String codingValue) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(ProductDeviceCodeFields.CODE_VALUE.getLabel()).isEmpty(), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(fullViewComponent.getFieldText(ProductDeviceCodeFields.CODE_VALUE.getLabel()), codingValue);
        return UnifiedPageFactory.getProductDeviceCodeFullView();
    }


}
