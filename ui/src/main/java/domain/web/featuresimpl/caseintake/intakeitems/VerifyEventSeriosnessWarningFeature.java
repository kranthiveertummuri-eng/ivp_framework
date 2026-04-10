package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyEventSeriosnessWarningFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private ICaseEventOverlay event;
    private boolean isWarningDisplayed;

    public VerifyEventSeriosnessWarningFeature(InboxComponentModel model, boolean isWarningDisplayed) {
        this.model = model;
        this.isWarningDisplayed = isWarningDisplayed;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
            event = page.getCaseEventComponent().editRecord();
            event.isWarningMessageDisplayed(isWarningDisplayed)
                    .cancel();
            waitForHTML();
    }
}