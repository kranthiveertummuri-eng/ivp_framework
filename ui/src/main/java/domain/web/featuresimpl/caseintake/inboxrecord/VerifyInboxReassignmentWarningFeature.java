package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static org.apache.commons.lang3.StringUtils.EMPTY;

public class VerifyInboxReassignmentWarningFeature extends InboxRecordBaseFeature implements Feature {
    private final IChangeOwnerOverlay changeOwnerOverlay;
    private final InboxComponentModel model;
    private final String newOwner;
    private final String warning;
    private IInboxItemRecordPage page;

    public VerifyInboxReassignmentWarningFeature(InboxComponentModel model, String newOwner, String warning) {
        this.model = model;
        this.newOwner = newOwner;
        this.warning = warning;
        this.changeOwnerOverlay = CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader().changeOwner();
        if (!EMPTY.equals(newOwner)) {
            changeOwnerOverlay.selectOwner(newOwner);
        }
        changeOwnerOverlay.clickSave()
                .verifyWarningMessage(warning)
                .verifyChangeOwnerPopupDisplayed()
                .cancel();
    }
}
