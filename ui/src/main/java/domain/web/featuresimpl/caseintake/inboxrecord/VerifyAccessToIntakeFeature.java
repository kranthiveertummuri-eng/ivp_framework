package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyAccessToIntakeFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private boolean isExist;

    public VerifyAccessToIntakeFeature(InboxComponentModel model, boolean isExist) {
        this.model = model;
        this.isExist = isExist;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent()
                .openIntakeItem()
                .verifyAccessToIntakePage(isExist);
    }
}
