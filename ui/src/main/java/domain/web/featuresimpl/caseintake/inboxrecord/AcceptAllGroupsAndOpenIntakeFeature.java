package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.ItemStatus.ACCEPTED;
import static data.enums.caseintake.ItemStatus.NEW;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.SourceGroup.GROUP2;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class AcceptAllGroupsAndOpenIntakeFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;

    public AcceptAllGroupsAndOpenIntakeFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        if(page.getSourceGroupsComponent().isSourceGroupAccepted(GROUP1)){
            return;
        }
        page.getSourceGroupsComponent()
                .acceptAll();
        waitForSpinnerToDisappear();
        page.getSourceGroupsComponent()
                .verifyGroupColorGreen(GROUP1)
                .verifyGroupColorGreen(GROUP2);

        IRecordPageHeader<InboxItemRecordPage> pageHeader = page.recordPageHeader();
        pageHeader.verifyInboxStatus(ACCEPTED);

        page.getSourceGroupsComponent()
                .openIntakeItem()
                .verifyIntakePageDisplayed(true)
                .recordPageHeader()
                .verifyIntakeStatus(NEW);
    }
}
