package domain.web.featuresimpl.chromium;

import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.List;

public class VerifyIfFieldsLabelsAreNotDisplayedFeature implements Feature {

    private final Section section;
    private final String recordName;
    private final List<String> fields;

    public VerifyIfFieldsLabelsAreNotDisplayedFeature(Section section, String recordName, List<String> fields) {
        this.section = section;
        this.recordName = recordName;
        this.fields = fields;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyIfFieldsLabelsAreNotDisplayed(section, recordName, fields);
    }
}