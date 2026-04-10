package domain.web.featuresimpl.caseintake.intermediaryReporters;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class SaveIntermediaryReporterFeature implements Feature {

    public SaveIntermediaryReporterFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getIntermediaryReportersFullViewEdit()
                .clickSaveOnEditForm();
    }
}