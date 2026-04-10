package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.ItemStatus.ACCEPTED;
import static data.enums.caseintake.ItemStatus.NEW;
import static utils.JavaScriptFunction.waitForHTML;


public class VerifyAutoIntakeCreatedFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SourceGroup group;
    private IInboxItemRecordPage page;

    public VerifyAutoIntakeCreatedFeature(InboxComponentModel model, SourceGroup group) {
        this.model = model;
        this.group = group;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        page.getSourceGroupsComponent()
                .verifyGroupColorGreen(group);
        IRecordPageHeader<InboxItemRecordPage> pageHeader = page.recordPageHeader();
        pageHeader.verifyInboxStatus(ACCEPTED);

        page.getSourceGroupsComponent()
                .openIntakeItem()
                .verifyIntakePageDisplayed(true)
                .recordPageHeader()
                .verifyIntakeStatus(NEW);
    }
}
