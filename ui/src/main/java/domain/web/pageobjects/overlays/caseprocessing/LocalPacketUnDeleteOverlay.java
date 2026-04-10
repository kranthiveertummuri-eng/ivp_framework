package domain.web.pageobjects.overlays.caseprocessing;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.testng.Assert;
import utils.TimeUtils;

public class LocalPacketUnDeleteOverlay implements ILocalPacketUnDeleteOverlay {

    private final SelenideElement parent = Selenide.$x(".//div[contains(@class, 'windowViewMode-maximized')]//div[contains(@class, 'slds-modal__container')][.//header//text()='" + UIStrings.LOCAL_PACKET_UNDELETE + "']");

    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parent);

    @Override
    public ILocalPacketUnDeleteOverlay verifyUnDeleteJustification(String expectedUnDeleteJustification) {
        TimeUtils.tryWaitUntil(()->overlaysComponent.getComboboxFieldValue(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_JUSTIFICATION__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel()).equals(expectedUnDeleteJustification));
        Assert.assertEquals(overlaysComponent.getComboboxFieldValue(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_JUSTIFICATION__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel()), expectedUnDeleteJustification, "UnDelete Justification value does not match");
        return UnifiedPageFactory.getLocalPacketUnDeleteOverlay();
    }
    @Override
    public ILocalPacketUnDeleteOverlay setUnDeleteJustification(String unDeleteJustification) {
        overlaysComponent.selectComboboxField(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_JUSTIFICATION__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel(), unDeleteJustification);
        return UnifiedPageFactory.getLocalPacketUnDeleteOverlay();
    }
    @Override
    public ILocalPacketUnDeleteOverlay setUnDeleteJustificationOther(String unDeleteJustificationOther) {
        overlaysComponent.setValueToInputField(UiSheetLabelsFromSnowflake_M_Z.UNDELETE_JUSTIFICATION_OTHER__LOCAL_PACKAGE_UNDELETE__NA.getLocalizedLabel(), unDeleteJustificationOther);
        return UnifiedPageFactory.getLocalPacketUnDeleteOverlay();
    }

    @Override
    public ILocalPacketUnDeleteOverlay clickUnDelete() {
        overlaysComponent.clickButton(Button.UNDELETE.getName());
        return UnifiedPageFactory.getLocalPacketUnDeleteOverlay();
    }


}

