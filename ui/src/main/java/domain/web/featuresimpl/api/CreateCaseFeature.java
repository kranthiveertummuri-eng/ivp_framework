package domain.web.featuresimpl.api;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import data.models.caseintake.CaseComponentModel;
import utils.TestContext;

public class CreateCaseFeature implements Feature {
    private final CaseComponentModel caseModel;

    public CreateCaseFeature(CaseComponentModel caseModel) {
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIInsert().createCaseWithBackEndValues(caseModel);
    }
}
