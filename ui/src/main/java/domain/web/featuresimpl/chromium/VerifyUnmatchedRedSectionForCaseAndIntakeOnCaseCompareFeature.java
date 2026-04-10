package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyUnmatchedRedSectionForCaseAndIntakeOnCaseCompareFeature implements Feature {

    private final String section;
    private final String recordName;

    public VerifyUnmatchedRedSectionForCaseAndIntakeOnCaseCompareFeature(String section, String recordName) {
        this.section = section;
        this.recordName = recordName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyThatSectionRecordIsRedColored(section, recordName);
    }
}