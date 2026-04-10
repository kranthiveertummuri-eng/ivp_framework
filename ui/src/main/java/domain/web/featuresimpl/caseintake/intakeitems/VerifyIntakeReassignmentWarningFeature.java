package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static org.apache.commons.lang3.StringUtils.EMPTY;

public class VerifyIntakeReassignmentWarningFeature extends IntakeRecordBaseFeature implements Feature {
    private final IChangeOwnerOverlay changeOwnerOverlay;
    private final InboxComponentModel model;
    private final String newOwner;
    private final String warning;
    private IIntakeItemRecordPage page;

    public VerifyIntakeReassignmentWarningFeature(InboxComponentModel model, String newOwner, String warning) {
        this.model = model;
        this.newOwner = newOwner;
        this.warning = warning;
        this.changeOwnerOverlay = CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .changeOwner()
                .verifySendNotificationChecked(true);
        if (!EMPTY.equals(newOwner)) {
            changeOwnerOverlay.selectOwner(newOwner);
        }
        changeOwnerOverlay.clickSave()
                .verifyWarningMessage(warning)
                .verifyChangeOwnerPopupDisplayed()
                .cancel();
    }
}
