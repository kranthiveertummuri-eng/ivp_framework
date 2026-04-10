package domain.web.featuresimpl.caseintake.inboxitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.JavaScriptFunction;

public class VerifyChangeOwnerErrorMessageAndCloseFeature implements Feature {


    private final String expectedMessage;

    public VerifyChangeOwnerErrorMessageAndCloseFeature(String expectedMessage) {
        this.expectedMessage = expectedMessage;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedChangeOwnerOverlay()
                .verifyDVRErrorMessage(expectedMessage)
                .close();
        JavaScriptFunction.waitForHTML();
    }
}