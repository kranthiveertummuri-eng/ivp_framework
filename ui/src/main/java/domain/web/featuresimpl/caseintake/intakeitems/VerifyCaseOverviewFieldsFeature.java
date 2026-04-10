package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.CaseComponentModel;

import java.util.List;
import java.util.Objects;

import static domain.web.pageobjects.pages.IntakeItem.IntakeItemCreation.*;

public class VerifyCaseOverviewFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final List<CaseComponentModel> caseOverviewModels;
    ICaseOverviewComponent caseOverviewComponent = CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent, this);

    public VerifyCaseOverviewFieldsFeature(List<CaseComponentModel> caseOverviewModels) {
        this.caseOverviewModels = caseOverviewModels;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        caseOverviewModels.forEach(model -> {
            if (Objects.nonNull(model.getCaseListedness()))
                caseOverviewComponent.verifyCaseListedness(model);
        });
    }
}