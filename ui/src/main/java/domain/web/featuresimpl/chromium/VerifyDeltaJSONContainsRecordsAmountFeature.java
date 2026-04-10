package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.restassured.response.Response;

public class VerifyDeltaJSONContainsRecordsAmountFeature implements Feature {

    private final Response deltaJSON;
    private final int expectedValue;
    private final String fieldValueFromDeltaJSON;

    public VerifyDeltaJSONContainsRecordsAmountFeature(Response deltaJSON, int expectedValue, String fieldValueFromDeltaJSON) {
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
                .verifyDeltaJSONContainsRecordsAmount(deltaJSON, expectedValue, fieldValueFromDeltaJSON);
    }
}