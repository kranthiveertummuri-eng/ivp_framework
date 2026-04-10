package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.sobjectfields.CSRVersionFields;

public class VerifyForFutureDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup implements Feature {
    private final String fieldName;
    private final String errorMsg;
    private final String errorPopUpMsg;

    public VerifyForFutureDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup(String fieldName, String errorMsg, String errorPopUpMsg) {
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
                .verifyFutureDateFieldErrorMessage(fieldName, errorMsg)
                .openNoticeOverlay();

        if(fieldName.equals(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel())){
            CaseIntakePageFactory.getWrappedNoticeOverlay().verifyCRDFutureError().close();
        }
        if(fieldName.equals(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel())){
            CaseIntakePageFactory.getWrappedNoticeOverlay().verifyLRDFutureError().close();
        }
    }
}
