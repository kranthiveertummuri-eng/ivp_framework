package domain.web.featuresimpl.utilitybar;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

public class VerifyUtilityBarPresentForSubmissionComponentImpl extends CaseItemRecordBasePage implements Feature {

    private final boolean isPresent;

    public VerifyUtilityBarPresentForSubmissionComponentImpl(boolean isPresent) {
        this.isPresent = isPresent;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getUtilityBarFooter()
                .verifySwitchBusinessUnitPresent(isPresent);
    }
}

