package domain.web.featuresimpl.caseintake.event;

import data.constans.UIErrors;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static utils.JavaScriptFunction.waitForHTML;
import static utils.TimeUtils.waitABit;

public class Verify_AESI_Event_Functionality_Calculation_AESI_Event_Override_Justification_Impl implements Feature {

    String text = "Test#123";
    String AESIEvent;
    String nonAESIEvent;

   public Verify_AESI_Event_Functionality_Calculation_AESI_Event_Override_Justification_Impl(String AESIEvent, String nonAESIEvent) {
        this.AESIEvent = AESIEvent;
        this.nonAESIEvent = nonAESIEvent;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnEventInGrid(AESIEvent)
                .verifyAESIEventCheckboxState(true)
                .clickOnEditButtonFullView()
                .clickAESIEventCheckBox(false)
                .verifyAESIEventOverrideJustificationFieldStatus(true)
                .clickOnSaveButtonToVerifyWarningErrorMsg()
                .verifyFieldWarningMessage(UiSheetLabelsFromSnowflake_A_C.AESI_EVENT_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel(),
                        UIErrors.PLEASE_PROVIDE_THE_JUSTIFICATION)
                .setAESIEventOverrideJustificationFieldValue(text)
                .clickOnSaveButton();
        waitForHTML(); waitABit();
        UnifiedPageFactory.getEventFullView()
                .verifyAESIEventCheckboxState(false)
                .verifyAESIEventOverrideJustificationFieldValue(text);

        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();


        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnEventInGrid(nonAESIEvent)
                .verifyAESIEventCheckboxState(false);

    }
}