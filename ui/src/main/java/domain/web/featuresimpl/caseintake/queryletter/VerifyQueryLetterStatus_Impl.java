package domain.web.featuresimpl.caseintake.queryletter;

import data.picklists.QueryLetterStatusSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyQueryLetterStatus_Impl implements Feature {
    private final QueryLetterStatusSnowflake queryLetterStatus;

    public VerifyQueryLetterStatus_Impl(QueryLetterStatusSnowflake queryLetterStatus) {
        this.queryLetterStatus = queryLetterStatus;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickFirstQueryLetterInSidePanel()
                .verifyStatus(queryLetterStatus.getLabelLocalized());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}
