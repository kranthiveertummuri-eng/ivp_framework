package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseReferenceTestOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReferenceComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class FillReferenceComponentFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private ReferenceComponentModel referenceModel;
    private IIntakeItemRecordPage page;
    private ICaseReferenceTestOverlay reference;


    public FillReferenceComponentFeature(InboxComponentModel model, ReferenceComponentModel referenceModel) {
        this.model = model;
        this.referenceModel = referenceModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        reference = page.getReferenceTestComponent().openCaseReferenceOverlay();
        reference.verifyPopUp(true);

        if (Objects.nonNull(referenceModel.getReferenceId()))
            reference.fillReferenceId(referenceModel.getReferenceId());
        if (Objects.nonNull(referenceModel.getNote()))
            reference.fillNote(referenceModel.getNote());
        if (Objects.nonNull(referenceModel.getInternalExternalId()))
            reference.selectValueFromDropdown(referenceModel.getInternalExternalId());
        if (Objects.nonNull(referenceModel.getType()))
            reference.fillType(referenceModel.getType());

        reference.save();
        waitForHTML();
    }
}