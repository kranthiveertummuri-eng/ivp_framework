package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IPatientFullViewEdit;
import domain.web.page_objects_unified.pages.IReporterFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import helpers.DateHelper;
import utils.LocalizationUtils;
import utils.pdf.util.DataFormatUtil;

import java.time.LocalDateTime;

import static data.enums.caseintake.EventEncodingTerms.HEPATIC_NECROSIS;

public class ValidatePresenceOfNewFieldsUnderEventSection_Impl implements Feature {
    String futureDate = DateHelper.dateFormatDMY.format(LocalDateTime.now().plusDays(5)).replaceAll("-", "");
    String pastDate = DateHelper.dateFormatDMY.format(LocalDateTime.now().minusDays(5)).replaceAll("-", "");
    String incorrectDate = "TEST";

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReportedAndPressEnter(HEPATIC_NECROSIS)
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .verifyDateEventBecameSeriousFieldIsVisible()
                .verifyAESIEventIsVisible()
                .verifyAESIEventOverrideJustificationIsVisible()
                .setDateEventBecameSeriousFieldIsVisible(pastDate)
                .clickAESIEventCheckBox(true)
                .verifyAESIEventOverrideJustificationFieldStatus(false)
                .clickOnSaveButton()
                .clickOnEventInGrid(HEPATIC_NECROSIS)
                .clickOnEditButtonFullView();
        UnifiedPageFactory.getEventFullViewEdit()
                .verifyDateEventBecameSeriousFieldIsVisible()
                .verifyAESIEventIsVisible()
                .verifyAESIEventOverrideJustificationIsVisible()
                .clickAESIEventCheckBox(false)
                .verifyAESIEventOverrideJustificationFieldStatus(true)
                .setAESIEventOverrideJustificationFieldValue("Test")
                .verifyAESIEventOverrideJustificationFieldMaxLength("1000")
                .setDateEventBecameSeriousFieldIsVisible(futureDate)
                .verifyFutureDateFieldErrorMessage(UIStrings.DATE_EVENT_BECAME_SERIOUS, UIStrings.DATE_EVENT_BECAME_SERIOUS_CANNOT_BE_A_FUTURE_DATE_ERROR)
                .setDateEventBecameSeriousFieldIsVisible(incorrectDate)

                .verifyFutureDateFieldErrorMessage(UIStrings.DATE_EVENT_BECAME_SERIOUS, UIStrings.YOUR_ENTRY_DOES_NOT_MATCH_ALLOWED_FORMAT_DD_MMM_YYYY_00_00_AM_PM)
                .setDateEventBecameSeriousFieldIsVisible(pastDate)
                .clickOnSaveButton();

        UnifiedPageFactory.getEventFullView().verifyAESIEventOverrideJustificationFieldValue("Test");
    }
}
