package domain.web.featuresimpl.caseintake.event;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.JavaScriptFunction;

public class EncodeEventAndSaveFeature implements Feature {

    private final String eventAsReported;

    public EncodeEventAndSaveFeature(String eventAsReported) {
        this.eventAsReported = eventAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReportedAndPressEnter(eventAsReported)
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .clickOnSaveButton();

    }
}
