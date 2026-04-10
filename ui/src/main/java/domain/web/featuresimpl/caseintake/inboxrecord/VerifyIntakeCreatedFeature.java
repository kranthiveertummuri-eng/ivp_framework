package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;


public class VerifyIntakeCreatedFeature extends InboxRecordBaseFeature implements Feature {
    private final SourceGroup group;
    private final int expectedCount;

    public VerifyIntakeCreatedFeature(SourceGroup group, int expectedCount) {
        this.group = group;
        this.expectedCount = expectedCount;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedInboxItemRecord().getSourceGroupsComponent()
                .verifyGroupColorGreen(group)
                .verifyIntakeCount(expectedCount);
    }
}
