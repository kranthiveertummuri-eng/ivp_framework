package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyNewGreenSectionForCaseOrIntakeOnCaseCompareFeature implements Feature {

    private final String section;
    private final String recordName;

    public VerifyNewGreenSectionForCaseOrIntakeOnCaseCompareFeature(String section, String recordName) {
        this.section = section;
        this.recordName = recordName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyThatSectionRecordIsGreenColored(section, recordName);
    }
}