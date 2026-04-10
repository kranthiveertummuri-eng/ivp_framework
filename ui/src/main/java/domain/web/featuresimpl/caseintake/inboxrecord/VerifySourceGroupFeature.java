package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.ISourceGroupsComponent;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;

import java.util.Objects;

public class VerifySourceGroupFeature extends InboxRecordBaseFeature implements Feature {

    private InboxComponentModel inboxItemModel;
    private SourceGroup sourceGroup;
    private boolean isAccepted;
    private ISourceGroupsComponent<InboxItemRecordPage> sourceGroupsComponent;

    public VerifySourceGroupFeature(InboxComponentModel inboxItemModel, SourceGroup sourceGroup, boolean isAccepted) {
        this.inboxItemModel = inboxItemModel;
        this.sourceGroup = sourceGroup;
        this.isAccepted = isAccepted;
    }

    public VerifySourceGroupFeature(SourceGroup sourceGroup, boolean isAccepted) {
        this.sourceGroup = sourceGroup;
        this.isAccepted = isAccepted;
    }

    @Override
    public void init() {
        if (Objects.nonNull(inboxItemModel)) {
            openInboxItemRecordPage(ItemsCategory.GENERAL, inboxItemModel);
        }
        sourceGroupsComponent = UnifiedPageFactory.getWrappedInboxItemRecord().getSourceGroupsComponent();
    }

    @Override
    public void execute() {
        if (isAccepted) {
            sourceGroupsComponent.verifyGroupColorGreen(sourceGroup);
        }
    }
}
