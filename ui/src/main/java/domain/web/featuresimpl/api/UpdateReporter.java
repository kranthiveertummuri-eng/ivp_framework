package domain.web.featuresimpl.api;

import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

public class UpdateReporter implements Feature {
    private final ReportersComponentModel reportersComponentModel;

    public UpdateReporter(ReportersComponentModel reportersComponentModel) {
        this.reportersComponentModel = reportersComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIUpdate()
                .updateReporter(reportersComponentModel);
    }

}
