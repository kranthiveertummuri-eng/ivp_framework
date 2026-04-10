package domain.web.featuresimpl.caseintake.event;

import com.github.javafaker.Faker;
import data.enums.caseintake.EventEncodingTerms;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_153971_VerifyDMEOverrideJustificationAndIarIrrFields_Impl implements Feature {

    private final String eventAsReported = EventEncodingTerms.HEPATIC_NECROSIS;
    private final String stringWithLength1000 = new Faker().lorem().fixedString(1000);

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReportedAndPressEnter(eventAsReported)
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .setValueToIarIrrCheckbox(true)
                .verifyIfDmeOverrideJustificationFieldIsVisible(true)
                .verifyIfIarIrrFieldIsVisible(true)
                .clickOnSaveButton()

                .clickOnEventInGrid(eventAsReported)
                .verifyIfDmeOverrideJustificationFieldIsVisible(true)
                .verifyIfIarIrrFieldIsVisible(true)
                .clickOnEditButtonFullView()
                .setValueToDMECheckbox(false)
                .verifyIfDmeOverrideJustificationFieldIsEnabled(true)
                .verifyDmeOverrideJustificationFieldMaxLength(String.valueOf(1000))
                .setValueToDmeOverrideJustificationField(stringWithLength1000)
                .setValueToIarIrrCheckbox(false)
                .clickOnSaveButton();

        UnifiedPageFactory.getEventFullView()
                .verifyDmeOverrideJustification(stringWithLength1000)
                .verifyIarIrrField(false);
    }
}