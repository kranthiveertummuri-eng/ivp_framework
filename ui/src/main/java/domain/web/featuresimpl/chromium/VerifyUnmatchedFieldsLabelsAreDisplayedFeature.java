package domain.web.featuresimpl.chromium;

import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.List;

public class VerifyUnmatchedFieldsLabelsAreDisplayedFeature implements Feature {

    private final Section section;
    private final String recordName;
    private final String subSection;
    private final List<String> fields;

    public VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section section, String recordName, String subSection, List<String> fields) {
        this.section = section;
        this.recordName = recordName;
        this.subSection = subSection;
        this.fields = fields;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyUnmatchedFieldsLabelsAreDisplayed(section, recordName, subSection, fields);
    }
}