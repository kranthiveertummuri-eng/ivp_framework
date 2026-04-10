package domain.web.featuresimpl.caseintake.product.qainvestigations;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IQAInvestigationFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.QAInvestigationComponentModel;

import java.util.Objects;

public class VerifyQAInvestigationOnQAInvestigationDetailsPageFeature implements Feature {

    private final QAInvestigationComponentModel qaInvestigationModel;

    public VerifyQAInvestigationOnQAInvestigationDetailsPageFeature(QAInvestigationComponentModel qaInvestigationModel) {
        this.qaInvestigationModel = qaInvestigationModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        String qaInvestigationName = Objects.nonNull(qaInvestigationModel.getType()) ? qaInvestigationModel.getType() : "";
        IQAInvestigationFullView qaInvestigationFullView = UnifiedPageFactory.getProductFullView()
                .clickOnQAInvestigationInGrid(qaInvestigationName);
        if (Objects.nonNull(qaInvestigationModel.getQaReceivedDate())) {
            qaInvestigationFullView.verifyQAReceivedDate(qaInvestigationModel.getQaReceivedDate());
        }
        if (Objects.nonNull(qaInvestigationModel.getQaInvestigationResultDate())) {
            qaInvestigationFullView.verifyQAInvestigationResultDate(qaInvestigationModel.getQaInvestigationResultDate());
        }

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }

}
