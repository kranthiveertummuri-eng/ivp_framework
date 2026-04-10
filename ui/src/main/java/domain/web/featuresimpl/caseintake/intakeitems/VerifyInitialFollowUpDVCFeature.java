package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IInitialFollowUpOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyInitialFollowUpDVCFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final InitialFollowUpComponentModel initialModel;
    private IIntakeItemRecordPage page;
    private boolean isDisplayed;

    public VerifyInitialFollowUpDVCFeature(InboxComponentModel model, InitialFollowUpComponentModel initialModel, boolean isDisplayed) {
        this.model = model;
        this.initialModel = initialModel;
        this.isDisplayed = isDisplayed;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        IInitialFollowUpOverlay initialFollowUpOverlay =
                page.getInitialFollowUpComponent().editRow();
        waitForHTML();
        if (Objects.nonNull(initialModel.getLocalReceiptDate()))
            initialFollowUpOverlay.verifyWarningMessage("Local Receipt Date", initialModel.getLocalReceiptDate(), isDisplayed);
        if (Objects.nonNull(initialModel.getCentralReceiptDate()))
            initialFollowUpOverlay.verifyWarningMessage("Central Receipt Date", initialModel.getCentralReceiptDate(), isDisplayed);
        if (Objects.nonNull(initialModel.getManufacturerReceiptDate()))
            initialFollowUpOverlay.verifyWarningMessage("Manufacturer Receipt Date", initialModel.getManufacturerReceiptDate(), isDisplayed);
        initialFollowUpOverlay.cancel();
    }
}
