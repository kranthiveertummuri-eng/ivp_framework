package domain.web.featuresimpl.caseintake.product.qainvestigations;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.QAInvestigationComponentModel;

import java.util.Objects;

public class EditQAInvestigationFeature implements Feature {

    private final QAInvestigationComponentModel qaInvestigationModel;

    public EditQAInvestigationFeature(QAInvestigationComponentModel qaInvestigationModel) {
        this.qaInvestigationModel = qaInvestigationModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        String qaInvestigationName = Objects.nonNull(qaInvestigationModel.getType()) ? qaInvestigationModel.getType() : "";
        UnifiedPageFactory.getProductFullView()
                .clickQAInvestigationEditIcon(qaInvestigationName)
                .fillQaInvestigationFields(qaInvestigationModel)
                .clickQAInvestigationSaveButton();
    }

}
