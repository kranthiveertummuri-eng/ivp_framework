package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Objects;

public class VerifyCaseAllFieldsFeature_Impl implements Feature {

    private final CaseComponentModel model;

    public VerifyCaseAllFieldsFeature_Impl(CaseComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (Objects.nonNull(model.getCaseSerious())) {
            UnifiedPageFactory.getCaseOverviewFullView()
                    .verifyCaseSeriousCheckBox(model.getCaseSerious());
        }
        if (Objects.nonNull(model.getManufacturerReceiptDate())) {
            UnifiedPageFactory.getCaseOverviewFullView()
                    .verifyMrd(model.getManufacturerReceiptDate());
        }
        if (Objects.nonNull(model.getMrdJustification())) {
            UnifiedPageFactory.getCaseOverviewFullView()
                    .verifyMrdJustification(model.getMrdJustification());
        }
        if (Objects.nonNull(model.getMrdJustificationDescription())) {
            UnifiedPageFactory.getCaseOverviewFullView()
                    .verifyMrdJustificationDescription(model.getMrdJustificationDescription());
        }

        if (Objects.nonNull(model.getCountryOfIncidence())) {
            UnifiedPageFactory.getCaseOverviewFullView()
                    .verifyCountryOfIncidenceValue(model.getCountryOfIncidence().getLabelLocalized());
        }

        if (Objects.nonNull(model.getCaseOwner())) {
            CaseIntakePageFactory.getCasePreocessingItemScreen()
                    .verifyCaseOwner(model.getCaseOwner().getName());
        }

        if (Objects.nonNull(model.getBusinessUnit())) {
            CaseIntakePageFactory.getCasePreocessingItemScreen()
                    .verifyCaseBusinessUnit(model.getBusinessUnit().getName());
        }

        if (Objects.nonNull(model.getWorkflowState())) {
            UnifiedPageFactory.getCaseOverviewFullView()
                    .verifyWorkFlowStateValue(model.getWorkflowState().getText());
        }

        if (Objects.nonNull(model.getCaseValidity())) {
            UnifiedPageFactory.getCaseOverviewFullView()
                    .verifyCaseValidity(model.getCaseValidity().getValidity());
        }
    }
}
