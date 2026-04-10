package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay.CaseEventOverlayFields.NOT_SERIOUS;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyNonSeriousCheckboxFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private boolean isDisplayed;
    private IIntakeItemRecordPage page;
    private ICaseEventOverlay caseEventOverlay;

    public VerifyNonSeriousCheckboxFeature(InboxComponentModel model, boolean isDisplayed) {
        this.model = model;
        this.isDisplayed = isDisplayed;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        page.getCaseOverviewComponent()
                .edit()
                .isCheckboxExist(NOT_SERIOUS, isDisplayed)
                .cancel();
    }
}
