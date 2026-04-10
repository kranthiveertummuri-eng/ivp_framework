package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyInboxStatus implements Feature {

    private final String status;


    public VerifyInboxStatus(String status) {
        this.status = status;

    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedInboxItemRecord().recordPageHeader().verifyInboxRecordStatus(status);
    }
}
