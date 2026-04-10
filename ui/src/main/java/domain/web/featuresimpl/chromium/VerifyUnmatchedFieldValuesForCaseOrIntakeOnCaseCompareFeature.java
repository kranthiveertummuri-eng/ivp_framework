package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature implements Feature {

    private final String sectionName;
    private final String recordName;
    private final String fieldLabel;
    private final String fieldText;
    private final int columnIndex;

    public VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(String sectionName, String recordName, String fieldLabel, String fieldText, int columnIndex) {
        this.sectionName = sectionName;
        this.recordName = recordName;
        this.fieldLabel = fieldLabel;
        this.fieldText = fieldText;
        this.columnIndex = columnIndex;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyThatFieldInSectionIsRedColoredAndContainsText(sectionName, recordName, fieldLabel, fieldText, columnIndex);
    }
}