package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static domain.web.pageobjects.pages.CaseIntakePageFactory.getIntakeScreenPage;

public class VerifyCountForItemsForSection implements Feature {

    private final String labelName;
    private final Integer expectedItemsSize;

    public VerifyCountForItemsForSection(String labelName, int expectedItemsSize) {
        this.labelName = labelName;
        this.expectedItemsSize = expectedItemsSize;

    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
                .verifyCountForItemsForSection(labelName, expectedItemsSize);
    }
}
