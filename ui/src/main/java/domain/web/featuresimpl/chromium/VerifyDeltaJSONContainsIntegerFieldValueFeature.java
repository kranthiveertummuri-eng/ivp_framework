package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.restassured.response.Response;

public class VerifyDeltaJSONContainsIntegerFieldValueFeature implements Feature {

    private final Response deltaJSON;
    private final String expectedValue;
    private final String fieldValueFromDeltaJSON;

    public VerifyDeltaJSONContainsIntegerFieldValueFeature(Response deltaJSON, String expectedValue, String fieldValueFromDeltaJSON) {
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
                .verifyDeltaJsonForIntegerFields(deltaJSON, expectedValue, fieldValueFromDeltaJSON);
    }
}