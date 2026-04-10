package domain.web.featuresimpl.caseintake.intermediaryReporters;

import data.models.caseintake.IntermediaryReporterComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IIntermediaryReportersFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForPageLoadNew;

public class EditIntermediaryReporterFieldsFeature implements Feature {

    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel;

    public EditIntermediaryReporterFieldsFeature(IntermediaryReporterComponentModel intermediaryReporterComponentModel) {
        this.intermediaryReporterComponentModel = intermediaryReporterComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IIntermediaryReportersFullViewEdit intermediaryReportersFullViewEdit = UnifiedPageFactory.getIntermediaryReportersFullViewEdit();
        waitForPageLoadNew();
        if (Objects.nonNull(intermediaryReporterComponentModel.getTitle()))
            intermediaryReportersFullViewEdit.setTitle(intermediaryReporterComponentModel.getTitle());
    }
}