package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.ItemStatus.ACCEPTED;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class AcceptAllGroupsFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private ItemStatus itemStatus;

    public AcceptAllGroupsFeature(InboxComponentModel model) {
        this.model = model;
        this.itemStatus=ACCEPTED;
    }
    public AcceptAllGroupsFeature(InboxComponentModel model, ItemStatus itemStatus) {
        this.model = model;
        this.itemStatus=itemStatus;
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
        waitForSpinnerToDisappear(300000);
        waitForHTML();
        page.recordPageHeader().verifyInboxStatus(itemStatus);
    }
}
