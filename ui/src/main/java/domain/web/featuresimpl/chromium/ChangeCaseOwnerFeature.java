package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import data.enums.AppUser;

public class ChangeCaseOwnerFeature implements Feature {

    private final String caseId;
    private final AppUser appUser;

    public ChangeCaseOwnerFeature(String caseId, AppUser appUser) {

        this.caseId = caseId;
        this.appUser = appUser;
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        APIPageFactory.getAPIUpdate().changeCaseOwner(caseId, appUser);
    }
}
