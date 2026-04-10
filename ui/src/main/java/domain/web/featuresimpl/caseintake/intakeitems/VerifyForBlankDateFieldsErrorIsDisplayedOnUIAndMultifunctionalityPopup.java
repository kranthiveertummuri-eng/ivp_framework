package domain.web.featuresimpl.caseintake.intakeitems;

import data.sobjectfields.CSRVersionFields;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyForBlankDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup implements Feature {
    private final String fieldName;
    private final String errorMsg;
    private final String errorPopUpMsg;

    public VerifyForBlankDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup(String fieldName, String errorMsg, String errorPopUpMsg) {
        this.fieldName = fieldName;
        this.errorMsg = errorMsg;
        this.errorPopUpMsg = errorPopUpMsg;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedIntakeManualCreationPage()
                .verifyInitialFollowUpBorderRed()
                .verifyFieldErrorMessage(fieldName, errorMsg)
                .openNoticeOverlay();

        if(fieldName.equals(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel())){
            CaseIntakePageFactory.getWrappedNoticeOverlay().verifyBlankCentralErrors().close();
        }
        if(fieldName.equals(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel())){
            CaseIntakePageFactory.getWrappedNoticeOverlay().verifyBlankLocalErrors().close();
        }
    }
}
