package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnInProgressStatusAndVerifyDisplayedMessageAndClosePopupFeature implements Feature {

    private final String caseNumber;
    private final String message;

    public ClickOnInProgressStatusAndVerifyDisplayedMessageAndClosePopupFeature(String caseNumber, String message) {
        this.caseNumber = caseNumber;
        this.message = message;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .clickOnInProgressStatusAndVerifyDisplayedMessage(caseNumber, message)
                .closePopup();
    }
}