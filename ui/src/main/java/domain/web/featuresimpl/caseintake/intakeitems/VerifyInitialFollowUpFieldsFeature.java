package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IInitialFollowUpOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;

import java.util.Objects;

public class VerifyInitialFollowUpFieldsFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final InitialFollowUpComponentModel initialFollowUpModel;
    private IIntakeItemRecordPage page;

    public VerifyInitialFollowUpFieldsFeature(InboxComponentModel model, InitialFollowUpComponentModel initialFollowUpModel) {
        this.model = model;
        this.initialFollowUpModel = initialFollowUpModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IInitialFollowUpOverlay initialFollowUpOverlay = page.getInitialFollowUpComponent().editRow();
        if (Objects.nonNull(initialFollowUpModel.getLocalReceiptDate()))
            initialFollowUpOverlay.verifyLRDisEqualTo(initialFollowUpModel);
        if (Objects.nonNull(initialFollowUpModel.getCentralReceiptDate()))
            initialFollowUpOverlay.verifyCRDisEqualTo(initialFollowUpModel);
        if (Objects.nonNull(initialFollowUpModel.getManufacturerReceiptDate())) {
            initialFollowUpOverlay.verifyMRDisEqualTo(initialFollowUpModel);
        }
        initialFollowUpOverlay.cancel();
    }
}