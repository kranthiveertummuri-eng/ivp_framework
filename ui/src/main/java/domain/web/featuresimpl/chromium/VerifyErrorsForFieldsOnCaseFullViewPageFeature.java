package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Map;

public class VerifyErrorsForFieldsOnCaseFullViewPageFeature implements Feature {


    private final Map<String, String> fieldLabelsAndExpectedWarnings;

    public VerifyErrorsForFieldsOnCaseFullViewPageFeature(Map<String, String> fieldLabelsAndExpectedWarnings) {
        this.fieldLabelsAndExpectedWarnings = fieldLabelsAndExpectedWarnings;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .verifyFieldsContainErrors(fieldLabelsAndExpectedWarnings);
    }

}
