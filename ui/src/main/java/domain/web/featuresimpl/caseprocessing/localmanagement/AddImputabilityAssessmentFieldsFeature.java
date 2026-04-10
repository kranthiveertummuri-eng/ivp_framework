package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.constans.UIStrings;
import data.dto.LocalImputabilityAssessmentFieldsBooleanDto;
import data.models.caseprocessing.LocalImputabilityAssessmentComponentModel;
import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class AddImputabilityAssessmentFieldsFeature implements Feature {

    private final LocalImputabilityAssessmentComponentModel localImputabilityAssessmentComponentModel;

    public AddImputabilityAssessmentFieldsFeature(LocalImputabilityAssessmentComponentModel localImputabilityAssessmentComponentModel) {
        this.localImputabilityAssessmentComponentModel = localImputabilityAssessmentComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickAddNewImputabilityAssessment()
                .AddAllMandatoryFields(localImputabilityAssessmentComponentModel)
                .clickSaveButton();
    }
}
