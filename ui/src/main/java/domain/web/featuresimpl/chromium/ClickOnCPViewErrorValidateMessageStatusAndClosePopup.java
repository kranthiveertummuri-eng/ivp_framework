package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnCPViewErrorValidateMessageStatusAndClosePopup implements Feature {
    private final String caseErrorMessage;
    private final String caseErrorCode;
    private final String caseErrorId;


    public ClickOnCPViewErrorValidateMessageStatusAndClosePopup(String caseErrorMessage,String caseErrorCode,String caseErrorId) {
        this.caseErrorMessage = caseErrorMessage;
        this.caseErrorCode = caseErrorCode;
        this.caseErrorId = caseErrorId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCasePreocessingItemScreen().clickOnViewIntakeErrorButton()
                .verifyIntakeErrorMessage(caseErrorMessage, caseErrorCode, caseErrorId)
                .closeIntakeErrorMessage();
    }
}
