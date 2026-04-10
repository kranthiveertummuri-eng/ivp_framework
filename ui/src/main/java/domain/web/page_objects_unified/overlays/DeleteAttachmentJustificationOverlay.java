package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import data.picklists.DeleteJustificationSnowflake;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;

public class DeleteAttachmentJustificationOverlay implements IDeleteAttachmentJustificationOverlay {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parent);
    private final ElementsCollection deleteReasons = parent.$$x(".//span[text()='" + LocalizationUtils.translate(UIStrings.JUSTIFICATION) + "']//ancestor::div//select//option");
    private final SelenideElement otherJustification= parent.$x(".//div/label[text()='" + LocalizationUtils.translate(UIStrings.OTHER_JUSTIFICATION) + "']//following-sibling::div//input");

    @Override
    public IDeleteAttachmentJustificationOverlay selectJustification(String justification) {
        overlaysComponent.setValueToSelectField(UIStrings.JUSTIFICATION, justification);
        return UnifiedPageFactory.getDeleteAttachmentJustificationOverlay();
    }
    @Override
    public IDeleteAttachmentJustificationOverlay fillDeleteOtherComment(String justification) {
        otherJustification.shouldBe(visible, TimeUtils.TIMEOUT_XL).sendKeys(justification);
        return UnifiedPageFactory.getDeleteAttachmentJustificationOverlay();
    }
    @Override
    public ICaseDetails clickSave() {
        overlaysComponent.clickButton(Button.SAVE.getName());
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails clickCancel() {
        overlaysComponent.clickButton(Button.CANCEL.getName());
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public IDeleteAttachmentJustificationOverlay verifyInvalidReasons(List<DeleteJustificationSnowflake> deleteReasonList) {
        deleteReasonList.forEach(reason -> deleteReasons.findBy(exactText(reason.getLabelLocalized())).shouldBe(visible));
        SeleniumUtils.createScreenshot("Verify Delete Reasons ");
        return UnifiedPageFactory.getDeleteAttachmentJustificationOverlay();
    }

}
