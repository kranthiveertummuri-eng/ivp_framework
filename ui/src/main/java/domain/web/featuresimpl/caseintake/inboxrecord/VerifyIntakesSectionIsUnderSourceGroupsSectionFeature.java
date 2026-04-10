package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.Point;

public class VerifyIntakesSectionIsUnderSourceGroupsSectionFeature extends InboxRecordBaseFeature implements Feature {

    private InboxComponentModel inboxItemModel;
    private IInboxItemRecordPage inboxItemRecordPage;


    public VerifyIntakesSectionIsUnderSourceGroupsSectionFeature(InboxComponentModel inboxItemModel) {
        this.inboxItemModel = inboxItemModel;
    }

    @Override
    public void init() {
        inboxItemRecordPage = openInboxItemRecordPage(ItemsCategory.GENERAL, inboxItemModel);
    }

    @Override
    public void execute() {
        Point sourceGroupPosition = inboxItemRecordPage.getSourceGroupsComponent().getComponentPosition();
        inboxItemRecordPage.getIntakeItemsComponent().verifyComponentIsBelowThePoint(sourceGroupPosition);
    }
}
