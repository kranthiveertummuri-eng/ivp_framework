package domain.web.featuresimpl.caseintake.event;

import data.constans.UIErrors;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static utils.JavaScriptFunction.waitForHTML;
import static utils.TimeUtils.waitABit;

public class Verify_DME_Event_Functionality_Calculation_DME_Event_Override_Justification_Impl implements Feature {

    String text = "Test#123";
    String DMEEvent;
    String nonDMEEvent;

   public Verify_DME_Event_Functionality_Calculation_DME_Event_Override_Justification_Impl(String DMEEvent, String nonDMEEvent) {
        this.DMEEvent = DMEEvent;
        this.nonDMEEvent = nonDMEEvent;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnEventInGrid(DMEEvent)
                .verifyDMEEventCheckboxState(true)
                .clickOnEditButtonFullView()
                .clickDMEEventCheckBox(false)
                .verifyIfDmeOverrideJustificationFieldIsEnabled(true)
                .clickOnSaveButtonToVerifyWarningErrorMsg()
                .verifyFieldWarningMessage(UiSheetLabelsFromSnowflake_D_L.DME_OVERRIDE_JUSTIFICATION__EVENT__EVENT_INFORMATION.getLocalizedLabel(),
                        UIErrors.PLEASE_PROVIDE_THE_JUSTIFICATION)
                .setValueToDmeOverrideJustificationField(text)
                .clickOnSaveButton();
        waitForHTML(); waitABit();
        UnifiedPageFactory.getEventFullView()
                .verifyDMEEventCheckboxState(false)
                .verifyDmeOverrideJustification(text);

        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();


        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnEventInGrid(nonDMEEvent)
                .verifyDMEEventCheckboxState(false);

    }
}