package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.sobjectfields.ProductDeviceCodeFields;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.page_objects_unified.overlays.IProductDeviceCodeOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selenide.$;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;

public class ProductDeviceCodesFullViewEdit implements IProductDeviceCodesFullViewEdit {
    private final SelenideElement parentElement = ACTIVE_WINDOW_PARENT;
    private final FullViewEditComponent formUtils = new FullViewEditComponent(ProductDeviceCodeFields.PRODUCT_DEVICE_CODES_SOBJECT_NAME);
    private final SelenideElement deviceCodingBrowserIcon = parentElement.$x(".//div[contains(@class, '" + UIStrings.DEVICE + "')]//button");

    @Override
    public IProductDeviceCodesFullViewEdit selectInvestigatorType(String investigatorType) {
        formUtils.setValueToComboBoxField(UiSheetLabelsFromSnowflake_D_L.INVESTIGATOR_TYPE__DEVICE__PRODUCT_DEVICE_CODES.getLocalizedLabel(), investigatorType);
        return UnifiedPageFactory.getProductDeviceCodesFullViewEdit();
    }

    @Override
    public IProductDeviceCodesFullViewEdit setDeviceCodingField(String deviceCodingField) {
        formUtils.setValueToComboBoxField(UiSheetLabelsFromSnowflake_D_L.DEVICE_CODING_FIELD__DEVICE__PRODUCT_DEVICE_CODES.getLocalizedLabel(), deviceCodingField);
        return UnifiedPageFactory.getProductDeviceCodesFullViewEdit();
    }

    @Override
    public IProductDeviceCodeOverlay clickDeviceCodingBrowserIcon() {
        deviceCodingBrowserIcon.shouldBe(enabled, TimeUtils.TIMEOUT_XXL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay verifyTermPath(String expectedTermPath) {
        Assert.assertEquals(formUtils.getFieldInputText(ProductDeviceCodeFields.TERM_PATH.getLabel()), expectedTermPath);
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

}
