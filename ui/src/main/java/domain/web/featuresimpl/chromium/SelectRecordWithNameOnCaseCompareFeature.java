package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class SelectRecordWithNameOnCaseCompareFeature implements Feature {

    private final String recordName;

    public SelectRecordWithNameOnCaseCompareFeature(String recordName) {
        this.recordName = recordName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .clickOnRecordWithName(recordName);
    }
}