package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.restassured.response.Response;

public class VerifyDeltaJSONNotContainsFieldFeature implements Feature {

    private final Response deltaJSON;
    private final String fieldName;

    public VerifyDeltaJSONNotContainsFieldFeature(Response deltaJSON, String fieldName) {
        this.deltaJSON = deltaJSON;
        this.fieldName = fieldName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
                .verifyDeltaJSONDoesNotContainsKey(deltaJSON, fieldName);
    }
}