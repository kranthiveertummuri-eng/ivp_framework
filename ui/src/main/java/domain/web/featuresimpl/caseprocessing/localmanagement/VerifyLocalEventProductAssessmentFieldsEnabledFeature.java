package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.dto.LocalEventProductAssessmentsFieldsBooleanDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalEventProductAssessmentFieldsEnabledFeature implements Feature {

    private final String eventNameAsReported;
    private final LocalEventProductAssessmentsFieldsBooleanDto localEventProductAssessmentsFieldsBooleanDto;

    public VerifyLocalEventProductAssessmentFieldsEnabledFeature(String eventNameAsReported, LocalEventProductAssessmentsFieldsBooleanDto localEventProductAssessmentsFieldsBooleanDto) {
        this.eventNameAsReported = eventNameAsReported;
        this.localEventProductAssessmentsFieldsBooleanDto = localEventProductAssessmentsFieldsBooleanDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickEditOnLocalEventProductAssessmentsGridLink(eventNameAsReported)
                .verifyFieldsAreEnabled(localEventProductAssessmentsFieldsBooleanDto)
                .clickCancelButton();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .clickOkOnConfirmationPopUpIfPresent();

    }
}
