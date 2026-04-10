package domain.web.pageobjects.overlays.caseprocessing;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.testng.Assert;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$$;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class LocalPacketDeleteOverlay implements ILocalPacketDeleteOverlay {

    private final SelenideElement parent = Selenide.$x(".//div[contains(@class, 'windowViewMode-maximized')]//div[contains(@class, 'slds-modal__container')][.//header//text()='" + UIStrings.LOCAL_PACKET_DELETE + "']");

    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parent);

    @Override
    public ILocalPacketDeleteOverlay verifyDeleteJustification(String expectedDeleteJustification) {
        TimeUtils.tryWaitUntil(()->overlaysComponent.getComboboxFieldValue(UiSheetLabelsFromSnowflake_D_L.DELETE_JUSTIFICATION__LOCAL_PACKAGE_DELETE__NA.getLocalizedLabel()).equals(expectedDeleteJustification));
        Assert.assertEquals(overlaysComponent.getComboboxFieldValue(UiSheetLabelsFromSnowflake_D_L.DELETE_JUSTIFICATION__LOCAL_PACKAGE_DELETE__NA.getLocalizedLabel()), expectedDeleteJustification, "Delete Justification value does not match");
        return UnifiedPageFactory.getLocalPacketDeleteOverlay();
    }
    @Override
    public ILocalPacketDeleteOverlay setDeleteJustification(String deleteJustification) {
        overlaysComponent.selectComboboxField(UiSheetLabelsFromSnowflake_D_L.DELETE_JUSTIFICATION__LOCAL_PACKAGE_DELETE__NA.getLocalizedLabel(), deleteJustification);
        return UnifiedPageFactory.getLocalPacketDeleteOverlay();
    }
    @Override
    public ILocalPacketDeleteOverlay setDeleteJustificationOther(String deleteJustificationOther) {
        overlaysComponent.setValueToInputField(UiSheetLabelsFromSnowflake_D_L.DELETE_JUSTIFICATION_OTHER__LOCAL_PACKAGE_DELETE__NA.getLocalizedLabel(), deleteJustificationOther);
        return UnifiedPageFactory.getLocalPacketDeleteOverlay();
    }
    @Override
    public ILocalPacketDeleteConfirmOverlay clickDelete() {
        overlaysComponent.clickButton(Button.DELETE.getName());
        return UnifiedPageFactory.getLocalPacketDeleteConfirmOverlay();
    }


}

