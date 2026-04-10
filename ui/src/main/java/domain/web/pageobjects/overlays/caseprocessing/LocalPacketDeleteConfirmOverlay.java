package domain.web.pageobjects.overlays.caseprocessing;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import domain.web.page_objects_unified.pages.ILocalPacketView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.testng.Assert;
import utils.TimeUtils;

public class LocalPacketDeleteConfirmOverlay implements ILocalPacketDeleteConfirmOverlay {

    private final SelenideElement parent = Selenide.$x(".//div[contains(@class, 'slds-modal__container')][.//h1//text()='" + UIStrings.PLEASE_CONFIRM + "']");
    private final SelenideElement confirmationText = parent.$x(".//lightning-confirm");
    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parent);

    @Override
    public ILocalPacketDeleteConfirmOverlay verifyConfirmationMessage(String expectedMessage) {
        TimeUtils.tryWaitUntil(() -> confirmationText.getText().isEmpty());
        Assert.assertEquals(confirmationText.getText(), expectedMessage, "Confirmation message does not match");
        return UnifiedPageFactory.getLocalPacketDeleteConfirmOverlay();
    }

    @Override
    public ILocalPacketView clickCancel() {
        overlaysComponent.clickButton(Button.CANCEL.getName());
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public ILocalPacketView clickOK() {
        overlaysComponent.clickButton(Button.OK.getName());
        return UnifiedPageFactory.getLocalPacketView();
    }

}

