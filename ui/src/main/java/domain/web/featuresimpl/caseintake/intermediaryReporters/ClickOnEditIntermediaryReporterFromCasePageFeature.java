package domain.web.featuresimpl.caseintake.intermediaryReporters;

import data.models.caseintake.IntermediaryReporterComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClickOnEditIntermediaryReporterFromCasePageFeature implements Feature {

    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel;

    public ClickOnEditIntermediaryReporterFromCasePageFeature(IntermediaryReporterComponentModel intermediaryReporterComponentModel) {
        this.intermediaryReporterComponentModel = intermediaryReporterComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickIntermediaryReportersEditIcon(intermediaryReporterComponentModel.getIntermediaryReporterParty());
    }
}