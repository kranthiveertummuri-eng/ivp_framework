package domain.web.featuresimpl.api;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

public class UpdateCaseFeature implements Feature {
    private final CaseComponentModel caseModel;
    private final AppUser user;

    public UpdateCaseFeature(CaseComponentModel caseModel, AppUser user) {
        this.caseModel = caseModel;
        this.user = user;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIUpdate().changeCase(caseModel, user);
    }
}
