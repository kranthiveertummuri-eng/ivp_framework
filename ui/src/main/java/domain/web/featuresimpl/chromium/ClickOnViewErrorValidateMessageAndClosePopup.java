package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnViewErrorValidateMessageAndClosePopup implements Feature {
    private final String intakeErrorMessage;

    public ClickOnViewErrorValidateMessageAndClosePopup(String intakeErrorMessage) {
        this.intakeErrorMessage = intakeErrorMessage;

    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage().clickOnViewIntakeErrorButton()
                .verifyIntakeErrorMessage(intakeErrorMessage)
                .closeIntakeErrorMessage();
    }
}
