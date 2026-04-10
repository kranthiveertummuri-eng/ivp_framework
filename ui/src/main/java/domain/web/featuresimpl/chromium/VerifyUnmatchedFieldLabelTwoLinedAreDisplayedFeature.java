package domain.web.featuresimpl.chromium;

import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyUnmatchedFieldLabelTwoLinedAreDisplayedFeature implements Feature {

    private final Section section;
    private final String recordName;
    private final String subSection;
    private final String labelPartOne;
    private final String labelPartTwo;

    public VerifyUnmatchedFieldLabelTwoLinedAreDisplayedFeature(Section section, String recordName, String subSection, String labelPartOne, String labelPartTwo) {
        this.section = section;
        this.recordName = recordName;
        this.subSection = subSection;
        this.labelPartOne = labelPartOne;
        this.labelPartTwo = labelPartTwo;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyUnmatchedFieldLabelTwoLinedAreDisplayed(section, recordName, subSection, labelPartOne, labelPartTwo);
    }
}