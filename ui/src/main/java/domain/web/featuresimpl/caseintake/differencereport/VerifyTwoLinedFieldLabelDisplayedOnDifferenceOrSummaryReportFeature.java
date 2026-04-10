package domain.web.featuresimpl.caseintake.differencereport;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyTwoLinedFieldLabelDisplayedOnDifferenceOrSummaryReportFeature implements Feature {

    private final String section;
    private final String recordName;
    private final String firstPartOfLabel;
    private final String secondPartOfLabel;

    public VerifyTwoLinedFieldLabelDisplayedOnDifferenceOrSummaryReportFeature(String section, String recordName, String firstPartOfLabel, String secondPartOfLabel) {
        this.section = section;
        this.recordName = recordName;
        this.firstPartOfLabel = firstPartOfLabel;
        this.secondPartOfLabel = secondPartOfLabel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseComparisonPage()
                .verifyTwoLinedFieldLabelDisplayedOnDifferenceOrSummaryReport(section, recordName, firstPartOfLabel, secondPartOfLabel);
    }
}