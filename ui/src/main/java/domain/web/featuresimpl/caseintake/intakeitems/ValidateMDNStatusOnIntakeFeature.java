package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.MDNStatusSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ValidateMDNStatusOnIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    MDNStatusSnowflake mdnStatus;

    public ValidateMDNStatusOnIntakeFeature(MDNStatusSnowflake mdnStatus) {
        this.mdnStatus = mdnStatus;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedIntakeItemRecord().recordPageHeader().verifyMDNStatus(mdnStatus.getLabelLocalized());
    }
}