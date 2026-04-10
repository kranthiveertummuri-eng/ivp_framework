package domain.web.featuresimpl.caseintake.product.qainvestigations;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.QAInvestigationComponentModel;

public class CreateQAInvestigationFeature implements Feature {

    private final QAInvestigationComponentModel qaInvestigationModel;

    public CreateQAInvestigationFeature(QAInvestigationComponentModel qaInvestigationModel) {
        this.qaInvestigationModel = qaInvestigationModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView()
                .clickNewQAInvestigations()
                .fillQaInvestigationFields(qaInvestigationModel)
                .clickQAInvestigationSaveButton();
    }

}
