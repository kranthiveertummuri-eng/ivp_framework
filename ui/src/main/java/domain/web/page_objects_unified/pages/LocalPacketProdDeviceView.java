package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.JavaScriptFunction;

import java.util.Map;

public class LocalPacketProdDeviceView implements ILocalPacketProdDeviceView {

    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public ILocalPacketProdDeviceView verifyIfFieldsArePresent(Map<String, Boolean> fieldsShouldBePresent) {

        for (String fieldLabel: fieldsShouldBePresent.keySet()) {
            Assert.assertEquals(fullViewComponent.checkIfFieldExists(fieldLabel), fieldsShouldBePresent.get(fieldLabel), fieldLabel + " field state does not match expected");
        }
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketProdDeviceView();
    }

}
