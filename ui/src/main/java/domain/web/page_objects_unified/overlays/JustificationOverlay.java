package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.SelenideElement;
import data.enums.caseintake.Button;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;

public class JustificationOverlay implements IJustificationOverlay {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parent);
    private final SelenideElement invalidJustification = parent.$x(".//div[contains(@class, 'slds-modal__content')]");


    @Override
    public IJustificationOverlay verifyInvalidJustificationText(String justificationReason) {
        TimeUtils.tryWaitUntil(() -> invalidJustification.getOwnText().equals(justificationReason), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(invalidJustification.getOwnText(), justificationReason);
        return UnifiedPageFactory.getJustificationOverlay();
    }

    @Override
    public ICaseDetails clickOnOKButton() {
        overlaysComponent.clickButton(Button.OK.getName());
        return UnifiedPageFactory.getCaseDetailsPage();
    }
}
