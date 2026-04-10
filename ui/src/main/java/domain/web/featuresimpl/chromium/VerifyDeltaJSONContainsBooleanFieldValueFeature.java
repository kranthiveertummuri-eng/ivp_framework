package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.restassured.response.Response;

public class VerifyDeltaJSONContainsBooleanFieldValueFeature implements Feature {

    private final Response deltaJSON;
    private final Boolean expectedValue;
    private final String fieldValueFromDeltaJSON;

    public VerifyDeltaJSONContainsBooleanFieldValueFeature(Response deltaJSON, Boolean expectedValue, String fieldValueFromDeltaJSON) {
        this.deltaJSON = deltaJSON;
        this.expectedValue = expectedValue;
        this.fieldValueFromDeltaJSON = fieldValueFromDeltaJSON;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
                .verifyDeltaJSONContainsBooleanValue(deltaJSON, expectedValue, fieldValueFromDeltaJSON);
    }
}