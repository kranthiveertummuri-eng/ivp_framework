package domain.web.featuresimpl.caseintake.intermediaryReporters;

import data.models.caseintake.IntermediaryReporterComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IIntermediaryReportersFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyIntermediaryReporterFieldsDisabledFeature implements Feature {

    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel;

    public VerifyIntermediaryReporterFieldsDisabledFeature(IntermediaryReporterComponentModel intermediaryReporterComponentModel) {
        this.intermediaryReporterComponentModel = intermediaryReporterComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IIntermediaryReportersFullViewEdit intermediaryReportersFullViewEdit = UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
        if (Objects.nonNull(intermediaryReporterComponentModel.getCaseVersion()))
            intermediaryReportersFullViewEdit.verifyCaseVersionIsDisabled();
    }
}