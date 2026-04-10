package domain.web.featuresimpl.caseintake.eventproductassessments;

import data.dto.EventProductAssessmentsGridDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

// Note: works for grid with one record
public class VerifyThatEventProductAssessmentHasListedness_Impl implements Feature {

    private final String event;

    public VerifyThatEventProductAssessmentHasListedness_Impl(String event) {
        this.event = event;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnEventProductAssessmentInGrid(event)
                .verifyThatListednessAssessmentIsNotEmpty();
    }

}
