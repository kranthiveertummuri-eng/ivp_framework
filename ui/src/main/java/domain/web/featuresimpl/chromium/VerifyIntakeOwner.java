package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import utils.JavaScriptFunction;

import static domain.web.pageobjects.pages.CaseIntakePageFactory.getIntakeScreenPage;

public class VerifyIntakeOwner implements Feature {

    private final String owner;


    public VerifyIntakeOwner(String owner) {
        this.owner = owner;

    }
    @Override
    public void init() {
    }

    @Override
    public void execute() {
        JavaScriptFunction.waitForPageLoadNew();
        getIntakeScreenPage().verifyIntakeOwner(owner);
    }
}