package domain.web.featuresimpl.caseintake.eventproductassessments;

import data.dto.EventProductAssessmentsGridDto;
import data.dto.ProductsGridDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

// Note: works for grid with one record
public class VerifyEventProductAssessmentInEPAGrid_Impl implements Feature {

    private final EventProductAssessmentsGridDto eventProductAssessmentsGridDto;

    public VerifyEventProductAssessmentInEPAGrid_Impl(EventProductAssessmentsGridDto eventProductAssessmentsGridDto) {
        this.eventProductAssessmentsGridDto = eventProductAssessmentsGridDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ICaseDetails caseDetailsPage = UnifiedPageFactory.getCaseDetailsPage();
        if (eventProductAssessmentsGridDto.getEvent() != null) {
            caseDetailsPage.verifyEventProductAssessmentGridContainsItem(eventProductAssessmentsGridDto.getEvent());
        }
        if (eventProductAssessmentsGridDto.getProductName() != null) {
            caseDetailsPage.verifyEventProductAssessmentGridContainsItem(eventProductAssessmentsGridDto.getProductName());
        }
    }

}
