package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseReferenceTestOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyIntakeReferenceComponentToolTipFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private ICaseReferenceTestOverlay reference;


    public VerifyIntakeReferenceComponentToolTipFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        reference = page.getReferenceTestComponent().clickNewButton();
        waitForHTML();
        reference.verifyPopUp(true);
        reference.verifyReferenceIDToolTip().verifyNotesToolTip();
        reference.cancel();
        waitForHTML();
        page.getReferenceTestComponent().clickEditButton();
        reference.verifyPopUp(true);
        reference.verifyReferenceIDToolTip().verifyNotesToolTip();
        reference.cancel();

    }
}