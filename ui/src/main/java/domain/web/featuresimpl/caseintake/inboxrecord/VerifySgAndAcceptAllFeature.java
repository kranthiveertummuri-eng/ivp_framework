package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifySgAndAcceptAllFeature extends InboxRecordBaseFeature implements Feature {
    boolean isSGAvailable;
    boolean isAcceptAllAvailable;

    public VerifySgAndAcceptAllFeature(boolean isSGAvailable, boolean isAcceptAllAvailable) {
        this.isSGAvailable = isSGAvailable;
        this.isAcceptAllAvailable = isAcceptAllAvailable;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedInboxItemRecord()
                .getSourceGroupsComponent()
                .verifySourceGroupsComponentPresent(isSGAvailable)
                .verifyAcceptAllBtnEnabled(isAcceptAllAvailable);
    }
}
