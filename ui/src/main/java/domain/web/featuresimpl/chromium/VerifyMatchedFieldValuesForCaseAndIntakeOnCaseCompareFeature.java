package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature implements Feature {

    private final String section;
    private final String recordName;
    private final String fieldLabel;
    private final String caseValue;
    private final String intakeValue;

    public VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(String section, String recordName, String fieldLabel, String caseValue, String intakeValue) {
        this.section = section;
        this.recordName = recordName;
        this.fieldLabel = fieldLabel;
        this.caseValue = caseValue;
        this.intakeValue = intakeValue;
    }

    public VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(String section, String recordName, String fieldLabel, String fieldValue) {
        this(section, recordName, fieldLabel, fieldValue, fieldValue);
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyThatFieldInSectionIsGreyColoredAndContainsText(section, recordName, fieldLabel, caseValue, 1)
                .verifyThatFieldInSectionIsGreyColoredAndContainsText(section, recordName, fieldLabel, intakeValue, 2);
    }
}