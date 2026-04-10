package domain.web.featuresimpl.caseintake.differencereport;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature implements Feature {

    private final String section;
    private final String recordName;
    private final List<String> fields;

    public VerifyFieldLabelsDisplayedOnDifferenceOrSummaryReportFeature(String section, String recordName, List<String> fields) {
        this.section = section;
        this.recordName = recordName;
        this.fields = fields;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseComparisonPage()
                .verifyFieldLabelsDisplayedOnDifferenceOrSummaryReport(section, recordName, fields);
    }
}