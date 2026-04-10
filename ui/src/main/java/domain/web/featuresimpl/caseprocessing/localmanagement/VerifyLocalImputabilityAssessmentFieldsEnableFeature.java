package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.constans.UIStrings;
import data.dto.LocalImputabilityAssessmentFieldsBooleanDto;
import data.dto.LocalNarrativeAndCaseCommentsFieldsBooleanDto;
import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalImputabilityAssessmentFieldsEnableFeature implements Feature {

    private final LocalImputabilityAssessmentFieldsBooleanDto localImputabilityAssessmentFieldsBooleanDto;

    public VerifyLocalImputabilityAssessmentFieldsEnableFeature(LocalImputabilityAssessmentFieldsBooleanDto localImputabilityAssessmentFieldsBooleanDto) {
        this.localImputabilityAssessmentFieldsBooleanDto = localImputabilityAssessmentFieldsBooleanDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickOnEditImputabilityAssessmentGridLink(UIStrings.CLICK_TO_VIEW)
                .verifyIfFieldsAreEnabled(localImputabilityAssessmentFieldsBooleanDto)
                .clickCancelButton();
    }
}
