package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class VerifyAcceptAllWarningFeature extends InboxRecordBaseFeature implements Feature {
    private final static String TOASTER_MESSAGE = "Group 2 will not be accepted, it doesn't contain any file";
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;

    public VerifyAcceptAllWarningFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent()
                .acceptAll();
        page.verifyToasterMessage(TOASTER_MESSAGE);
        waitForSpinnerToDisappear();
        page.getSourceGroupsComponent()
                .verifyGroupColorGreen(GROUP1)
                .verifyAcceptAllBtnEnabled(false);
    }
}
