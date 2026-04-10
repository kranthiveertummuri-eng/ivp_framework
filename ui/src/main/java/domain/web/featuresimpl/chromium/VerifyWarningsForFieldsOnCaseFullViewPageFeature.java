package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Map;

public class VerifyWarningsForFieldsOnCaseFullViewPageFeature implements Feature {
    private final Map<String, String> fieldLabelsAndExpectedWarnings;

    public VerifyWarningsForFieldsOnCaseFullViewPageFeature(Map<String, String> fieldLabelsAndExpectedWarnings) {
        this.fieldLabelsAndExpectedWarnings = fieldLabelsAndExpectedWarnings;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .verifyFieldsContainWarnings(fieldLabelsAndExpectedWarnings);
    }

}
